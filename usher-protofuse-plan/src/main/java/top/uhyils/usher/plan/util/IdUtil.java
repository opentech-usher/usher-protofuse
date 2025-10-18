package top.uhyils.usher.plan.util;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.exception.ProtofuseException;

/**
 * 本项目id生产规则
 * <p>
 * long类型共计8字节64位,最高位恒为0代表正数,第1位到第43位存储时间戳,44-54位为10位序列数(防重),第44位到底48位(5位)代表分布式节点index,59-64位预留,等待其他业务需要
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2020年12月06日 19时27分
 */
public class IdUtil {

    /**
     * 分布式节点index_key
     */
    public static final String SYSTEM_CODE_KEY = "ENTITY_ID_CODE";

    public static final Random RANDOM = new Random();

    private static final Logger logger = LoggerFactory.getLogger(IdUtil.class);

    /**
     * 时间位数
     */
    private static final Long TIME_BIT = 43L;

    /*id生产规则*/
    /*时间start*/

    /**
     * 序列位位数
     */
    private static final Long SEQUENCE_BIT = 10L;

    /**
     * 时间位移(最高位始终为0代表正数)
     */
    private static final Long TIME_DISPLACEMENT = Long.bitCount(Long.MAX_VALUE) - TIME_BIT;

    /**
     * 序列位位移
     */
    private static final Long SEQUENCE_DISPLACEMENT = TIME_DISPLACEMENT - SEQUENCE_BIT;

    /**
     * 分布式编码位数
     */
    private static final Long DISTRIBUTED_BIT = 5L;
    /**
     * 分布式编码位移
     */
    private static final Long DISTRIBUTED_DISPLACEMENT = SEQUENCE_DISPLACEMENT - DISTRIBUTED_BIT;



    /*时间end*/

    /*序列位start*/

    /**
     * 时间掩码
     */
    private static final Long TIME_MASK = (1L << TIME_BIT) - 1L;


    /**
     * 序列位掩码
     */
    private static final Long SEQUENCE_MASK = (1L << SEQUENCE_BIT) - 1L;
    /*序列位end*/

    /*分布式编码start*/


    /**
     * 分布式编码掩码
     */
    private static final Long DISTRIBUTED_MASK = (1L << DISTRIBUTED_BIT) - 1L;

    private static volatile IdUtil instance;
    /*分布式编码end*/


    /*预留5位其他业务,请自行添加*/

    /**
     * 序列号
     */
    private final AtomicLong sequence = new AtomicLong(0L);

    /**
     * 区别不同应用或者同一应用的不同节点的标识
     */
    private final Long code;

    /**
     * 存储上一次生成的时间,保证系统时间不正确时不产生错误的id
     */
    private volatile Long lastTime = 0L;


    private IdUtil(Long code) {
        this.code = code;
    }

    public static IdUtil getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (IdUtil.class) {
            if (instance != null) {
                return instance;
            }
            instance = new IdUtil(Long.valueOf(System.getProperty(SYSTEM_CODE_KEY, Long.toString(RANDOM.nextLong()))));
            return instance;
        }
    }

    public static long newId() {
        return getInstance().nextId();
    }

    public static long newId(Long code) {
        return getInstance().nextId(code);
    }

    public synchronized long nextId() {
        return nextId(this.code);
    }

    /**
     * 产生下一个分布式唯一编码
     *
     * @param code 分布式节点code
     *
     * @return
     */
    public synchronized long nextId(Long code) {
        if (code == null) {
            code = 1L;
        }
        // 生成时间
        long time = System.currentTimeMillis();
        if (time < lastTime) {
            throw new ProtofuseException("系统时间不正确");
        }
        if (lastTime != time) {
            // 如果不是之前的毫秒,则sequence归零,继续生成序列号
            sequence.set(0L);
            lastTime = time;
        }
        // 获取序列号
        long sq = sequence.getAndIncrement();

        // 如果序列号超出,则阻塞到下一个毫秒继续获取序列号
        if (sq > SEQUENCE_MASK) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException e) {
                logger.error("", e);
                Thread.currentThread().interrupt();
            }
            return newId();
        }
        // 从配置文件中获取 代表分布式唯一编码
        long distributedResult = (code & DISTRIBUTED_MASK) << DISTRIBUTED_DISPLACEMENT;

        //时间戳
        long timeResult = (time & TIME_MASK) << TIME_DISPLACEMENT;

        // 序列数
        long sqResult = (sq & SEQUENCE_MASK) << SEQUENCE_DISPLACEMENT;

        return timeResult | sqResult | distributedResult;
    }
}

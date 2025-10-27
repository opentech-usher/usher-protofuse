package top.uhyils.usher.plan.util;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.exception.ProtofuseException;

/**
 * 分布式ID生成工具类
 * <p>
 * ID结构: long类型共64位，其中：
 * - 最高位(第1位)：符号位，恒为0表示正数
 * - 时间位(第2-44位)：43位时间戳
 * - 序列位(第45-54位)：10位序列号，用于防止同一毫秒内ID重复
 * - 分布式位(第55-59位)：5位分布式节点标识
 * - 预留位(第60-64位)：5位预留位，供其他业务使用
 * </p>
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
     * 分布式编码位移
     */
    private static final Long DISTRIBUTED_DISPLACEMENT = SEQUENCE_DISPLACEMENT - DISTRIBUTED_BIT;

    /**
     * 分布式编码位数
     */
    private static final Long DISTRIBUTED_BIT = 5L;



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
     * 分布式节点标识码
     * 用于区分不同应用或同一应用的不同节点，确保分布式环境下的ID唯一性
     * 取值范围: 0-31 (5位二进制)
     */
    private final AtomicLong sequence = new AtomicLong(0L);

    /**
     * 区别不同应用或者同一应用的不同节点的标识
     */
    private final Long code;

    /**
     * 分布式节点标识码
     * 用于区分不同应用或同一应用的不同节点，确保分布式环境下的ID唯一性
     * 取值范围: 0-31 (5位二进制)
     */
    private volatile Long lastTime = 0L;


    private IdUtil(Long code) {
        this.code = code;
    }

    /**
     * 获取IdUtil单例实例
     * <p>
     * 分布式节点标识码通过系统属性"ENTITY_ID_CODE"获取，如果未设置则随机生成
     * </p>
     *
     * @return IdUtil单例实例
     */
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
     * 生成下一个分布式唯一ID
     * <p>
     * 使用当前实例的节点标识码生成ID，确保在分布式环境下的唯一性
     * </p>
     *
     * @return 分布式唯一ID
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

package top.uhyils.usher.redis.content;

import com.alibaba.ttl.TransmittableThreadLocal;
import io.netty.channel.ChannelId;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import top.uhyils.usher.redis.pojo.entity.RedisTcpLink;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年03月22日 19时25分
 */
public class RedisContent {


    /**
     * 通用分隔符
     */
    public static final String DELIMITER = "\r\n";

    /**
     * 执行成功返回
     */
    public static final String SUCESS_RESPONSE = "ok";

    /**
     * 默认的分隔符第一个
     */
    public static final byte FIRST_DELIMITER = '\r';

    /**
     * 默认的分隔符第二个
     */
    public static final byte SECOND_DELIMITER = '\n';

    /**
     * 通用分隔符 byte形式
     */
    public static final byte[] DELIMITER_BYTE = DELIMITER.getBytes(StandardCharsets.UTF_8);

    /**
     * 当前连接的redis信息
     */
    public static final ThreadLocal<RedisTcpLink> REDIS_TCP_INFO = new TransmittableThreadLocal<>();

    /**
     * 系统默认的数据库,不允许创建,删除,修改
     */
    public static final List<String> SYS_DATABASE = new ArrayList<>();

    /**
     * 全局预处理语句id
     */
    private static final AtomicLong PREPARE_ID = new AtomicLong(0);

    /**
     * redis的tcp缓存
     */
    private static final WeakHashMap<ChannelId, RedisTcpLink> redisTcpInfoWeakHashMap = new WeakHashMap<>();

    static {
        SYS_DATABASE.add("information_schema");
        SYS_DATABASE.add("mysql");
        SYS_DATABASE.add("performance_schema");
    }

    public static long getAndIncrementPrepareId() {
        return PREPARE_ID.getAndIncrement();
    }

    /**
     * 提交新的tcp连接信息
     *
     * @param channelId
     *
     * @return
     */
    public static synchronized RedisTcpLink putRedisTcpInfo(ChannelId channelId) {
        return redisTcpInfoWeakHashMap.put(channelId, REDIS_TCP_INFO.get());
    }

    /**
     * 查询新的tcp连接信息
     *
     * @param channelId
     *
     * @return
     */
    public static synchronized RedisTcpLink findRedisTcpInfo(ChannelId channelId) {
        return redisTcpInfoWeakHashMap.get(channelId);
    }
}

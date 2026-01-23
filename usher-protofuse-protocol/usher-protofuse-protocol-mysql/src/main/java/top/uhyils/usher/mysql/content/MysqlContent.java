package top.uhyils.usher.mysql.content;

import com.alibaba.ttl.TransmittableThreadLocal;
import io.netty.channel.ChannelId;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年03月22日 19时25分
 */
public class MysqlContent {


    /**
     * 协议结尾
     */
    public static final String AUTH_PLUGIN_NAME = "mysql_native_password";

    /**
     * 当前连接的mysql信息
     */
    public static final ThreadLocal<MysqlTcpLink> MYSQL_TCP_INFO = new TransmittableThreadLocal<>();

    /**
     * 系统默认的数据库,不允许创建,删除,修改
     */
    public static final List<String> SYS_DATABASE = new ArrayList<>();

    /**
     * 全局预处理语句id
     */
    private static final AtomicLong PREPARE_ID = new AtomicLong(0);

    /**
     * mysql的tcp缓存
     */
    private static final WeakHashMap<ChannelId, MysqlTcpLink> mysqlTcpInfoWeakHashMap = new WeakHashMap<>();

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
    public static synchronized MysqlTcpLink putMysqlTcpInfo(ChannelId channelId) {
        return mysqlTcpInfoWeakHashMap.put(channelId, MYSQL_TCP_INFO.get());
    }

    /**
     * 查询新的tcp连接信息
     *
     * @param channelId
     *
     * @return
     */
    public static synchronized MysqlTcpLink findMysqlTcpInfo(ChannelId channelId) {
        return mysqlTcpInfoWeakHashMap.get(channelId);
    }
}

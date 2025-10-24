package top.uhyils.usher.mysql;


import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.AuthResponse;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月23日 13时53分
 */
public interface MysqlServiceAspect {

    /**
     * 初始化链接切面
     *
     * @param userInfo
     * @param authResponse
     */
    void onChannelActive(ProtofuseSession userInfo, AuthResponse authResponse);

    /**
     * 链接断开切面
     *
     * @param mysqlTcpLink
     */
    void onHandlerRemoved(MysqlTcpLink mysqlTcpLink);

    /**
     * mysql协议异常切面
     *
     * @param ctx
     * @param cause
     */
    void onExceptionCaught(ChannelHandlerContext ctx, Throwable cause);

    /**
     * mysql协议响应切面
     *
     * @param ctx
     * @param mysqlBytes
     */
    void onChannelRead(ChannelHandlerContext ctx, byte[] mysqlBytes);

    /**
     * mysql协议响应前切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    void beforeChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke);

    /**
     * mysql协议响应后切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    void afterChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke);

    /**
     * sql执行前切面
     *
     * @param sqlList
     *
     * @return
     */
    String[] beforeSqlInvoke(String[] sqlList);

    /**
     * 单个sql执行后切面
     *
     * @param sql
     * @param execute
     */
    void afterSqlInvoke(String sql, List<MysqlResponse> execute);

    /**
     * 全部sql执行后切面
     *
     * @param sqls
     * @param result
     */
    void afterAllSqlInvoke(String[] sqls, List<MysqlResponse> result);

    /**
     * 每次请求是否打印sql
     *
     * @return
     */
    default boolean showSqlLog() {
        return false;
    }

    /**
     * 每次请求是否打印返回值
     *
     * @return
     */
    default boolean showResponseLog() {
        return false;
    }
}

package top.uhyils.usher.mysql.impl;


import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.MysqlServiceHandler;
import top.uhyils.usher.mysql.pojo.DTO.LoginResInfo;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.AuthResponse;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月13日 16时46分
 */
public class MysqlServiceHandlerImpl implements MysqlServiceHandler {

    private final MysqlProtofuseHandler mysqlProtofuseHandler;

    public MysqlServiceHandlerImpl(MysqlProtofuseHandler mysqlProtofuseHandler) {
        this.mysqlProtofuseHandler = mysqlProtofuseHandler;
    }

    /**
     * mysql登录
     *
     * @param mysqlCommand
     *
     * @return
     */
    @Override
    public LoginResInfo mysqlLogin(MysqlAuthCommand mysqlCommand, MysqlTcpLink mysqlTcpLink) {
        return mysqlProtofuseHandler.mysqlLogin(mysqlCommand, mysqlTcpLink);
    }

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    @Override
    public List<NamespaceInfo> getAllDatabaseInfo() {
        return mysqlProtofuseHandler.getAllNamespaceInfo();
    }

    /**
     * 查询user
     *
     * @param userQuery
     *
     * @return
     */
    @Override
    public List<UserInfo> queryUser(UserQuery userQuery) {
        return mysqlProtofuseHandler.queryLoginUser(userQuery);
    }

    /**
     * 查询调用的表的信息
     *
     * @param tableQuery
     *
     * @return
     */
    @Override
    public List<ModuleDTO> queryTable(TableQuery tableQuery) {
        return mysqlProtofuseHandler.queryModule(tableQuery);
    }

    /**
     * 系统变量
     *
     * @return
     */
    @Override
    public SqlGlobalVariables findMysqlGlobalVariables() {
        return mysqlProtofuseHandler.findMysqlGlobalVariables();
    }

    /**
     * 根据公司id和数据库名查询对应表
     *
     * @param userId
     * @param databases
     *
     * @return
     */
    @Override
    public List<ModuleDTO> findTableByUserAndDatabase(Long userId, List<String> databases) {
        return mysqlProtofuseHandler.findTableByUserIdAndNamespace(userId, databases);
    }

    /**
     * 执行sql
     *
     * @param sql
     *
     * @return
     */
    @Override
    public List<MysqlResponse> execute(String sql) {
        return mysqlProtofuseHandler.execute(sql);
    }

    /**
     * 初始化链接切面
     *
     * @param userInfo
     * @param authResponse
     */
    @Override
    public void onChannelActive(ProtofuseSession userInfo, AuthResponse authResponse) {
        mysqlProtofuseHandler.onChannelActive(userInfo, authResponse);
    }

    /**
     * 链接断开切面
     *
     * @param mysqlTcpLink
     */
    @Override
    public void onHandlerRemoved(MysqlTcpLink mysqlTcpLink) {
        mysqlProtofuseHandler.onHandlerRemoved(mysqlTcpLink);
    }

    /**
     * mysql协议异常切面
     *
     * @param ctx
     * @param cause
     */
    @Override
    public void onExceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        mysqlProtofuseHandler.onExceptionCaught(ctx, cause);
    }

    /**
     * mysql协议响应切面
     *
     * @param ctx
     * @param mysqlBytes
     */
    @Override
    public void onChannelRead(ChannelHandlerContext ctx, byte[] mysqlBytes) {
        mysqlProtofuseHandler.onChannelRead(ctx, mysqlBytes);
    }

    /**
     * mysql协议响应前切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    @Override
    public void beforeChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {
        mysqlProtofuseHandler.beforeChannelReadDoResponse(ctx, protofuseSession, invoke);
    }

    /**
     * mysql协议响应后切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    @Override
    public void afterChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {
        mysqlProtofuseHandler.afterChannelReadDoResponse(ctx, protofuseSession, invoke);
    }

    /**
     * sql执行前切面
     *
     * @param sqlList
     *
     * @return
     */
    @Override
    public String[] beforeSqlInvoke(String[] sqlList) {
        return mysqlProtofuseHandler.beforeSqlInvoke(sqlList);
    }

    /**
     * 单个sql执行后切面
     *
     * @param sql
     * @param execute
     */
    @Override
    public void afterSqlInvoke(String sql, List<MysqlResponse> execute) {
        mysqlProtofuseHandler.afterSqlInvoke(sql, execute);
    }

    /**
     * 全部sql执行后切面
     *
     * @param sqls
     * @param result
     */
    @Override
    public void afterAllSqlInvoke(String[] sqls, List<MysqlResponse> result) {
        mysqlProtofuseHandler.afterAllSqlInvoke(sqls, result);
    }

    /**
     * 每次请求是否打印sql
     *
     * @return
     */
    @Override
    public boolean showSqlLog() {
        return mysqlProtofuseHandler.showSqlLog();
    }

    /**
     * 每次请求是否打印返回值
     *
     * @return
     */
    @Override
    public boolean showResponseLog() {
        return mysqlProtofuseHandler.showResponseLog();
    }
}

package top.uhyils.usher.mysql;


import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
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
 * @date 文件创建日期 2025年10月18日 11时13分
 */
public interface MysqlProtofuseHandler {

    Logger logger = LoggerFactory.getLogger(MysqlProtofuseHandler.class.getName());

    /**
     * mysql登录
     *
     * @param mysqlCommand
     *
     * @return
     */
    LoginResInfo mysqlLogin(MysqlAuthCommand mysqlCommand, MysqlTcpLink mysqlTcpLink);

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    List<NamespaceInfo> getAllNamespaceInfo();

    /**
     * 查询user
     *
     * @param userQuery
     *
     * @return
     */
    List<UserInfo> queryLoginUser(UserQuery userQuery);

    /**
     * 查询调用的表的信息
     *
     * @param tableQuery
     *
     * @return
     */
    List<ModuleDTO> queryModule(TableQuery tableQuery);

    /**
     * 系统变量
     *
     * @return
     */
    SqlGlobalVariables findMysqlGlobalVariables();

    /**
     * 根据公司id和数据库名查询对应表
     *
     * @param userId
     * @param databases
     *
     * @return
     */
    List<ModuleDTO> findTableByUserIdAndNamespace(Long userId, List<String> databases);

    /**
     * 执行sql
     *
     * @param sql
     *
     * @return
     */
    List<MysqlResponse> execute(String sql);


    /**
     * 查询当前登录的user
     *
     * @return
     */
    List<LoginUserDTO> queryLoginUser();


    /**
     * 查询调用的表的信息
     *
     * @return
     */
    List<ModuleDTO> queryModule();

    /*--------------------------------------------------切面---------------------------------------------------------------------------*/

    /**
     * 初始化链接切面
     *
     * @param userInfo
     * @param authResponse
     */
    default void onChannelActive(ProtofuseSession userInfo, AuthResponse authResponse) {

    }

    /**
     * 链接断开切面
     *
     * @param mysqlTcpLink
     */
    default void onHandlerRemoved(MysqlTcpLink mysqlTcpLink) {

    }

    /**
     * mysql协议异常切面
     *
     * @param ctx
     * @param cause
     */
    default void onExceptionCaught(ChannelHandlerContext ctx, Throwable cause) {

    }

    /**
     * mysql协议响应切面
     *
     * @param ctx
     * @param mysqlBytes
     */
    default void onChannelRead(ChannelHandlerContext ctx, byte[] mysqlBytes) {

    }

    /**
     * mysql协议响应前切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    default void beforeChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {

    }

    /**
     * mysql协议响应后切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    default void afterChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {

    }

    /**
     * sql执行前切面
     *
     * @param sqlList
     *
     * @return
     */
    default String[] beforeSqlInvoke(String[] sqlList) {
        return sqlList;
    }

    /**
     * 单个sql执行后切面
     *
     * @param sql
     * @param execute
     */
    default void afterSqlInvoke(String sql, List<MysqlResponse> execute) {

    }

    /**
     * 全部sql执行后切面
     *
     * @param sqls
     * @param result
     */
    default void afterAllSqlInvoke(String[] sqls, List<MysqlResponse> result) {

    }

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

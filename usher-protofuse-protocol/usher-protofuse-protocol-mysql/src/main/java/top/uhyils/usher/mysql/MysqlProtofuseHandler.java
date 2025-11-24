package top.uhyils.usher.mysql;


import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.mysql.pojo.DTO.LoginResInfo;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;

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
     * 获取全局系统变量配置。
     *
     * @return 返回当前系统的全局变量配置对象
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
     * 执行给定的SQL语句，支持查询、更新等多种操作。
     *
     * @param sql 待执行的SQL字符串
     *
     * @return 执行结果封装为MysqlResponse列表
     */
    List<MysqlResponse> execute(String sql, Long trace, List<Integer> rpcIds);


    /**
     * 查询当前登录用户的详细信息。
     *
     * @return 包含当前登录用户信息的列表
     */
    List<LoginUserDTO> queryLoginUser();


    /**
     * 查询所有可用模块信息。
     *
     * @return 模块信息列表
     */
    List<ModuleDTO> queryModule();

    /*--------------------------------------------------切面---------------------------------------------------------------------------*/

    /**
     * 当通道激活（即新连接建立）时触发此方法。
     * 初始化连接信息，向客户端发送初始握手包。
     *
     * @param mysqlChannel Netty通道对象，代表一个TCP连接
     */
    void onChannelActive(Channel mysqlChannel);


    /**
     * 当处理器被移除时调用该方法，清理相关资源。
     *
     * @param ctx Netty上下文对象
     */
    void onHandlerRemoved(ChannelHandlerContext ctx);


    /**
     * 捕获异常事件，屏蔽部分可忽略的网络中断异常，其余异常记录日志并关闭连接。
     *
     * @param ctx   Netty上下文对象
     * @param cause 异常对象
     */
    void onExceptionCaught(ChannelHandlerContext ctx, Throwable cause);

    /**
     * 接收来自客户端的消息字节流，解析成对应命令并执行。
     *
     * @param ctx        Netty上下文对象
     * @param mysqlBytes 来自客户端的原始字节数组消息
     */
    void onChannelRead(ChannelHandlerContext ctx, byte[] mysqlBytes) throws Exception;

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

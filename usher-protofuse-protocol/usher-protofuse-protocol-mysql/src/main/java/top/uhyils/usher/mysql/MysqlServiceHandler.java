package top.uhyils.usher.mysql;

import java.util.List;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.mysql.pojo.DTO.LoginResInfo;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;

/**
 * mysql这一层需要的service
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年08月16日 17时19分
 */
public interface MysqlServiceHandler extends MysqlServiceAspect {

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
    List<NamespaceInfo> getAllDatabaseInfo();


    /**
     * 查询user
     *
     * @param userQuery
     *
     * @return
     */
    List<UserInfo> queryUser(UserQuery userQuery);

    /**
     * 查询调用的表的信息
     *
     * @param tableQuery
     *
     * @return
     */
    List<ModuleDTO> queryTable(TableQuery tableQuery);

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
    List<ModuleDTO> findTableByUserAndDatabase(Long userId, List<String> databases);

    /**
     * 执行sql
     *
     * @param sql
     *
     * @return
     */
    List<MysqlResponse> execute(String sql);
}

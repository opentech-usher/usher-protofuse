package top.uhyils.usher.mysql;


import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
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
    MysqlResponse mysqlLogin(MysqlAuthCommand mysqlCommand);

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    List<DatabaseInfo> getAllDatabaseInfo();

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
    List<TableDTO> queryTable(TableQuery tableQuery);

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
    List<TableDTO> findTableByUserIdAndDatabase(Long userId, List<String> databases);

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
    List<LoginUserDTO> queryUser();


    /**
     * 查询调用的表的信息
     *
     * @return
     */
    List<TableDTO> queryTable();


}

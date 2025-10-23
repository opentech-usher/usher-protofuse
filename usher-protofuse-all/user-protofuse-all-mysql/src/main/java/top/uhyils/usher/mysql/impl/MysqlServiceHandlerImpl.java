package top.uhyils.usher.mysql.impl;


import java.util.List;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.MysqlServiceHandler;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;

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
    public MysqlResponse mysqlLogin(MysqlAuthCommand mysqlCommand) {
        return mysqlProtofuseHandler.mysqlLogin(mysqlCommand);
    }

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    @Override
    public List<DatabaseInfo> getAllDatabaseInfo() {
        return mysqlProtofuseHandler.getAllDatabaseInfo();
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
        return mysqlProtofuseHandler.queryUser(userQuery);
    }

    /**
     * 查询调用的表的信息
     *
     * @param tableQuery
     *
     * @return
     */
    @Override
    public List<TableDTO> queryTable(TableQuery tableQuery) {
        return mysqlProtofuseHandler.queryTable(tableQuery);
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
    public List<TableDTO> findTableByUserAndDatabase(Long userId, List<String> databases) {
        return mysqlProtofuseHandler.findTableByUserIdAndDatabase(userId, databases);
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
}

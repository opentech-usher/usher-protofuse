package top.uhyils.usher.mysql;


import java.util.Collections;
import java.util.List;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.node.pojo.NodeTableInfo;
import top.uhyils.usher.node.pojo.call.CallNode;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时26分
 */
public class TestMysqlProtofuseHandler extends AbstractMysqlProtofuseHandler {

    /**
     * mysql登录
     *
     * @param mysqlCommand
     *
     * @return
     */
    @Override
    public MysqlResponse mysqlLogin(MysqlAuthCommand mysqlCommand) {
        return null;
    }

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    @Override
    public List<DatabaseInfo> getAllDatabaseInfo() {
        return Collections.emptyList();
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
        return Collections.emptyList();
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
        return Collections.emptyList();
    }

    /**
     * 系统变量
     *
     * @return
     */
    @Override
    public SqlGlobalVariables findMysqlGlobalVariables() {
        return null;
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
        return Collections.emptyList();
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
    public List<TableDTO> findTableByCompanyAndDatabase(Long userId, List<String> databases) {
        return Collections.emptyList();
    }

    /**
     * 查询user
     *
     * @return
     */
    @Override
    public List<LoginUserDTO> queryUser() {
        return Collections.emptyList();
    }

    /**
     * 查询调用的表的信息
     *
     * @return
     */
    @Override
    public List<TableDTO> queryTable() {
        return Collections.emptyList();
    }

    /**
     * 根据命令创建节点
     *
     * @param build
     *
     * @return
     */
    @Override
    public CallNode makeNode(SqlInvokeCommand build) {
        return null;
    }

    /**
     * 获取节点信息
     *
     * @param build
     *
     * @return
     */
    @Override
    public NodeTableInfo findInfo(SqlInvokeCommand build) {
        return null;
    }
}

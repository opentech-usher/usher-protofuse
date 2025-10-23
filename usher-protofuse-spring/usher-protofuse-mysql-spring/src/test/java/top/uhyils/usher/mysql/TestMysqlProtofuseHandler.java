package top.uhyils.usher.mysql;


import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.QuerySqlTypeEnum;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.MysqlSession;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.node.pojo.CallInfo;
import top.uhyils.usher.node.pojo.NodeTableInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时26分
 */
public class TestMysqlProtofuseHandler extends AbstractMysqlProtofuseHandler {

    private UserInfo userInfo;

    private List<TableDTO> tableDTOS;

    {
        userInfo = new UserInfo();
        userInfo.setId(1L);
        userInfo.setName("admin");
        userInfo.setPersonName("admin");
        userInfo.setPersonPhone("12312341234");
        userInfo.setAk("root");
        userInfo.setSk("admin");

        tableDTOS = new ArrayList<>();
        TableDTO e = new TableDTO();
        e.setCompanyId(1L);
        e.setNodeId(1L);
        e.setDatabase("db1");
        e.setTable("tb1");
        tableDTOS.add(e);

        e = new TableDTO();
        e.setCompanyId(1L);
        e.setNodeId(1L);
        e.setDatabase("db1");
        e.setTable("tb2");
        tableDTOS.add(e);

        e = new TableDTO();
        e.setCompanyId(1L);
        e.setNodeId(1L);
        e.setDatabase("db2");
        e.setTable("tb21");
        tableDTOS.add(e);
    }

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    @Override
    public List<DatabaseInfo> getAllDatabaseInfo() {
        List<DatabaseInfo> databaseInfos = new ArrayList<>();
        databaseInfos.add(toDatabaseInfo("db1"));
        databaseInfos.add(toDatabaseInfo("db2"));
        return databaseInfos;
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
        List<UserInfo> userInfos = new ArrayList<>();
        userInfos.add(userInfo);
        return userInfos;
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
        return tableDTOS;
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
    public List<TableDTO> findTableByUserIdAndDatabase(Long userId, List<String> databases) {
        return tableDTOS.stream().filter(e -> databases.contains(e.getDatabase())).collect(Collectors.toList());
    }

    /**
     * mysql协议响应切面
     *
     * @param ctx
     * @param mysqlBytes
     */
    @Override
    public void onChannelRead(ChannelHandlerContext ctx, byte[] mysqlBytes) {
        super.onChannelRead(ctx, mysqlBytes);
        // 每次响应前清理trace
    }

    /**
     * mysql协议响应前切面
     *
     * @param ctx
     * @param mysqlSession
     * @param invoke
     */
    @Override
    public void beforeChannelReadDoResponse(ChannelHandlerContext ctx, MysqlSession mysqlSession, List<MysqlResponse> invoke) {
        super.beforeChannelReadDoResponse(ctx, mysqlSession, invoke);
        // 将当前登录用户转移到当前系统的登录用户中
    }

    /**
     * mysql协议响应后切面
     *
     * @param ctx
     * @param mysqlSession
     * @param invoke
     */
    @Override
    public void afterChannelReadDoResponse(ChannelHandlerContext ctx, MysqlSession mysqlSession, List<MysqlResponse> invoke) {
        super.afterChannelReadDoResponse(ctx, mysqlSession, invoke);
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
        return super.beforeSqlInvoke(sqlList);
    }

    /**
     * 单个sql执行后切面
     *
     * @param sql
     * @param execute
     */
    @Override
    public void afterSqlInvoke(String sql, List<MysqlResponse> execute) {
        super.afterSqlInvoke(sql, execute);
    }

    /**
     * 全部sql执行后切面
     *
     * @param sqls
     * @param result
     */
    @Override
    public void afterAllSqlInvoke(String[] sqls, List<MysqlResponse> result) {
        super.afterAllSqlInvoke(sqls, result);
    }

    /**
     * 根据数据库和表名获取表信息
     *
     * @param database
     * @param table
     *
     * @return
     */
    @Override
    protected NodeTableInfo findByDatabaseAndTable(String database, String table) {
        NodeTableInfo tableInfo = new NodeTableInfo();
        tableInfo.setNodeId(1L);
        tableInfo.setDatabaseName(database);
        tableInfo.setTableName(table);
        CallInfo callInfo = new CallInfo();
        Map<QuerySqlTypeEnum, JSONObject> params = new HashMap<>();
        JSONObject value = new JSONObject();
        value.put("url", "http://www.baidu.com");
        value.put("method", "GET");

        params.put(QuerySqlTypeEnum.QUERY, value);
        callInfo.setParams(params);
        callInfo.setSupportSqlTypes(Collections.singletonList(QuerySqlTypeEnum.QUERY));
        tableInfo.setCallInfo(callInfo);
        tableInfo.setType("HTTP");
        return tableInfo;
    }

    /**
     * 登录成功回调
     *
     * @param command     登录请求
     * @param ip          登录ip
     * @param userContext 登录用户信息
     *
     * @return
     */
    @Override
    protected LoginUserDTO buildLoginUserAfterLoginSuccess(MysqlAuthCommand command, String ip, Object userContext) {
        UserInfo userInfo = (UserInfo) userContext;
        LoginUserDTO loginUserDTO = new LoginUserDTO();
        loginUserDTO.setId(userInfo.getId());
        loginUserDTO.setNickName(userInfo.getName());
        loginUserDTO.setUsername(userInfo.getAk());
        loginUserDTO.setMail("");
        loginUserDTO.setPhone(userInfo.getPersonPhone());
        loginUserDTO.setHeadPortrait("");
        loginUserDTO.setRoleId(0L);
        loginUserDTO.setStatus(1);
        loginUserDTO.setToken("aaa");
        loginUserDTO.setUserType("a");
        loginUserDTO.setIp(ip);
        return loginUserDTO;

    }

    /**
     * 根据用户名获取用户信息,需要返回明文密码
     *
     * @param username
     *
     * @return
     */
    @Override
    protected LoginUserHandler findByUsername(String username) {
        return new LoginUserHandler() {

            @Override
            public String password() {
                return userInfo.getSk();
            }

            @Override
            public Object userContext() {
                return userInfo;
            }
        };
    }

    private DatabaseInfo toDatabaseInfo(String database) {
        DatabaseInfo databaseInfo = new DatabaseInfo();
        databaseInfo.setCatalogName(ProtofuseContent.CATALOG_NAME);
        databaseInfo.setSchemaName(database);
        databaseInfo.setDefaultCharacterSetName(ProtofuseContent.DEFAULT_CHARACTER_SET_NAME);
        databaseInfo.setDefaultCollationName(ProtofuseContent.DEFAULT_COLLATION_NAME);
        databaseInfo.setSqlPath(null);
        databaseInfo.setDefaultEncryption("NO");
        return databaseInfo;
    }
}

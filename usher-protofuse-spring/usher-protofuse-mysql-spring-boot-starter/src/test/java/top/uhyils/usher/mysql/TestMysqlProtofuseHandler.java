package top.uhyils.usher.mysql;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.node.pojo.CallInfo;
import top.uhyils.usher.node.pojo.NodeModuleInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时26分
 */
public class TestMysqlProtofuseHandler extends AbstractMysqlProtofuseHandler {

    private UserInfo userInfo;

    private List<ModuleDTO> moduleDTOS;

    {
        userInfo = new UserInfo();
        userInfo.setId(1L);
        userInfo.setName("admin");
        userInfo.setPersonName("admin");
        userInfo.setPersonPhone("12312341234");
        userInfo.setAk("root");
        userInfo.setSk("admin");

        moduleDTOS = new ArrayList<>();
        ModuleDTO e = new ModuleDTO();
        e.setUserId(1L);
        e.setNodeId(1L);
        e.setNamespace("db1");
        e.setModule("tb1");
        moduleDTOS.add(e);

        e = new ModuleDTO();
        e.setUserId(1L);
        e.setNodeId(1L);
        e.setNamespace("db1");
        e.setModule("tb2");
        moduleDTOS.add(e);

        e = new ModuleDTO();
        e.setUserId(1L);
        e.setNodeId(1L);
        e.setNamespace("db2");
        e.setModule("tb21");
        moduleDTOS.add(e);
    }

    /**
     * 获取有权限的数据库列表
     *
     * @return
     */
    @Override
    public List<NamespaceInfo> getAllNamespaceInfo() {
        List<NamespaceInfo> namespaceInfos = new ArrayList<>();
        namespaceInfos.add(toDatabaseInfo("db1"));
        namespaceInfos.add(toDatabaseInfo("db2"));
        return namespaceInfos;
    }

    /**
     * 查询user
     *
     * @param userQuery
     *
     * @return
     */
    @Override
    public List<UserInfo> queryLoginUser(UserQuery userQuery) {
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
    public List<ModuleDTO> queryModule(TableQuery tableQuery) {
        return moduleDTOS;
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
    public List<ModuleDTO> findTableByUserIdAndNamespace(Long userId, List<String> databases) {
        return moduleDTOS.stream().filter(e -> CollectionUtil.isEmpty(databases) || databases.contains(e.getNamespace())).collect(Collectors.toList());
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
     * @param protofuseSession
     * @param invoke
     */
    @Override
    public void beforeChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {
        super.beforeChannelReadDoResponse(ctx, protofuseSession, invoke);
        // 将当前登录用户转移到当前系统的登录用户中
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
        super.afterChannelReadDoResponse(ctx, protofuseSession, invoke);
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
     * 每次请求是否打印sql
     *
     * @return
     */
    @Override
    public boolean showSqlLog() {
        return true;
    }

    /**
     * 每次请求是否打印返回值
     *
     * @return
     */
    @Override
    public boolean showResponseLog() {
        return true;
    }

    /**
     * 根据数据库和表名获取节点构建信息
     *
     * @param database
     * @param table
     * @param typeEnum
     *
     * @return
     */
    @Override
    protected NodeModuleInfo findInfo(String database, String table, InvokeTypeEnum typeEnum) {
        NodeModuleInfo tableInfo = new NodeModuleInfo();
        tableInfo.setNodeId(1L);
        tableInfo.setNamespace(database);
        tableInfo.setModule(table);
        CallInfo callInfo = new CallInfo();
        Map<InvokeTypeEnum, JSONObject> params = new HashMap<>();
        JSONObject value = new JSONObject();
        value.put("url", "http://www.baidu.com");
        value.put("method", "GET");

        params.put(InvokeTypeEnum.QUERY, value);
        callInfo.setParams(params);
        callInfo.setSupportSqlTypes(Collections.singletonList(InvokeTypeEnum.QUERY));
        tableInfo.setCallInfo(callInfo);
        tableInfo.setType("HTTP");
        return tableInfo;
    }

    /**
     * 登录成功回调
     *
     * @param command      登录请求
     * @param mysqlTcpLink 登录ip
     * @param userContext  登录用户信息
     *
     * @return
     */
    @Override
    protected LoginUserDTO buildLoginUserAfterLoginSuccess(MysqlAuthCommand command, MysqlTcpLink mysqlTcpLink, Object userContext) {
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
        String ip = mysqlTcpLink.findLocalAddress().getAddress().getHostName();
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

    private NamespaceInfo toDatabaseInfo(String database) {
        NamespaceInfo namespaceInfo = new NamespaceInfo();
        namespaceInfo.setCatalogName(ProtofuseContent.CATALOG_NAME);
        namespaceInfo.setSchemaName(database);
        namespaceInfo.setDefaultCharacterSetName(ProtofuseContent.DEFAULT_CHARACTER_SET_NAME);
        namespaceInfo.setDefaultCollationName(ProtofuseContent.DEFAULT_COLLATION_NAME);
        namespaceInfo.setSqlPath(null);
        namespaceInfo.setDefaultEncryption("NO");
        return namespaceInfo;
    }
}

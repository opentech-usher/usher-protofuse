package top.uhyils.usher.mysql;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.codec.binary.Base64;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.mysql.content.MysqlContent;
import top.uhyils.usher.mysql.enums.SqlTypeEnum;
import top.uhyils.usher.mysql.pojo.DTO.UserInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.UserQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ErrResponse;
import top.uhyils.usher.mysql.pojo.response.impl.OkResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ResultSetResponse;
import top.uhyils.usher.mysql.util.MysqlUtil;
import top.uhyils.usher.node.handler.NodeHandler;
import top.uhyils.usher.node.pojo.NodeTableInfo;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.util.PlanUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时42分
 */
public abstract class AbstractMysqlProtofuseHandler implements MysqlProtofuseHandler {

    /**
     * mysql登录
     *
     * @param command
     *
     * @return
     */
    @Override
    public MysqlResponse mysqlLogin(MysqlAuthCommand command) {
        UserInfo userInfo = findPasswordByUsername(command.getUsername());

        MysqlTcpLink mysqlTcpLink = MysqlContent.MYSQL_TCP_INFO.get();
        // 1.2 密码再次加密为mysql
        byte[] bytes = MysqlUtil.encodePassword(userInfo.getSk().getBytes(StandardCharsets.UTF_8), mysqlTcpLink.randomByte());
        String userPassword = Base64.encodeBase64String(bytes);
        boolean equals = Objects.equals(userPassword, command.getChallenge());

        // 1.判断密码是否正确
        if (equals) {
            // 2.登录成功  注意: 登录成功后,需要将用户信息存入tcp连接的缓存中,不需要token,和redis
            String ip = mysqlTcpLink.findLocalAddress().getAddress().getHostName();
            LoginUserDTO sqlUserDTO = loginSuccess(command, ip);
            ProtofuseContent.CALLER_INFO.get().setUserDTO(sqlUserDTO);
            return new OkResponse(SqlTypeEnum.NULL);
        }
        return ErrResponse.build("密码错误,密码请使用secretKey");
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
     * 执行sql
     *
     * @param sql
     *
     * @return
     */
    @Override
    public List<MysqlResponse> execute(String sql) {
        List<MysqlResponse> result = new ArrayList<>();

        NodeInvokeResult execute;
        try {
            execute = PlanUtil.execute(sql, command -> {
                boolean isSysTable = MysqlContent.SYS_DATABASE.contains(command.getDatabase());
                CallNode callNode = isSysTable ? new SysProviderInterface(command, planHandler()) : nodeHandler().makeNode(command);

                Pair<List<FieldInfo>, List<Map<String, Object>>> call = callNode.call(command.getHeader(), command.getParams());
                NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(null);
                nodeInvokeResult.setFieldInfos(call.getKey());
                nodeInvokeResult.setResult(call.getValue());
                return nodeInvokeResult;
            });
        } catch (SqlParseException e) {
            logger.error("sql:" + sql + "\n", e);
            throw e;
        }
        // 如果没有结果, 说明不是一个常规的查询语句,返回ok即可,如果报错,则在外部已经进行了try,catch
        if (CollectionUtil.isEmpty(execute.getFieldInfos())) {
            result.add(new OkResponse(SqlTypeEnum.NULL));
            return result;
        }
        result.add(new ResultSetResponse(execute.getFieldInfos(), execute.getResult()));
        return result;
    }

    @Override
    public PlanHandler planHandler() {
        return new PlanHandler() {

            @Override
            public List<TableDTO> findTableByCompanyAndDatabase(Long userId, List<String> databases) {
                return AbstractMysqlProtofuseHandler.this.findTableByCompanyAndDatabase(userId, databases);
            }

            @Override
            public List<LoginUserDTO> queryUser() {
                return AbstractMysqlProtofuseHandler.this.queryUser();
            }

            @Override
            public List<DatabaseInfo> getAllDatabaseInfo() {
                return AbstractMysqlProtofuseHandler.this.getAllDatabaseInfo();
            }

            @Override
            public List<TableDTO> queryTable() {
                return AbstractMysqlProtofuseHandler.this.queryTable();
            }
        };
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

    @Override
    public NodeHandler nodeHandler() {
        return new NodeHandler() {

            @Override
            public CallNode makeNode(SqlInvokeCommand build) {
                return AbstractMysqlProtofuseHandler.this.makeNode(build);
            }

            @Override
            public NodeTableInfo findInfo(SqlInvokeCommand build) {
                return AbstractMysqlProtofuseHandler.this.findInfo(build);
            }
        };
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

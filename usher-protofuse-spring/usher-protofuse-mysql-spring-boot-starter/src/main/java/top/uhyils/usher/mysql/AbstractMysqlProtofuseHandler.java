package top.uhyils.usher.mysql;


import cn.hutool.core.collection.CollectionUtil;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.codec.binary.Base64;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.mysql.content.MysqlContent;
import top.uhyils.usher.mysql.enums.SqlTypeEnum;
import top.uhyils.usher.mysql.node.SysProviderInterface;
import top.uhyils.usher.mysql.pojo.DTO.LoginResInfo;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.OkResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ResultSetResponse;
import top.uhyils.usher.mysql.util.MysqlUtil;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.pojo.SqlComment;
import top.uhyils.usher.plan.util.SqlStringUtil;
import top.uhyils.usher.protocol.AbstractProtocolCoreHandler;
import top.uhyils.usher.protocol.ProtocolContext;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时42分
 */
public abstract class AbstractMysqlProtofuseHandler extends AbstractProtocolCoreHandler implements MysqlProtofuseHandler {

    /**
     * mysql登录
     *
     * @param command
     *
     * @return
     */
    @Override
    public LoginResInfo mysqlLogin(MysqlAuthCommand command, MysqlTcpLink mysqlTcpLink) {
        LoginUserHandler userHandler = findByUsername(command.getUsername());

        // 1.2 密码再次加密为mysql
        byte[] bytes = MysqlUtil.encodePassword(userHandler.password().getBytes(StandardCharsets.UTF_8), mysqlTcpLink.randomByte());
        String userPassword = Base64.encodeBase64String(bytes);
        boolean equals = Objects.equals(userPassword, command.getChallenge());

        // 1.判断密码是否正确
        if (equals) {
            // 2.登录成功  注意: 登录成功后,需要将用户信息存入tcp连接的缓存中,不需要token,和redis

            // 登录成功回调
            LoginUserDTO sqlUserDTO = buildLoginUserAfterLoginSuccess(command, mysqlTcpLink, userHandler.userContext());
            return LoginResInfo.buildSuccess(sqlUserDTO);
        }
        return LoginResInfo.buildError("密码错误,密码请使用secretKey");
    }

    /**
     * 系统变量
     *
     * @return
     */
    @Override
    public SqlGlobalVariables findMysqlGlobalVariables() {
        return new SqlGlobalVariables();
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

        SqlComment comment = SqlStringUtil.extractHeaderComment(sql);

        NodeInvokeResult execute;
        try {
            Map<String, String> headers = new HashMap<>();
            Long trace = comment != null ? comment.getTrace() : null;
            List<Integer> rpcIds = comment != null ? comment.getRpcIds() : null;
            execute = invoke(sql, headers, new ProtocolContext(), command -> {
                boolean isSysTable = MysqlContent.SYS_DATABASE.contains(command.getNamespace());
                return isSysTable ? new SysProviderInterface(command.getNamespace(), command.getModule(), command.getAlias(), planHandler()) : nodeHandler().makeNode(command);
            }, trace, rpcIds);
        } catch (SqlParseException e) {
            logger.error("[protofuse] sql:" + sql + "\n", e);
            throw e;
        }
        // 如果没有结果, 说明不是一个常规的查询语句,返回ok即可,如果报错,则在外部已经进行了try,catch
        if (execute == null || CollectionUtil.isEmpty(execute.getFieldInfos())) {
            result.add(new OkResponse(SqlTypeEnum.NULL));
            return result;
        }
        result.add(new ResultSetResponse(execute.getFieldInfos(), execute.getResult()));
        return result;
    }

    public PlanHandler planHandler() {
        return new PlanHandler() {

            @Override
            public List<ModuleDTO> findModuleByUserIdAndNamespace(Long userId, List<String> namespaces) {
                return AbstractMysqlProtofuseHandler.this.findTableByUserIdAndNamespace(userId, namespaces);
            }

            @Override
            public List<LoginUserDTO> queryUser() {
                return AbstractMysqlProtofuseHandler.this.queryLoginUser();
            }

            @Override
            public List<NamespaceInfo> getAllNamespaceInfo() {
                return AbstractMysqlProtofuseHandler.this.getAllNamespaceInfo();
            }

            @Override
            public List<ModuleDTO> queryModule() {
                return AbstractMysqlProtofuseHandler.this.queryModule();
            }
        };
    }


    /**
     * 查询当前登录的user
     *
     * @return
     */
    @Override
    public List<LoginUserDTO> queryLoginUser() {
        return Collections.singletonList(ProtofuseContent.getCallerInfo().getUserDTO());
    }

    /**
     * 查询调用的表的信息
     *
     * @return
     */
    @Override
    public List<ModuleDTO> queryModule() {
        return queryModule(new TableQuery());
    }

    public AbstractNodeHandler nodeHandler() {
        return new AbstractNodeHandler() {

            /**
             * 根据命名空间和模块和调用类型获取节点构建信息
             *
             * @param namespace
             * @param module
             *
             * @return
             */
            @Override
            public NodeModuleInfo findInfo(String namespace, String module, InvokeTypeEnum typeEnum) {
                return AbstractMysqlProtofuseHandler.this.findInfo(namespace, module, typeEnum);
            }

        };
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
    protected abstract NodeModuleInfo findInfo(String database, String table, InvokeTypeEnum typeEnum);


    /**
     * 登录成功回调
     *
     * @param command      登录请求
     * @param mysqlTcpLink 登录ip
     * @param userContext  findByUsername时userContext方法返回的值
     *
     * @return
     */
    protected abstract LoginUserDTO buildLoginUserAfterLoginSuccess(MysqlAuthCommand command, MysqlTcpLink mysqlTcpLink, Object userContext);

    /**
     * 根据用户名获取用户信息,需要返回明文密码
     *
     * @param username
     *
     * @return
     */
    protected abstract LoginUserHandler findByUsername(String username);

    /**
     * 登录时获取用户相关信息
     */
    public interface LoginUserHandler {

        /**
         * 密码明文
         *
         * @return
         */
        String password();

        /**
         * 用户信息
         *
         * @return
         */
        Object userContext();

    }


}

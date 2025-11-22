package top.uhyils.usher.mysql;


import cn.hutool.core.collection.CollectionUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import java.io.IOException;
import java.net.InetSocketAddress;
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
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.mysql.content.MySqlLoginInfoHelper;
import top.uhyils.usher.mysql.content.MysqlContent;
import top.uhyils.usher.mysql.enums.MysqlCommandTypeEnum;
import top.uhyils.usher.mysql.enums.MysqlHandlerStatusEnum;
import top.uhyils.usher.mysql.enums.SqlTypeEnum;
import top.uhyils.usher.mysql.node.SysProviderCallNode;
import top.uhyils.usher.mysql.pojo.DTO.LoginResInfo;
import top.uhyils.usher.mysql.pojo.cqe.MysqlCommand;
import top.uhyils.usher.mysql.pojo.cqe.TableQuery;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComBinlogDumpCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComChangeUserCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComConnectCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComConnectOutCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComCreateDbCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComDebugCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComDelayedInsertCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComDropDbCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComFieldListCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComInitDbCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComPingCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComProcessInfoCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComProcessKillCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComQueryCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComQuitCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComRefreshCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComRegisterSlaveCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComSetOptionCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComShutdownCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComSleepCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStatisticsCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStmtCloseCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStmtExecuteCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStmtFetchCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStmtPrepareCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStmtResetCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComStmtSendLongDataCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComTableDumpCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.ComTimeCommand;
import top.uhyils.usher.mysql.pojo.cqe.impl.MysqlAuthCommand;
import top.uhyils.usher.mysql.pojo.entity.MysqlTcpLink;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.AuthResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ErrResponse;
import top.uhyils.usher.mysql.pojo.response.impl.OkResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ResultSetResponse;
import top.uhyils.usher.mysql.util.MysqlUtil;
import top.uhyils.usher.mysql.util.Proto;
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
 * 抽象MySQL协议处理器，用于处理与MySQL客户端之间的通信、认证及SQL执行等操作。
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时42分
 */
public abstract class AbstractMysqlProtofuseHandler extends AbstractProtocolCoreHandler implements MysqlProtofuseHandler {

    /**
     * MySQL登录验证逻辑。根据用户名和挑战信息校验密码是否匹配。
     *
     * @param command      客户端发送的认证命令对象，包含用户名、挑战信息等
     * @param mysqlTcpLink 当前TCP连接信息，包括随机种子等用于加密的数据
     *
     * @return 登录结果信息，包含用户信息或错误提示
     */
    @Override
    public LoginResInfo mysqlLogin(MysqlAuthCommand command, MysqlTcpLink mysqlTcpLink) {
        LoginUserHandler userHandler = findByUsername(command.getUsername());

        // 对密码进行二次加密并与客户端传来的挑战值比较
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
     * 当通道激活（即新连接建立）时触发此方法。
     * 初始化连接信息，向客户端发送初始握手包。
     *
     * @param mysqlChannel Netty通道对象，代表一个TCP连接
     */
    @Override
    public void onChannelActive(Channel mysqlChannel) {

        //入口连接
        InetSocketAddress inetSocketAddress = (InetSocketAddress) mysqlChannel.localAddress();

        MysqlTcpLink value = MysqlTcpLink.build(mysqlChannel.id(), inetSocketAddress);
        value.addToLocalCache();
        ProtofuseSession protofuseSession = ProtofuseContent.initCallerInfo();
        logger.info("[protofuse] mysql 连接! ip:{}", inetSocketAddress.toString());
        AuthResponse authResponse = AuthResponse.build();
        List<byte[]> msgs = authResponse.toByte();
        value.getAndIncrementStatus();
        value.addIndex();

        for (byte[] msg : msgs) {
            if (logger.isDebugEnabled()) {
                logger.debug("[protofuse] mysql服务端初始发送握手信息:\n" + MysqlUtil.dump(msg));
            }
            ByteBuf buf = Unpooled.buffer();
            buf.writeBytes(msg);
            mysqlChannel.writeAndFlush(buf);
        }
    }


    /**
     * 当处理器被移除时调用该方法，清理相关资源。
     *
     * @param ctx Netty上下文对象
     */
    @Override
    public void onHandlerRemoved(ChannelHandlerContext ctx) {
        logger.info("[protofuse] mysql 断开连接! ip:{}", ctx.channel().remoteAddress());
        MysqlContent.MYSQL_TCP_INFO.remove();
    }


    /**
     * 捕获异常事件，屏蔽部分可忽略的网络中断异常，其余异常记录日志并关闭连接。
     *
     * @param ctx Netty上下文对象
     * @param e   异常对象
     */
    @Override
    public void onExceptionCaught(ChannelHandlerContext ctx, Throwable e) {

        // 屏蔽特定的连接重置异常
        if (e instanceof IOException && e.getMessage().contains("你的主机中的软件中止了一个已建立的连接")) {
            // 只记录debug级别日志，不记录error
            logger.debug("[protofuse] Connection reset by client: " + ctx.channel().remoteAddress());
        } else {
            // 记录其他异常
            logger.error("[protofuse] Exception in channel handler", e);
            sendResponse(ctx.channel(), ErrResponse.build(normalErrorMsg()));
        }

        Channel channel = ctx.channel();
        if (channel.isActive()) {
            ctx.close();
        }
    }

    /**
     * 接收来自客户端的消息字节流，解析成对应命令并执行。
     *
     * @param ctx        Netty上下文对象
     * @param mysqlBytes 来自客户端的原始字节数组消息
     */
    @Override
    public void onChannelRead(ChannelHandlerContext ctx, byte[] mysqlBytes) throws Exception {

        Channel channel = ctx.channel();
        MysqlTcpLink mysqlTcpLink = MysqlTcpLink.findByCache();
        // mysql 此次请求携带的信息
        //初始化index为客户端发过来的index
        mysqlTcpLink.changeIndex(findIndex(mysqlBytes));
        try {
            // 1.判断请求登录情况
            MysqlCommand mysqlCommand = findCommandByStatus(mysqlTcpLink, mysqlBytes);
            List<MysqlResponse> invoke = mysqlCommand.invoke();
            // mysql协议响应前切面
            beforeChannelReadDoResponse(ctx, ProtofuseContent.getCallerInfo(), invoke);
            sendResponse(channel, invoke);
            mysqlTcpLink.getAndIncrementStatus();
            // mysql协议响应后切面
            afterChannelReadDoResponse(ctx, ProtofuseContent.getCallerInfo(), invoke);

        } catch (ProtofuseException e) {
            logger.error("", e);
            sendResponse(channel, ErrResponse.build(e.getLocalizedMessage()));
            closeOnFlush(channel);
        } finally {
            MySqlLoginInfoHelper.clean();
        }
    }

    /**
     * 获取全局系统变量配置。
     *
     * @return 返回当前系统的全局变量配置对象
     */
    @Override
    public SqlGlobalVariables findMysqlGlobalVariables() {
        return new SqlGlobalVariables();
    }

    /**
     * 执行给定的SQL语句，支持查询、更新等多种操作。
     *
     * @param sql 待执行的SQL字符串
     *
     * @return 执行结果封装为MysqlResponse列表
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
                return isSysTable ? new SysProviderCallNode(command.getNamespace(), command.getModule(), command.getAlias(), planHandler()) : nodeHandler().makeNode(command);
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

    /**
     * 查询当前登录用户的详细信息。
     *
     * @return 包含当前登录用户信息的列表
     */
    @Override
    public List<LoginUserDTO> queryLoginUser() {
        return Collections.singletonList(ProtofuseContent.getCallerInfo().getUserDTO());
    }

    /**
     * 查询所有可用模块信息。
     *
     * @return 模块信息列表
     */
    @Override
    public List<ModuleDTO> queryModule() {
        return queryModule(new TableQuery());
    }

    /**
     * 常规错误信息,未识别的异常通通报这个错
     *
     * @return
     */
    protected String normalErrorMsg() {
        return "系统错误,请联系管理员!";
    }

    /**
     * 创建节点处理器实例，用于根据命名空间和模块名称查找节点信息。
     *
     * @return AbstractNodeHandler实例
     */
    protected AbstractNodeHandler nodeHandler() {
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
     * 构建计划处理器实例，提供模块、命名空间等相关信息查询功能。
     *
     * @return PlanHandler实例
     */
    protected PlanHandler planHandler() {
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
     * 关闭指定的Netty通道。
     *
     * @param mysqlChannel 需要关闭的Netty通道
     */
    protected void closeOnFlush(Channel mysqlChannel) {
        if (mysqlChannel != null && mysqlChannel.isActive()) {
            mysqlChannel.writeAndFlush(Unpooled.EMPTY_BUFFER).addListener(ChannelFutureListener.CLOSE);
        }
    }

    /**
     * mysql协议响应前切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    protected void beforeChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {

    }

    /**
     * mysql协议响应后切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    protected void afterChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<MysqlResponse> invoke) {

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
     * 发送回应
     *
     * @param invoke
     */
    protected void sendResponse(Channel mysqlChannel, MysqlResponse invoke) {
        sendResponse(mysqlChannel, Collections.singletonList(invoke));
    }

    /**
     * 发送数据
     *
     * @param msg
     */
    private void send(Channel mysqlChannel, byte[] msg) {
        ByteBuf buf = Unpooled.buffer();
        buf.writeBytes(msg);
        mysqlChannel.writeAndFlush(buf);
    }

    /**
     * 发送回应
     *
     * @param invokes
     */
    private void sendResponse(Channel mysqlChannel, List<MysqlResponse> invokes) {
        if (CollectionUtil.isEmpty(invokes)) {
            return;
        }
        try {
            List<byte[]> finalResponse = new ArrayList<>();
            for (MysqlResponse mysqlResponse : invokes) {
                finalResponse.addAll(mysqlResponse.toByte());
            }
            byte[] bytes = MysqlUtil.mergeListBytes(finalResponse);
            if (logger.isDebugEnabled()) {
                logger.debug("[protofuse] mysql回应:\n" + MysqlUtil.dump(bytes));
            }
            send(mysqlChannel, bytes);
        } catch (ProtofuseException ae) {
            throw ae;
        } catch (Exception e) {
            logger.error("", e);
            throw new ProtofuseException("系统错误,请联系管理员或查询日志!");
        }
    }

    /**
     * 处理请求
     */
    private MysqlCommand parseForCommand(byte[] mysqlBytes) {
        // 2.判断为已登录,加载并解析请求
        MysqlCommandTypeEnum load = MysqlUtil.load(mysqlBytes);
        // 3.获取请求
        return doFindCommand(mysqlBytes, load);
    }

    /**
     * 根据命令类型解析具体命令对象。
     *
     * @param mysqlBytes 客户端发送的原始字节流
     * @param parse      命令类型枚举
     *
     * @return 对应类型的命令对象
     */
    private MysqlCommand doFindCommand(byte[] mysqlBytes, MysqlCommandTypeEnum parse) {
        switch (parse) {
            /*这里是需要发送往后台进行处理的请求类型*/
            case COM_QUERY:
                // sql查询请求
                return new ComQueryCommand(mysqlBytes, this);

            case COM_STMT_EXECUTE:
                // 执行预处理语句
                return new ComStmtExecuteCommand(mysqlBytes, this);

            case COM_INIT_DB:
                return new ComInitDbCommand(mysqlBytes, this);

            case COM_FIELD_LIST:
                // 字段获取请求
                return new ComFieldListCommand(mysqlBytes);

            case COM_TABLE_DUMP:
                // 表结构获取请求
                return new ComTableDumpCommand(mysqlBytes);



            /*以下是不需要发送往服务器进行处理的请求类型*/

            /* 这里是和服务器相关的请求类型*/
            case COM_PROCESS_INFO:
                return new ComProcessInfoCommand(mysqlBytes);

            case COM_PROCESS_KILL:
                return new ComProcessKillCommand(mysqlBytes);

            case COM_STATISTICS:
                return new ComStatisticsCommand(mysqlBytes);

            /*正常请求*/
            case COM_STMT_SEND_LONG_DATA:
                return new ComStmtSendLongDataCommand(mysqlBytes);

            case COM_STMT_PREPARE:
                return new ComStmtPrepareCommand(mysqlBytes);

            case COM_PING:
                return new ComPingCommand(mysqlBytes);

            case COM_QUIT:
                return new ComQuitCommand(mysqlBytes);

            case COM_TIME:
                return new ComTimeCommand(mysqlBytes);

            case COM_DEBUG:
                return new ComDebugCommand(mysqlBytes);

            case COM_SLEEP:
                return new ComSleepCommand(mysqlBytes);

            case COM_CONNECT:
                return new ComConnectCommand(mysqlBytes);

            case COM_DROP_DB:
                return new ComDropDbCommand(mysqlBytes);

            case COM_REFRESH:
                return new ComRefreshCommand(mysqlBytes);

            case COM_SHUTDOWN:
                return new ComShutdownCommand(mysqlBytes);

            case COM_CREATE_DB:
                return new ComCreateDbCommand(mysqlBytes);

            case COM_SET_OPTION:
                return new ComSetOptionCommand(mysqlBytes);

            case COM_STMT_CLOSE:
                return new ComStmtCloseCommand(mysqlBytes);

            case COM_STMT_FETCH:
                return new ComStmtFetchCommand(mysqlBytes);

            case COM_STMT_RESET:
                return new ComStmtResetCommand(mysqlBytes);

            case COM_BINLOG_DUMP:
                return new ComBinlogDumpCommand(mysqlBytes);

            case COM_CHANGE_USER:
                return new ComChangeUserCommand(mysqlBytes);

            case COM_CONNECT_OUT:
                return new ComConnectOutCommand(mysqlBytes);

            case COM_DELAYED_INSERT:
                return new ComDelayedInsertCommand(mysqlBytes);

            case COM_REGISTER_SLAVE:
                return new ComRegisterSlaveCommand(mysqlBytes);

            default:
                throw new ProtofuseException("未找到协议对应的请求类型");
        }

    }

    /**
     * 提取客户端发送的索引号。
     *
     * @param mysqlBytes 客户端发送的原始字节流
     *
     * @return 索引号
     */
    private long findIndex(byte[] mysqlBytes) {
        Proto proto = new Proto(mysqlBytes);
        proto.getFixedInt(3);
        return proto.getFixedInt(1);
    }

    /**
     * 根据当前连接状态决定如何解析客户端命令。
     *
     * @param mysqlTcpLink 当前TCP连接信息
     * @param mysqlBytes   客户端发送的原始字节流
     *
     * @return 解析得到的命令对象
     */
    private MysqlCommand findCommandByStatus(MysqlTcpLink mysqlTcpLink, byte[] mysqlBytes) {
        ProtofuseSession protofuseSession = ProtofuseContent.getCallerInfo();
        MysqlHandlerStatusEnum status = mysqlTcpLink.status();
        MysqlCommand mysqlCommand = null;
        switch (status) {
            case FIRST_SIGHT:
                // 第一次见,默认为登录请求
                mysqlCommand = new MysqlAuthCommand(mysqlBytes, this);
                break;
            case PASSED:
                // 其他状态,正确接收请求
                MySqlLoginInfoHelper.setUser(protofuseSession.getUserDTO());
                MySqlLoginInfoHelper.setIp(mysqlTcpLink.findLocalAddress().getAddress().getHostAddress());
                mysqlCommand = parseForCommand(mysqlBytes);
                break;
            case OVER:
                // 已经结束,不再接收请求
            default:
                throw new ProtofuseException("请求已经结束,请不要再次请求");
        }
        return mysqlCommand;
    }

    /**
     * 登录时使用的用户信息处理器接口定义。
     */
    public interface LoginUserHandler {

        /**
         * 获取用户的明文密码。
         *
         * @return 明文密码字符串
         */
        String password();

        /**
         * 获取额外的用户上下文信息。
         *
         * @return 用户上下文对象
         */
        Object userContext();

    }


}

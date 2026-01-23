package top.uhyils.usher.redis;


import cn.hutool.core.collection.CollectionUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.info.SqlGlobalVariables;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.protocol.AbstractProtocolCoreHandler;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.content.RedisLoginInfoHelper;
import top.uhyils.usher.redis.pojo.cqe.command.RedisCommandFactory;
import top.uhyils.usher.redis.pojo.cqe.command.SimpleRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.resp.RedisRespFactory;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;
import top.uhyils.usher.redis.pojo.entity.RedisTcpLink;
import top.uhyils.usher.redis.util.RedisProto;
import top.uhyils.usher.redis.util.RedisUtil;
import top.uhyils.usher.ustream.UStream;

/**
 * 抽象Redis协议处理器，用于处理与Redis客户端之间的通信、认证及SQL执行等操作。
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月18日 15时42分
 */
public abstract class AbstractRedisProtofuseHandler extends AbstractProtocolCoreHandler implements RedisProtofuseHandler {

    //    /**
    //     * Redis登录验证逻辑。根据用户名和挑战信息校验密码是否匹配。
    //     *
    //     * @param redisCommand 客户端发送的认证命令对象，包含用户名、挑战信息等
    //     * @param redisTcpLink 当前TCP连接信息，包括随机种子等用于加密的数据
    //     *
    //     * @return 登录结果信息，包含用户信息或错误提示
    //     */
    //    @Override
    //    public LoginResInfo redisLogin(RedisAuthCommand redisCommand, RedisTcpLink redisTcpLink) {
    //        LoginUserHandler userHandler = findByUsername(redisCommand.getUsername());
    //
    //        // 对密码进行二次加密并与客户端传来的挑战值比较
    //        byte[] bytes = RedisUtil.encodePassword(userHandler.password().getBytes(StandardCharsets.UTF_8), redisTcpLink.randomByte());
    //        String userPassword = Base64.encodeBase64String(bytes);
    //        boolean equals = Objects.equals(userPassword, redisCommand.getChallenge());
    //
    //        // 1.判断密码是否正确
    //        if (equals) {
    //            // 2.登录成功  注意: 登录成功后,需要将用户信息存入tcp连接的缓存中,不需要token,和redis
    //
    //            // 登录成功回调
    //            LoginUserDTO sqlUserDTO = buildLoginUserAfterLoginSuccess(redisCommand, redisTcpLink, userHandler.userContext());
    //            return LoginResInfo.buildSuccess(sqlUserDTO);
    //        }
    //        return LoginResInfo.buildError("密码错误,密码请使用secretKey");
    //    }


    /**
     * 当通道激活（即新连接建立）时触发此方法。
     * 初始化连接信息，向客户端发送初始握手包。
     *
     * @param channel Netty通道对象，代表一个TCP连接
     */
    @Override
    public void onChannelActive(Channel channel) {

        //入口连接
        InetSocketAddress inetSocketAddress = (InetSocketAddress) channel.localAddress();

        RedisTcpLink value = RedisTcpLink.build(channel.id(), inetSocketAddress);
        value.addToLocalCache();
        ProtofuseContent.initCallerInfo();
        logger.info("[protofuse] redis 连接! ip:{}", inetSocketAddress.toString());
        value.getAndIncrementStatus();

    }


    /**
     * 当处理器被移除时调用该方法，清理相关资源。
     *
     * @param ctx Netty上下文对象
     */
    @Override
    public void onHandlerRemoved(ChannelHandlerContext ctx) {
        logger.info("[protofuse] redis 断开连接! ip:{}", ctx.channel().remoteAddress());
        RedisContent.REDIS_TCP_INFO.remove();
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
            sendResponse(ctx.channel(), RedisRespFactory.createErrorResponse(normalErrorMsg()));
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
     * @param redisBytes 来自客户端的原始字节数组消息
     */
    @Override
    public void onChannelRead(ChannelHandlerContext ctx, byte[] redisBytes) throws Exception {

        Channel channel = ctx.channel();
        RedisTcpLink redisTcpLink = RedisTcpLink.findByCache();
        // redis 此次请求携带的信息
        try {
            List<SimpleRedisResp> simpleRedisResps = new RedisProto(redisBytes).get_array_to_end();

            // 无请求
            if (CollectionUtil.isEmpty(simpleRedisResps)) {
                List<SimpleRedisResp> invoke = new ArrayList<>();
                sendResponse(ctx, invoke, channel, redisTcpLink);
                return;
            }

            // 带有attr的请求
            SimpleRedisResp simpleRedisResp = simpleRedisResps.get(0);
            if (simpleRedisResp instanceof AttributesRedisResp) {
                List<SimpleRedisCommand> simpleRedisCommands = RedisCommandFactory.create(this, (AttributesRedisResp) simpleRedisResp, simpleRedisResps.subList(1, simpleRedisResps.size()));
                List<SimpleRedisResp> list = UStream.of(simpleRedisCommands).flatMapSimple(SimpleRedisCommand::invoke).toList();
                sendResponse(ctx, list, channel, redisTcpLink);
                return;
            }

            // 批量请求
            List<SimpleRedisCommand> simpleRedisCommands = RedisCommandFactory.create(this, new AttributesRedisResp(), simpleRedisResps);
            List<SimpleRedisResp> list = UStream.of(simpleRedisCommands).flatMapSimple(SimpleRedisCommand::invoke).toList();
            sendResponse(ctx, list, channel, redisTcpLink);
            return;

        } catch (ProtofuseException e) {
            logger.error("", e);
            sendResponse(channel, RedisRespFactory.createErrorResponse(e.getLocalizedMessage()));
            closeOnFlush(channel);
        } finally {
            RedisLoginInfoHelper.clean();
        }
    }

    /**
     * 获取全局系统变量配置。
     *
     * @return 返回当前系统的全局变量配置对象
     */
    @Override
    public SqlGlobalVariables findRedisGlobalVariables() {
        return new SqlGlobalVariables();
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
                return AbstractRedisProtofuseHandler.this.findInfo(namespace, module, typeEnum);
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
                return AbstractRedisProtofuseHandler.this.findTableByUserIdAndNamespace(userId, namespaces);
            }

            @Override
            public List<LoginUserDTO> queryUser() {
                return AbstractRedisProtofuseHandler.this.queryLoginUser();
            }

            @Override
            public List<NamespaceInfo> getAllNamespaceInfo() {
                return AbstractRedisProtofuseHandler.this.getAllNamespaceInfo();
            }

            @Override
            public List<ModuleDTO> queryModule() {
                return AbstractRedisProtofuseHandler.this.queryModule();
            }
        };
    }

    /**
     * 关闭指定的Netty通道。
     *
     * @param redisChannel 需要关闭的Netty通道
     */
    protected void closeOnFlush(Channel redisChannel) {
        if (redisChannel != null && redisChannel.isActive()) {
            redisChannel.writeAndFlush(Unpooled.EMPTY_BUFFER).addListener(ChannelFutureListener.CLOSE);
        }
    }

    /**
     * redis协议响应前切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    protected void beforeChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<SimpleRedisResp> invoke) {

    }

    /**
     * redis协议响应后切面
     *
     * @param ctx
     * @param protofuseSession
     * @param invoke
     */
    protected void afterChannelReadDoResponse(ChannelHandlerContext ctx, ProtofuseSession protofuseSession, List<SimpleRedisResp> invoke) {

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

    //    /**
    //     * 登录成功回调
    //     *
    //     * @param command      登录请求
    //     * @param redisTcpLink 登录ip
    //     * @param userContext  findByUsername时userContext方法返回的值
    //     *
    //     * @return
    //     */
    //    protected abstract LoginUserDTO buildLoginUserAfterLoginSuccess(RedisAuthCommand command, RedisTcpLink redisTcpLink, Object userContext);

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
    protected void sendResponse(Channel channel, SimpleRedisResp invoke) {
        doSendResponse(channel, Collections.singletonList(invoke));
    }

    private void sendResponse(ChannelHandlerContext ctx, List<SimpleRedisResp> allResults, Channel channel, RedisTcpLink redisTcpLink) {
        // redis协议响应前切面
        beforeChannelReadDoResponse(ctx, ProtofuseContent.getCallerInfo(), allResults);
        doSendResponse(channel, allResults);
        redisTcpLink.getAndIncrementStatus();
        // redis协议响应后切面
        afterChannelReadDoResponse(ctx, ProtofuseContent.getCallerInfo(), allResults);
    }

    /**
     * 发送数据
     *
     * @param msg
     */
    private void send(Channel channel, byte[] msg) {
        ByteBuf buf = Unpooled.buffer();
        buf.writeBytes(msg);
        channel.writeAndFlush(buf);
    }

    /**
     * 发送回应
     *
     * @param invokes
     */
    private void doSendResponse(Channel channel, List<SimpleRedisResp> invokes) {
        if (CollectionUtil.isEmpty(invokes)) {
            return;
        }
        try {
            List<byte[]> finalResponse = new ArrayList<>();
            for (SimpleRedisResp redisResponse : invokes) {
                finalResponse.add(redisResponse.toByte());
            }
            byte[] bytes = RedisUtil.mergeListBytes(finalResponse);
            if (logger.isDebugEnabled()) {
                logger.debug("[protofuse] redis回应:\n" + RedisUtil.dump(bytes));
            }
            send(channel, bytes);
        } catch (ProtofuseException ae) {
            throw ae;
        } catch (Exception e) {
            logger.error("", e);
            throw new ProtofuseException("系统错误,请联系管理员或查询日志!");
        }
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

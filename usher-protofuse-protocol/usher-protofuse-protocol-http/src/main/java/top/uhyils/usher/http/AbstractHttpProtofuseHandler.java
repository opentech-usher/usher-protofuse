package top.uhyils.usher.http;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson2.JSONObject;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.context.TraceContext;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.protocol.AbstractProtocolCoreHandler;
import top.uhyils.usher.protocol.ProtocolContext;
import top.uhyils.usher.ustream.UStream;
import top.uhyils.usher.util.StringUtil;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月18日 11时13分
 */
public abstract class AbstractHttpProtofuseHandler extends AbstractProtocolCoreHandler implements HttpProtofuseHandler {

    /**
     * 请求中header中的token字段
     */
    private static final String TOKEN = "token";

    /**
     * 登录请求中header中的username字段
     */
    private static final String USERNAME = "username";

    /**
     * 登录请求中header中的password字段
     */
    private static final String PASSWORD = "password";


    private Logger logger = LoggerFactory.getLogger(AbstractHttpProtofuseHandler.class.getName());


    /**
     * 默认前缀,默认前缀为 : /protofuse-invoke
     *
     * @return
     */
    @Override
    public String defaultPrefixPath() {
        return "/protofuse-invoke";
    }

    @Override
    public FullHttpResponse buildFailPrefixResponse(FullHttpRequest fullHttpRequest) {

        FullHttpResponse response = new DefaultFullHttpResponse(fullHttpRequest.protocolVersion(), HttpResponseStatus.NOT_FOUND, Unpooled.copiedBuffer("未知的请求路径", StandardCharsets.UTF_8));

        // 设置响应头
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, "text/plain; charset=UTF-8");
        response.headers().set(HttpHeaderNames.CONTENT_LENGTH, response.content().readableBytes());
        return response;
    }

    /**
     * 处理请求
     *
     * @param namespace 请求命名空间
     * @param module    请求模块
     * @param method    请求方法
     * @param headers   请求头
     * @param param     请求入参
     * @param ctx       上下文
     * @param msg       请求
     */
    @Override
    public FullHttpResponse handle(String namespace, String module, HttpMethod method, HttpHeaders headers, JSONObject param, ChannelHandlerContext ctx, FullHttpRequest msg) {

        Map<String, String> headersMap = UStream.of(headers.entries()).toMap(Entry::getKey, Entry::getValue);
        NodeInvokeResult execute;

        // 处理链路追踪
        String traceIdStr = headersMap.get(TraceContext.HTTP_HEADER_TRACE_ID);
        String rpcIdStr = headersMap.get(TraceContext.HTTP_HEADER_RPC);
        List<String> lastRpcIds = null;
        if (StringUtil.isNotEmpty(rpcIdStr)) {
            String[] split = rpcIdStr.split("\\.");
            lastRpcIds = CollectionUtil.toList(split);
        }
        Long traceId = null;
        if (traceIdStr != null && StringUtil.isDigit(traceIdStr)) {
            traceId = Long.parseLong(traceIdStr);
        }
        List<Integer> rpcIds = null;
        if (CollectionUtil.isNotEmpty(lastRpcIds)) {
            rpcIds = UStream.of(lastRpcIds).map(t -> Integer.parseInt(t)).toList();
        }

        try {
            execute = invoke(namespace, module, param, headersMap, new ProtocolContext(), command -> nodeHandler().makeNode(command), traceId, rpcIds);
        } catch (SqlParseException e) {
            logger.error("[protofuse] http协议,namespace:" + namespace + ", module:" + module + "\n", e);
            throw e;
        }
        // 如果没有结果, 说明不是一个常规的查询语句,返回ok即可,如果报错,则在外部已经进行了try,catch
        if (execute == null || CollectionUtil.isEmpty(execute.getFieldInfos())) {
            return buildSuccessResponse(null, null);
        }
        // 正常返回
        return buildSuccessResponse(execute.getFieldInfos(), execute.getResult());
    }

    public AbstractNodeHandler nodeHandler() {
        return new AbstractNodeHandler() {

            /**
             * 根据命名空间和模块名称和调用类型获取节点构建信息
             *
             * @param namespace
             * @param module
             *
             * @return
             */
            @Override
            public NodeModuleInfo findInfo(String namespace, String module, InvokeTypeEnum typeEnum) {
                return AbstractHttpProtofuseHandler.this.findInfo(namespace, module, typeEnum);
            }

        };
    }

    /**
     * 处理异常
     *
     * @param e
     * @param ctx
     * @param msg
     *
     * @return
     */
    @Override
    public FullHttpResponse handleExceptionResponse(Exception e, ChannelHandlerContext ctx, FullHttpRequest msg) {
        if (e instanceof ProtofuseException) {
            // todo 内部错误
        }
        // 创建错误信息JSON
        JSONObject errorResponse = new JSONObject();
        errorResponse.put("code", 500);
        errorResponse.put("message", e.getMessage());
        errorResponse.put("timestamp", System.currentTimeMillis());

        // 转换为字节
        byte[] contentBytes = errorResponse.toJSONString().getBytes(StandardCharsets.UTF_8);

        // 构建HTTP响应
        FullHttpResponse response = new DefaultFullHttpResponse(
            msg.protocolVersion(),
            HttpResponseStatus.INTERNAL_SERVER_ERROR,
            Unpooled.copiedBuffer(contentBytes)
        );

        // 设置响应头
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, "application/json; charset=UTF-8");
        response.headers().set(HttpHeaderNames.CONTENT_LENGTH, contentBytes.length);

        return response;

    }

    /**
     * 检查是否已经登录
     *
     * @param namespace 请求命名空间
     * @param module    请求模块
     * @param method    请求方法
     * @param headers   请求头
     * @param ctx
     * @param msg       请求
     *
     * @return
     */
    @Override
    public LoginUserDTO checkLogin(String namespace, String module, HttpMethod method, HttpHeaders headers, ChannelHandlerContext ctx, FullHttpRequest msg) {

        InetSocketAddress remoteAddress = (InetSocketAddress) ctx.channel().remoteAddress();
        String clientIp = remoteAddress.getAddress().getHostAddress();

        // 1. 检查headers中是否存在token,如果存在且可以正常解析,则已经登录
        String token = headers.get(TOKEN);
        if (token != null && !token.isEmpty()) {
            LoginUserDTO loginUserDTO = validateToken(token, clientIp);

            ProtofuseSession userInfo = new ProtofuseSession();
            userInfo.setNamespace(namespace);
            userInfo.setUserDTO(loginUserDTO);
            ProtofuseContent.setCallerInfo(userInfo);
            return loginUserDTO;
        }

        // 2. 检查headers中是否存在username和password, 如果存在,则去登录,如果登录成功,则返回成功
        String username = headers.get(USERNAME);
        String password = headers.get(PASSWORD);
        if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
            LoginUserDTO loginUserDTO = authenticateUser(username, password, clientIp);
            ProtofuseSession userInfo = new ProtofuseSession();
            userInfo.setNamespace(namespace);
            userInfo.setUserDTO(loginUserDTO);
            ProtofuseContent.setCallerInfo(userInfo);
            return loginUserDTO;
        }

        return null;
    }

    /**
     * 构建需要登录的响应
     *
     * @param msg
     *
     * @return
     */
    @Override
    public FullHttpResponse buildNeedLoginResponse(FullHttpRequest msg) {
        // 创建错误信息JSON
        JSONObject errorResponse = new JSONObject();
        errorResponse.put("code", 401);
        errorResponse.put("message", "需要登录");
        errorResponse.put("timestamp", System.currentTimeMillis());

        // 转换为字节
        byte[] contentBytes = errorResponse.toJSONString().getBytes(StandardCharsets.UTF_8);

        // 构建HTTP响应
        FullHttpResponse response = new DefaultFullHttpResponse(
            msg.protocolVersion(),
            HttpResponseStatus.UNAUTHORIZED,
            Unpooled.copiedBuffer(contentBytes)
        );

        // 设置响应头
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, "application/json; charset=UTF-8");
        response.headers().set(HttpHeaderNames.CONTENT_LENGTH, contentBytes.length);

        return response;
    }

    protected abstract LoginUserDTO authenticateUser(String username, String password, String clientIp);

    /**
     * 验证token是否正确
     *
     * @param token
     * @param clientIp
     *
     * @return
     */
    protected abstract LoginUserDTO validateToken(String token, String clientIp);

    /**
     * 构建成功返回
     *
     * @param fieldInfos 返回字段
     * @param results    返回结果
     *
     * @return
     */
    protected abstract FullHttpResponse buildSuccessResponse(List<FieldInfo> fieldInfos, List<JSONObject> results);

    /**
     * 根据数据库和表名获取节点构建信息
     *
     * @param namespace
     * @param module
     * @param typeEnum
     *
     * @return
     */
    protected abstract NodeModuleInfo findInfo(String namespace, String module, InvokeTypeEnum typeEnum);
}

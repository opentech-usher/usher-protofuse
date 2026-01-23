package top.uhyils.usher.http.netty;


import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.QueryStringDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.http.HttpProtofuseHandler;

/**
 * http相关处理
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月24日 16时52分
 */
public class HttpNettyHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    /**
     * url分隔符
     */
    private static final String SEPARATOR = "/";

    private final HttpProtofuseHandler httpProtocolHandler;

    private final Logger logger = LoggerFactory.getLogger(HttpNettyHandler.class);

    public HttpNettyHandler(HttpProtofuseHandler httpProtocolHandler) {
        this.httpProtocolHandler = httpProtocolHandler;
    }

    /**
     * Is called for each message of type {@link FullHttpRequest}.
     *
     * @param ctx the {@link ChannelHandlerContext} which this {@link SimpleChannelInboundHandler}
     *            belongs to
     * @param msg the message to handle
     *
     * @throws Exception is thrown if an error occurred
     */
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest msg) throws Exception {
        String uri = msg.uri();
        HttpMethod method = msg.method();
        HttpHeaders headers = msg.headers();

        // 检查URI是否包含指定前缀
        String prefix = httpProtocolHandler.defaultPrefixPath();
        int minLength;
        // 提取指定前缀后面的部分作为servicePath
        String servicePath;

        if (!uri.contains(prefix)) {
            returnFailPrefixResponse(ctx, msg);
            return;
        } else if ((minLength = uri.indexOf(prefix) + prefix.length()) == uri.length()) {
            returnFailPrefixResponse(ctx, msg);
            return;
        } else if (!(servicePath = uri.substring(minLength + 1)).contains(SEPARATOR)) {
            returnFailPrefixResponse(ctx, msg);
            return;
        } else if (servicePath.indexOf(SEPARATOR) != servicePath.lastIndexOf(SEPARATOR)) {
            returnFailPrefixResponse(ctx, msg);
            return;
        }
        String[] split = servicePath.split(SEPARATOR);
        String namespace = split[0];
        String module = split[1];

        // 检查是否在白名单中
        if (!httpProtocolHandler.isWhitelistPath(namespace, module, method)) {
            // 检查是否已经登录
            LoginUserDTO loginUserDTO = httpProtocolHandler.checkLogin(namespace, module, method, headers, ctx, msg);
            if (loginUserDTO == null) {
                FullHttpResponse response = httpProtocolHandler.buildNeedLoginResponse(msg);
                // 发送响应并关闭连接
                ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
                return;
            }
        } else {
            ProtofuseContent.initCallerInfo(namespace);
        }

        JSONObject param = null;

        // 根据请求方法解析参数：POST/PUT 使用 JSON Body；GET/DELETE 使用 URL 查询参数
        if (method == HttpMethod.POST || method == HttpMethod.PUT) {
            String contentType = headers.get(HttpHeaderNames.CONTENT_TYPE);
            if (contentType != null && contentType.contains("application/json")) {
                // 获取 JSON 数据
                String jsonBody = msg.content().toString(StandardCharsets.UTF_8);
                param = JSONObject.parse(jsonBody);
            }
        } else if (method == HttpMethod.GET || method == HttpMethod.DELETE) {
            // 从查询参数中获取数据
            QueryStringDecoder queryStringDecoder = new QueryStringDecoder(uri);
            Map<String, List<String>> parameters = queryStringDecoder.parameters();
            // 将查询参数转换为JSONObject
            param = new JSONObject();
            for (Entry<String, List<String>> entry : parameters.entrySet()) {
                String key = entry.getKey();
                List<String> values = entry.getValue();
                if (values.size() == 1) {
                    param.put(key, values.get(0));
                } else {
                    param.put(key, values);
                }
            }
        }
        FullHttpResponse response = null;
        try {
            // 调用httpServiceHandler处理请求
            response = httpProtocolHandler.handle(namespace, module, method, headers, param, ctx, msg);
            // 响应版本和请求版本一致
            response.setProtocolVersion(msg.protocolVersion());
        } catch (Exception e) {
            logger.error("", e);
            response = httpProtocolHandler.handleExceptionResponse(e, ctx, msg);
        } finally {
            // 发送响应并关闭连接
            ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
        }
    }

    private void returnFailPrefixResponse(ChannelHandlerContext ctx, FullHttpRequest msg) {
        // 构建默认响应
        FullHttpResponse response = httpProtocolHandler.buildFailPrefixResponse(msg);
        // 发送响应并关闭连接
        ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
    }
}

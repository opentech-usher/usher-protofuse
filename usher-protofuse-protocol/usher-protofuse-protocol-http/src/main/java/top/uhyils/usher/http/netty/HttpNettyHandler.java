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
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * http相关处理
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月24日 16时52分
 */
public class HttpNettyHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    private static final String separator = "/";

    private final HttpServiceHandler httpServiceHandler;

    private final Logger logger = LoggerFactory.getLogger(HttpNettyHandler.class);

    public HttpNettyHandler(HttpServiceHandler httpServiceHandler) {
        this.httpServiceHandler = httpServiceHandler;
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
        String prefix = httpServiceHandler.defaultPrefixPath();
        int minLength;
        // 提取指定前缀后面的部分作为servicePath
        String servicePath;

        if (!uri.contains(prefix)) {
            returnFailPrefixResponse(ctx, msg);
            return;
        } else if ((minLength = uri.indexOf(prefix) + prefix.length()) == uri.length()) {
            returnFailPrefixResponse(ctx, msg);
            return;
        } else if (!(servicePath = uri.substring(minLength + 1)).contains(separator)) {
            returnFailPrefixResponse(ctx, msg);
            return;
        } else if (servicePath.indexOf("/") != servicePath.lastIndexOf("/")) {
            returnFailPrefixResponse(ctx, msg);
            return;
        }
        String[] split = servicePath.split("/");
        String namespace = split[0];
        String module = split[1];

        // 检查是否在白名单中
        if (!httpServiceHandler.isWhitelistPath(namespace, module, method)) {
            // 检查是否已经登录
            LoginUserDTO loginUserDTO = httpServiceHandler.checkLogin(namespace, module, method, headers, ctx, msg);
            if (loginUserDTO == null) {
                FullHttpResponse response = httpServiceHandler.buildNeedLoginResponse(msg);
                // 发送响应并关闭连接
                ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
                return;
            }
        }


        JSONObject param = null;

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
            response = httpServiceHandler.handle(namespace, module, method, headers, param, ctx, msg);
            // 响应版本和请求版本一致
            response.setProtocolVersion(msg.protocolVersion());
        } catch (Exception e) {
            logger.error("", e);
            response = httpServiceHandler.handleExceptionResponse(e, ctx, msg);
        } finally {
            // 发送响应并关闭连接
            ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
        }
    }

    private void returnFailPrefixResponse(ChannelHandlerContext ctx, FullHttpRequest msg) {
        // 构建默认响应
        FullHttpResponse response = httpServiceHandler.buildFailPrefixResponse(msg);
        // 发送响应并关闭连接
        ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
    }
}

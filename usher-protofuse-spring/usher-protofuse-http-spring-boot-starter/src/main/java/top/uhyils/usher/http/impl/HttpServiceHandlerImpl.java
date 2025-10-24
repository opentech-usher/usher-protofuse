package top.uhyils.usher.http.impl;


import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import top.uhyils.usher.http.HttpProtofuseHandler;
import top.uhyils.usher.http.netty.HttpServiceHandler;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月24日 17时05分
 */
public class HttpServiceHandlerImpl implements HttpServiceHandler {

    private final HttpProtofuseHandler httpServiceHandler;

    public HttpServiceHandlerImpl(HttpProtofuseHandler httpServiceHandler) {
        this.httpServiceHandler = httpServiceHandler;
    }

    /**
     * 默认前缀,默认前缀为 : /protofuse-invoke
     *
     * @return
     */
    @Override
    public String defaultPrefixPath() {
        return httpServiceHandler.defaultPrefixPath();
    }

    @Override
    public FullHttpResponse buildFailPrefixResponse(FullHttpRequest fullHttpRequest) {
        return httpServiceHandler.buildFailPrefixResponse(fullHttpRequest);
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
        return httpServiceHandler.handle(namespace, module, method, headers, param, ctx, msg);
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
        return httpServiceHandler.handleExceptionResponse(e, ctx, msg);
    }
}

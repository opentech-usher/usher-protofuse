package top.uhyils.usher.http.impl;


import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.http.HttpProtofuseHandler;
import top.uhyils.usher.http.netty.HttpProtocolHandler;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月24日 17时05分
 */
public class HttpProtocolHandlerImpl implements HttpProtocolHandler {

    private final HttpProtofuseHandler httpServiceHandler;

    public HttpProtocolHandlerImpl(HttpProtofuseHandler httpServiceHandler) {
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
        return httpServiceHandler.checkLogin(namespace, module, method, headers, ctx, msg);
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
        return httpServiceHandler.buildNeedLoginResponse(msg);
    }

    /**
     * 检查是否在白名单中
     *
     * @param namespace 请求命名空间
     * @param module    请求模块
     * @param method    请求方法
     *
     * @return
     */
    @Override
    public boolean isWhitelistPath(String namespace, String module, HttpMethod method) {
        return httpServiceHandler.isWhitelistPath(namespace, module, method);
    }
}

package top.uhyils.usher.http.netty;


import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * http相关处理
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月24日 16时52分
 */
public interface HttpProtocolHandler {

    /**
     * 默认前缀,默认前缀为 : /protofuse-invoke
     *
     * @return
     */
    String defaultPrefixPath();

    /**
     * 处理前缀不符合的请求
     *
     * @param fullHttpRequest
     *
     * @return
     */
    FullHttpResponse buildFailPrefixResponse(FullHttpRequest fullHttpRequest);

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
    FullHttpResponse handle(String namespace, String module, HttpMethod method, HttpHeaders headers, JSONObject param, ChannelHandlerContext ctx, FullHttpRequest msg);

    /**
     * 处理异常
     *
     * @param e
     * @param ctx
     * @param msg
     *
     * @return
     */
    FullHttpResponse handleExceptionResponse(Exception e, ChannelHandlerContext ctx, FullHttpRequest msg);

    /**
     * 构建需要登录的响应
     *
     * @param msg
     *
     * @return
     */
    FullHttpResponse buildNeedLoginResponse(FullHttpRequest msg);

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
    LoginUserDTO checkLogin(String namespace, String module, HttpMethod method, HttpHeaders headers, ChannelHandlerContext ctx, FullHttpRequest msg);

    /**
     * 检查是否在白名单中
     *
     * @param namespace 请求命名空间
     * @param module    请求模块
     * @param method    请求方法
     *
     * @return
     */
    boolean isWhitelistPath(String namespace, String module, HttpMethod method);
}

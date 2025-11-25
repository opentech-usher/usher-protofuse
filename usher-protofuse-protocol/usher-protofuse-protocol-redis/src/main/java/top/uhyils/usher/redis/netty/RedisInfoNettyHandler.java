package top.uhyils.usher.redis.netty;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelInboundHandlerAdapter;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.decode.RedisDecoder;

/**
 * redis协议的处理器
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年03月22日 19时19分
 */
public class RedisInfoNettyHandler extends ChannelInboundHandlerAdapter implements ChannelInboundHandler {


    /**
     * redis协议相关服务处理器
     */
    private final RedisProtofuseHandler redisServiceHandler;

    /**
     * 连接
     */
    private Channel channel;

    public RedisInfoNettyHandler(RedisProtofuseHandler redisServiceHandler) {
        this.redisServiceHandler = redisServiceHandler;
    }


    /**
     * 初始化连接
     */
    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        super.channelActive(ctx);
        this.channel = ctx.channel();
        // 初始化链接切面
        redisServiceHandler.onChannelActive(this.channel);

    }

    /**
     * 接收到信息时调用
     *
     * @param ctx
     * @param msg
     *
     * @throws Exception
     */
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        super.channelRead(ctx, msg);
        // 每次新请求都清理一次
        //        TraceContext.clean();
        /**
         * 因{@link RedisDecoder#decode} 所以这里一定为byte[]
         */
        byte[] redisBytes = (byte[]) msg;
        // redis协议响应切面
        redisServiceHandler.onChannelRead(ctx, redisBytes);

    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        // redis协议异常切面
        redisServiceHandler.onExceptionCaught(ctx, cause);
    }


    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
        super.handlerRemoved(ctx);
        // 链接断开切面
        redisServiceHandler.onHandlerRemoved(ctx);
    }

}

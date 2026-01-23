package top.uhyils.usher.mysql.netty;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelInboundHandlerAdapter;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.decode.MysqlDecoder;

/**
 * mysql协议的处理器
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年03月22日 19时19分
 */
public class MysqlInfoNettyHandler extends ChannelInboundHandlerAdapter implements ChannelInboundHandler {


    /**
     * mysql协议相关服务处理器
     */
    private final MysqlProtofuseHandler mysqlServiceHandler;

    /**
     * 连接
     */
    private Channel mysqlChannel;

    public MysqlInfoNettyHandler(MysqlProtofuseHandler mysqlServiceHandler) {
        this.mysqlServiceHandler = mysqlServiceHandler;
    }


    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
        super.handlerRemoved(ctx);
        // 链接断开切面
        mysqlServiceHandler.onHandlerRemoved(ctx);
    }

    /**
     * 初始化连接
     */
    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        super.channelActive(ctx);
        this.mysqlChannel = ctx.channel();
        // 初始化链接切面
        mysqlServiceHandler.onChannelActive(this.mysqlChannel);

    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        // mysql协议异常切面
        mysqlServiceHandler.onExceptionCaught(ctx, cause);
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
         * 因{@link MysqlDecoder#decode} 所以这里一定为byte[]
         */
        byte[] mysqlBytes = (byte[]) msg;
        // mysql协议响应切面
        mysqlServiceHandler.onChannelRead(ctx, mysqlBytes);

    }


}

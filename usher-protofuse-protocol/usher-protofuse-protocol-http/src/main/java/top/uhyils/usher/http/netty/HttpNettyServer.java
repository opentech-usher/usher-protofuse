package top.uhyils.usher.http.netty;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.http.HttpProtofuseHandler;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年03月22日 09时18分
 */
public class HttpNettyServer extends ChannelInitializer<SocketChannel> {

    private static final Logger LOGGER = LoggerFactory.getLogger(HttpNettyServer.class.getName());


    private final Integer port;

    private final HttpProtofuseHandler httpProtocolHandler;

    public HttpNettyServer(HttpProtofuseHandler httpProtocolHandler, Integer port) {
        this.port = port;
        this.httpProtocolHandler = httpProtocolHandler;
    }


    public void init() throws InterruptedException {
        // 主线程,单线程
        EventLoopGroup bossGroup = new NioEventLoopGroup(1);
        // 工作线程,多线程
        EventLoopGroup workerGroup = new NioEventLoopGroup();

        LOGGER.info("[protofuse] http协议端口开启,端口号:" + port.toString());
        ServerBootstrap b = new ServerBootstrap();
        b.group(bossGroup, workerGroup).channel(NioServerSocketChannel.class).option(ChannelOption.SO_BACKLOG, 1024).childOption(ChannelOption.SO_KEEPALIVE, true).option(ChannelOption.SO_BACKLOG, 1024).childHandler(this);
        ChannelFuture f = b.bind(port).sync();

        f.channel().closeFuture();
    }

    @Override
    protected void initChannel(SocketChannel ch) {
        // 由decoder解析 再交由handler处理
        ch.pipeline().addLast(new HttpServerCodec(), new HttpObjectAggregator(1024 * 1024), new HttpNettyHandler(httpProtocolHandler));
    }

}

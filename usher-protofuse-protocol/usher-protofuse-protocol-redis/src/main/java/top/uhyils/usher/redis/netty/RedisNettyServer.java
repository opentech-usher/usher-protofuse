package top.uhyils.usher.redis.netty;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.decode.RedisDecoder;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年03月22日 09时18分
 */
public class RedisNettyServer extends ChannelInitializer<SocketChannel> {

    private static final Logger LOGGER = LoggerFactory.getLogger(RedisNettyServer.class.getName());

    private final RedisProtofuseHandler redisServiceHandler;

    private final Integer port;

    /**
     * 主线程,单线程
     */
    private EventLoopGroup bossGroup;

    /**
     * 工作线程,多线程
     */
    private EventLoopGroup workerGroup;

    public RedisNettyServer(RedisProtofuseHandler redisServiceHandler, Integer port) {
        this.redisServiceHandler = redisServiceHandler;
        this.port = port;
    }


    public void init() throws InterruptedException {
        bossGroup = new NioEventLoopGroup(1);
        workerGroup = new NioEventLoopGroup();

        LOGGER.info("[protofuse] redis协议端口开启,端口号:" + port.toString());
        ServerBootstrap b = new ServerBootstrap();
        b.group(bossGroup, workerGroup).channel(NioServerSocketChannel.class).option(ChannelOption.SO_KEEPALIVE, true).childOption(ChannelOption.SO_KEEPALIVE, true).option(ChannelOption.SO_BACKLOG, 1024).childHandler(this);
        ChannelFuture f = b.bind(port).sync();

        f.channel().closeFuture();
    }

    @Override
    protected void initChannel(SocketChannel ch) {
        // 由decoder解析 再交由handler处理
        ch.pipeline().addLast(new RedisDecoder(), new RedisInfoNettyHandler(redisServiceHandler));
    }

}

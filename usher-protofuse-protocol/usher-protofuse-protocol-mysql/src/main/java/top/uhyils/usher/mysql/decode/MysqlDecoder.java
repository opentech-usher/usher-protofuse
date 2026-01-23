package top.uhyils.usher.mysql.decode;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.mysql.util.MysqlUtil;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年03月22日 09时20分
 */
public class MysqlDecoder extends ByteToMessageDecoder {

    private static final Logger logger = LoggerFactory.getLogger(MysqlDecoder.class);

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) {
        byte[] packet = MysqlUtil.readPacket(in);
        if (packet == null) {
            return;
        }
        if (logger.isDebugEnabled()) {
            logger.debug("[protofuse] mysql客户端发来请求:\n" + MysqlUtil.dump(packet));

        }
        out.add(packet);
    }
}

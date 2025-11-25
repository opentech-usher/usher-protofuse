package top.uhyils.usher.redis.pojo.response;

import java.util.ArrayList;
import java.util.List;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisHandlerStatusEnum;
import top.uhyils.usher.redis.pojo.entity.RedisTcpLink;
import top.uhyils.usher.redis.util.RedisUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月04日 08时20分
 */
public abstract class AbstractRedisResponse implements RedisResponse {

    @Override
    public List<byte[]> toByte() {
        RedisTcpLink redisTcpLink = RedisContent.REDIS_TCP_INFO.get();
        RedisHandlerStatusEnum status = redisTcpLink.status();
        boolean b = status == RedisHandlerStatusEnum.FIRST_SIGHT || status == RedisHandlerStatusEnum.UNKNOW;

        List<byte[]> bytes = toByteNoMarkIndex();
        List<byte[]> result = new ArrayList<>(bytes.size());
        for (byte[] aByte : bytes) {
            List<byte[]> aByteList = new ArrayList<>();
            byte[] lengthBytes = RedisUtil.toBytes(aByte.length + (b ? 1 : 0));
            aByteList.add(lengthBytes);
            aByteList.add(new byte[3 - lengthBytes.length]);
            long realResponseIndex = redisTcpLink.index() + 1;
            aByteList.add(new byte[]{(byte) realResponseIndex});
            if (b) {
                aByteList.add(new byte[]{getFirstByte()});
            }
            aByteList.add(aByte);
            result.add(RedisUtil.mergeListBytes(aByteList));
            redisTcpLink.addIndex();
        }
        return result;

    }


    /**
     * 返回没有前面长度位或标志位的字节组
     *
     * @return
     */
    protected abstract List<byte[]> toByteNoMarkIndex();
}

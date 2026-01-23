package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月24日 18时50分
 */
public class ArraysRedisResp extends AbstractRedisResp {

    private final List<SimpleRedisResp> values;

    public ArraysRedisResp(List<SimpleRedisResp> values) {
        this.values = values;
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisResp> getSubResp() {
        return values;
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisRespTypeEnum type() {
        return RedisRespTypeEnum.ARRAYS;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return UStream.of(values).map(SimpleRedisResp::value).join(RedisContent.DELIMITER);
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    protected List<byte[]> valueBytes() {
        List<byte[]> result = new ArrayList<>();

        for (SimpleRedisResp value : values) {
            byte[] valueBytes = value.value().getBytes(StandardCharsets.UTF_8);
            result.add(valueBytes);
            result.addAll(super.suffix());
        }
        return result;
    }

    /**
     * 前缀
     *
     * @return
     */
    @Override
    protected List<byte[]> prefix() {
        List<byte[]> result = new ArrayList<>(super.prefix());
        result.add(Integer.toString(values.size()).getBytes(StandardCharsets.UTF_8));
        return result;
    }

    @Override
    protected List<byte[]> suffix() {
        return Collections.emptyList();
    }
}

package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时50分
 */
public class BulkStringsRedisResp extends AbstractRedisResp {

    private final String value;

    public BulkStringsRedisResp(byte[] value) {
        this.value = new String(value);
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisResp> getSubResp() {
        return Collections.emptyList();
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisRespTypeEnum type() {
        return RedisRespTypeEnum.BULK_STRINGS;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return value;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    protected List<byte[]> valueBytes() {
        ArrayList<byte[]> result = new ArrayList<>();
        result.add(value.getBytes(StandardCharsets.UTF_8));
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
        byte[] valueBytes = value.getBytes(StandardCharsets.UTF_8);
        result.add(Integer.toString(valueBytes.length).getBytes(StandardCharsets.UTF_8));
        return result;
    }
}

package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.response.RedisResponse;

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
    public List<SimpleRedisResp> getCommands() {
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
        return value.toString();
    }


    @Override
    public List<RedisResponse> invoke(AttributesRedisResp attributes) {
        return Collections.emptyList();
    }
}

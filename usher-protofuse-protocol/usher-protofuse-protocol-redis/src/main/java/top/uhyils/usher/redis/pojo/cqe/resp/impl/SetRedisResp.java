package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时50分
 */
public class SetRedisResp extends AbstractRedisResp {

    private final List<SimpleRedisResp> values;

    public SetRedisResp(List<SimpleRedisResp> values) {
        this.values = values;
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisResp> getCommands() {
        return values;
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisRespTypeEnum type() {
        return RedisRespTypeEnum.SET;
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

    @Override
    public List<RedisResponse> invoke(AttributesRedisResp attributes) {
        return Collections.emptyList();
    }
}

package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时20分
 */
public class AttributesRedisResp extends AbstractRedisResp {

    private Map<SimpleRedisResp, SimpleRedisResp> kv;

    /**
     * 全命令
     */
    private List<SimpleRedisResp> allCommands;

    public AttributesRedisResp(List<SimpleRedisResp> allCommands) {
        this.allCommands = allCommands;
        this.kv = new HashMap<>(allCommands.size() / 2);
        for (int i = 0; i < allCommands.size(); i += 2) {
            SimpleRedisResp key = allCommands.get(i);
            SimpleRedisResp value = allCommands.get(i + 1);
            kv.put(key, value);
        }
    }

    public AttributesRedisResp() {
        this.allCommands = new ArrayList<>();
        this.kv = new HashMap<>(0);
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisResp> getCommands() {
        return allCommands;
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisRespTypeEnum type() {
        return RedisRespTypeEnum.ATTRIBUTES;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return kv.size() + RedisContent.DELIMITER + UStream.of(allCommands).map(SimpleRedisResp::value).join(RedisContent.DELIMITER);
    }


    @Override
    public List<RedisResponse> invoke(AttributesRedisResp attributes) {
        return Collections.emptyList();
    }
}

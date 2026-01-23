package top.uhyils.usher.redis.pojo.cqe.command.impl;

import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.command.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ArraysRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;

/**
 * 描述: ZREVRANGE命令
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月29日 09时53分
 */
public class ZrevrangeRedisCommand extends AbstractRedisCommand {

    private ArraysRedisResp arrays;


    public ZrevrangeRedisCommand(RedisProtofuseHandler handler, ArraysRedisResp arrays) {
        super(handler);
        this.arrays = arrays;
    }

    public ZrevrangeRedisCommand(RedisProtofuseHandler handler, AttributesRedisResp attributes, ArraysRedisResp arrays) {
        super(handler, attributes);
        this.arrays = arrays;
    }

    /**
     * 获取原始命令(如果有的话)
     *
     * @return
     */
    @Override
    public SimpleRedisResp getResp() {
        return arrays;
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.ZREVRANGE;
    }
}

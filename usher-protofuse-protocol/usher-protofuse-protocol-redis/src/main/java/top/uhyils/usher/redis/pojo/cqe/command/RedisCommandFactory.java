package top.uhyils.usher.redis.pojo.cqe.command;


import java.util.ArrayList;
import java.util.List;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ArraysRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月29日 13时35分
 */
public class RedisCommandFactory {

    /**
     * 创建命令
     *
     * @param attributes       扩展
     * @param simpleRedisResps 多命令
     *
     * @return
     */
    public static List<SimpleRedisCommand> create(RedisProtofuseHandler handler, AttributesRedisResp attributes, List<SimpleRedisResp> simpleRedisResps) {
        List<SimpleRedisCommand> simpleRedisCommands = new ArrayList<>();

        for (SimpleRedisResp simpleRedisResp : simpleRedisResps) {
            if (!(simpleRedisResp instanceof ArraysRedisResp)) {
                String value = simpleRedisResp.getSubResp().get(0).value();
                RedisCommandTypeEnum commandTypeEnum = RedisCommandTypeEnum.findByCode(value);
                if (commandTypeEnum != null) {
                    SimpleRedisCommand command = commandTypeEnum.invoke(handler, attributes, (ArraysRedisResp) simpleRedisResp);
                    simpleRedisCommands.add(command);
                }
            }
        }
        return simpleRedisCommands;
    }

}

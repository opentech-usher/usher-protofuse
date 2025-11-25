package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.util.Collections;
import java.util.List;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.enums.RedisHandlerStatusEnum;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.entity.RedisTcpLink;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils <247452312@qq.com>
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

    @Override
    public List<RedisResponse> invoke(AttributesRedisResp attributes) {
        for (int i = 0; i < values.size(); i++) {
            SimpleRedisResp value = values[i];
            String commandStr = value.value();
            RedisCommandTypeEnum commandTypeEnum = RedisCommandTypeEnum.findByCode(commandStr);
            if (commandTypeEnum == null) {
                throw new ProtofuseException("不支持的命令:{}", commandStr);
            }
            RedisTcpLink redisTcpLink = RedisTcpLink.findByCache();
            RedisHandlerStatusEnum status = redisTcpLink.status();
            if (status == RedisHandlerStatusEnum.FIRST_SIGHT) {
                // 应该登录
                if (commandTypeEnum == RedisCommandTypeEnum.AUTH || attributes) {

                }
            }
            switch (commandTypeEnum) {
                case GET:
                    break;
                case SET:
                    break;
                case DEL:
                    break;
                case EXISTS:
                    break;
                case TYPE:
                    break;
                case KEYS:
                    break;
                case RENAME:
                    break;
                case DBSIZE:
                    break;
                case EXPIRE:
                    break;
                case TTL:
                    break;
                case INCR:
                    break;
                case DECR:
                    break;
                case INCRBY:
                    break;
                case DECRBY:
                    break;
                case APPEND:
                    break;
                case GETRANGE:
                    break;
                case SETRANGE:
                    break;
                case STRLEN:
                    break;
                case HSET:
                    break;
                case HGET:
                    break;
                case HGETALL:
                    break;
                case HKEYS:
                    break;
                case HVALS:
                    break;
                case HDEL:
                    break;
                case HEXISTS:
                    break;
                case HINCRBY:
                    break;
                case LPUSH:
                    break;
                case RPUSH:
                    break;
                case LPOP:
                    break;
                case RPOP:
                    break;
                case LRANGE:
                    break;
                case LLEN:
                    break;
                case LINDEX:
                    break;
                case LTRIM:
                    break;
                case SADD:
                    break;
                case SMEMBERS:
                    break;
                case SREM:
                    break;
                case SISMEMBER:
                    break;
                case SCARD:
                    break;
                case SINTER:
                    break;
                case SUNION:
                    break;
                case SDIFF:
                    break;
                case ZADD:
                    break;
                case ZRANGE:
                    break;
                case ZREVRANGE:
                    break;
                case ZREM:
                    break;
                default:
                    throw new ProtofuseException("不支持的命令:{}", commandStr);
            }


        }
        return Collections.emptyList();
    }

}

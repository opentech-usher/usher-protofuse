package top.uhyils.usher.redis.enums;


import java.util.Objects;
import org.apache.commons.lang3.function.TriFunction;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.pojo.cqe.command.SimpleRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.AppendRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.AuthRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.DbsizeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.DecrRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.DecrbyRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.DelRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ExistsRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ExpireRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.GetRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.GetrangeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HdelRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HexistsRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HgetRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HgetallRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HincrbyRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HkeysRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HsetRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.HvalsRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.IncrRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.IncrbyRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.KeysRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.LindexRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.LlenRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.LpopRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.LpushRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.LrangeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.LtrimRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.RenameRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.RpopRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.RpushRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SaddRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ScardRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SdiffRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SelectRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SetRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SetrangeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SinterRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SismemberRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SmembersRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SremRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.StrlenRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.SunionRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.TtlRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.TypeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ZaddRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ZrangeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ZremRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.impl.ZrevrangeRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ArraysRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月25日 11时10分
 */
public enum RedisCommandTypeEnum {
    /**
     * 名称同意义
     */
    AUTH("AUTH", 1, AuthRedisCommand::new),
    SELECT("SELECT", 1, SelectRedisCommand::new),
    GET("GET", 1, GetRedisCommand::new),
    SET("SET", 2, SetRedisCommand::new),
    DEL("DEL", 1, DelRedisCommand::new),
    EXISTS("EXISTS", 1, ExistsRedisCommand::new),
    TYPE("TYPE", 1, TypeRedisCommand::new),
    KEYS("KEYS", 1, KeysRedisCommand::new),
    RENAME("RENAME", 2, RenameRedisCommand::new),
    DBSIZE("DBSIZE", 0, DbsizeRedisCommand::new),
    EXPIRE("EXPIRE", 2, ExpireRedisCommand::new),
    TTL("TTL", 1, TtlRedisCommand::new),
    INCR("INCR", 1, IncrRedisCommand::new),
    DECR("DECR", 1, DecrRedisCommand::new),
    INCRBY("INCRBY", 2, IncrbyRedisCommand::new),
    DECRBY("DECRBY", 2, DecrbyRedisCommand::new),
    APPEND("APPEND", 2, AppendRedisCommand::new),
    GETRANGE("GETRANGE", 3, GetrangeRedisCommand::new),
    SETRANGE("SETRANGE", 3, SetrangeRedisCommand::new),
    STRLEN("STRLEN", 1, StrlenRedisCommand::new),
    HSET("HSET", 3, HsetRedisCommand::new),
    HGET("HGET", 2, HgetRedisCommand::new),
    HGETALL("HGETALL", 1, HgetallRedisCommand::new),
    HKEYS("HKEYS", 1, HkeysRedisCommand::new),
    HVALS("HVALS", 1, HvalsRedisCommand::new),
    HDEL("HDEL", -1, HdelRedisCommand::new),
    HEXISTS("HEXISTS", 2, HexistsRedisCommand::new),
    HINCRBY("HINCRBY", 3, HincrbyRedisCommand::new),
    LPUSH("LPUSH", 2, LpushRedisCommand::new),
    RPUSH("RPUSH", 2, RpushRedisCommand::new),
    LPOP("LPOP", 1, LpopRedisCommand::new),
    RPOP("RPOP", 1, RpopRedisCommand::new),
    LRANGE("LRANGE", 3, LrangeRedisCommand::new),
    LLEN("LLEN", 1, LlenRedisCommand::new),
    LINDEX("LINDEX", 2, LindexRedisCommand::new),
    LTRIM("LTRIM", 3, LtrimRedisCommand::new),
    SADD("SADD", -1, SaddRedisCommand::new),
    SMEMBERS("SMEMBERS", 1, SmembersRedisCommand::new),
    SREM("SREM", -1, SremRedisCommand::new),
    SISMEMBER("SISMEMBER", 2, SismemberRedisCommand::new),
    SCARD("SCARD", 1, ScardRedisCommand::new),
    SINTER("SINTER", -1, SinterRedisCommand::new),
    SUNION("SUNION", -1, SunionRedisCommand::new),
    SDIFF("SDIFF", -1, SdiffRedisCommand::new),
    ZADD("ZADD", -1, ZaddRedisCommand::new),
    ZRANGE("ZRANGE", -1, ZrangeRedisCommand::new),
    ZREVRANGE("ZREVRANGE", -1, ZrevrangeRedisCommand::new),
    ZREM("ZREM", -1, ZremRedisCommand::new),

    ;

    /**
     * 编码
     */
    private final String code;

    /**
     * 名称
     */
    private final Integer lastLength;

    private final TriFunction<RedisProtofuseHandler, AttributesRedisResp, ArraysRedisResp, SimpleRedisCommand> function;


    RedisCommandTypeEnum(String code, Integer lastLength, TriFunction<RedisProtofuseHandler, AttributesRedisResp, ArraysRedisResp, SimpleRedisCommand> function) {
        this.code = code;
        this.lastLength = lastLength;
        this.function = function;
    }

    /**
     * 根据code获取对应的枚举
     *
     * @param code 编码
     *
     * @return code对应的枚举, 如果没有 返回null
     */
    public static RedisCommandTypeEnum findByCode(String code) {
        for (RedisCommandTypeEnum value : values()) {
            if (Objects.equals(value.code, code)) {
                return value;
            }
        }
        return null;
    }

    /**
     * 是否存在
     *
     * @param code 编码
     *
     * @return 编码对应枚举是否存在
     */
    public static boolean isExist(String code) {
        for (RedisCommandTypeEnum value : values()) {
            if (Objects.equals(value.code, code)) {
                return true;
            }
        }
        return false;
    }

    public SimpleRedisCommand invoke(RedisProtofuseHandler handler, AttributesRedisResp attributes, ArraysRedisResp arraysRedisResp) {
        return function.apply(handler, attributes, arraysRedisResp);
    }

    public String getCode() {
        return code;
    }

    public Integer getLastLength() {
        return lastLength;
    }
}

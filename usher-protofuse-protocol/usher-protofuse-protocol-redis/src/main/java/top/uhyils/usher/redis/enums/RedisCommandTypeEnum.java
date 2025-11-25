package top.uhyils.usher.redis.enums;


import java.util.Objects;

/**
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月25日 11时10分
 */
public enum RedisCommandTypeEnum {
    /**
     * 名称同意义
     */
    AUTH("AUTH", 1),
    SELECT("SELECT", 1),
    GET("GET", 1),
    SET("SET", 2),
    DEL("DEL", 1),
    EXISTS("EXISTS", 1),
    TYPE("TYPE", 1),
    KEYS("KEYS", 1),
    RENAME("RENAME", 2),
    DBSIZE("DBSIZE", 0),
    EXPIRE("EXPIRE", 2),
    TTL("TTL", 1),
    INCR("INCR", 1),
    DECR("DECR", 1),
    INCRBY("INCRBY", 2),
    DECRBY("DECRBY", 2),
    APPEND("APPEND", 2),
    GETRANGE("GETRANGE", 3),
    SETRANGE("SETRANGE", 3),
    STRLEN("STRLEN", 1),
    HSET("HSET", 3),
    HGET("HGET", 2),
    HGETALL("HGETALL", 1),
    HKEYS("HKEYS", 1),
    HVALS("HVALS", 1),
    HDEL("HDEL", -1),
    HEXISTS("HEXISTS", 2),
    HINCRBY("HINCRBY", 3),
    LPUSH("LPUSH", 2),
    RPUSH("RPUSH", 2),
    LPOP("LPOP", 1),
    RPOP("RPOP", 1),
    LRANGE("LRANGE", 3),
    LLEN("LLEN", 1),
    LINDEX("LINDEX", 2),
    LTRIM("LTRIM", 3),
    SADD("SADD", -1),
    SMEMBERS("SMEMBERS", 1),
    SREM("SREM", -1),
    SISMEMBER("SISMEMBER", 2),
    SCARD("SCARD", 1),
    SINTER("SINTER", -1),
    SUNION("SUNION", -1),
    SDIFF("SDIFF", -1),
    ZADD("ZADD", -1),
    ZRANGE("ZRANGE", -1),
    ZREVRANGE("ZREVRANGE", -1),
    ZREM("ZREM", -1),

    ;

    /**
     * 编码
     */
    private final String code;

    /**
     * 名称
     */
    private final Integer lastLength;


    RedisCommandTypeEnum(String code, Integer lastLength) {
        this.code = code;
        this.lastLength = lastLength;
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

    public String getCode() {
        return code;
    }

    public Integer getLastLength() {
        return lastLength;
    }
}

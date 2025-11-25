package top.uhyils.usher.redis.pojo.cqe.command.impl3;


import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年03月24日 12时38分
 */
public abstract class RedisCommand extends AbstractRedisCommand {

    /**
     * 对应的sql语句
     */
    protected String sql;

    protected RedisCommand(byte[] redisBytes) {
        super(redisBytes);
    }

    public String getSql() {
        return sql;
    }

}

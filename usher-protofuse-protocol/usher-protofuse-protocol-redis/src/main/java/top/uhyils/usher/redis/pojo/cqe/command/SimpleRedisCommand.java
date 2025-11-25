package top.uhyils.usher.redis.pojo.cqe.command;


import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;

/**
 * 简单的redis命令
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时13分
 */
public interface SimpleRedisCommand extends Comparable<SimpleRedisCommand> {

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    List<SimpleRedisCommand> getCommands();

    /**
     * 命令类型
     *
     * @return
     */
    RedisCommandTypeEnum type();

    /**
     * 值
     *
     * @return
     */
    String value();
}

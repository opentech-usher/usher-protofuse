package top.uhyils.usher.redis.pojo.cqe.command;


import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;

/**
 * 简单的redis命令
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时13分
 */
public interface SimpleRedisCommand extends Comparable<SimpleRedisCommand> {

    /**
     * 获取原始命令(如果有的话)
     *
     * @return
     */
    SimpleRedisResp getResp();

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

    /**
     * 执行命令
     *
     * @return
     */
    List<SimpleRedisResp> invoke();
}

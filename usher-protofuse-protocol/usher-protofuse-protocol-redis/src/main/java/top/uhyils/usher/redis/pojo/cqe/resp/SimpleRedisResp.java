package top.uhyils.usher.redis.pojo.cqe.resp;


import java.util.List;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;
import top.uhyils.usher.redis.pojo.response.RedisResponse;

/**
 * 简单的redis命令
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时13分
 */
public interface SimpleRedisResp extends Comparable<SimpleRedisResp> {

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    List<SimpleRedisResp> getCommands();

    /**
     * 命令类型
     *
     * @return
     */
    RedisRespTypeEnum type();

    /**
     * 值
     *
     * @return
     */
    String value();

    /**
     * 执行命令
     *
     * @param attributes 属性
     *
     * @return
     */
    List<RedisResponse> invoke(AttributesRedisResp attributes);
}

package top.uhyils.usher.redis.pojo.cqe.resp;


import java.util.List;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;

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
    List<SimpleRedisResp> getSubResp();

    /**
     * 命令类型
     *
     * @return
     */
    RedisRespTypeEnum type();

    /**
     * 纯净值,不包含前缀符号/分隔符等协议内容的值
     *
     * @return
     */
    String value();

    /**
     * 转为字节
     *
     * @return
     */
    byte[] toByte();

}

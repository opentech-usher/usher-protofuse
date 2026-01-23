package top.uhyils.usher.redis.pojo.entity;

import io.netty.channel.ChannelId;
import java.net.InetSocketAddress;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisHandlerStatusEnum;

/**
 * redis此次tcp请求的连接信息
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年03月22日 19时24分
 */
public class RedisTcpLink {

    private ChannelId channelId;


    /**
     * 客户端连接地址
     */
    private InetSocketAddress localAddress;

    /**
     * 创建完成之后默认是初见状态
     */
    private RedisHandlerStatusEnum status = RedisHandlerStatusEnum.UNKNOW;


    public RedisTcpLink(ChannelId channelId, InetSocketAddress inetSocketAddress) {
        this.channelId = channelId;
        this.localAddress = inetSocketAddress;
    }

    /**
     * 快捷创建
     */
    public static RedisTcpLink build(ChannelId channelId, InetSocketAddress inetSocketAddress) {
        RedisTcpLink redisTcpInfo = RedisContent.findRedisTcpInfo(channelId);
        if (redisTcpInfo != null) {
            return redisTcpInfo;
        }
        return new RedisTcpLink(channelId, inetSocketAddress);
    }

    /**
     * 快捷创建
     */
    public static RedisTcpLink findByCache() {
        return RedisContent.REDIS_TCP_INFO.get();
    }


    public InetSocketAddress findLocalAddress() {
        return localAddress;
    }


    /**
     * redis的登录状态往前走一步,未知->初见->登录->结束
     *
     * @return
     */
    public RedisHandlerStatusEnum getAndIncrementStatus() {
        RedisHandlerStatusEnum status = status();
        switch (status) {
            case UNKNOW:
                setStatus(RedisHandlerStatusEnum.FIRST_SIGHT);
                break;
            case FIRST_SIGHT:
                setStatus(RedisHandlerStatusEnum.PASSED);
                break;
            case OVER:
            case PASSED:
            default:
                break;
        }
        return status;
    }

    public RedisHandlerStatusEnum status() {
        return status;
    }

    public void setStatus(RedisHandlerStatusEnum status) {
        this.status = status;
    }


    /**
     * 将自己加入本地缓存
     */
    public void addToLocalCache() {
        RedisContent.REDIS_TCP_INFO.set(this);
        // 缓存TCP信息到系统
        RedisContent.putRedisTcpInfo(channelId);
    }

}

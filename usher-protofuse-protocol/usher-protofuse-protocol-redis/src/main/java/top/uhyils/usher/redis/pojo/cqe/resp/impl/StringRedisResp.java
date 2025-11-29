package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时18分
 */
public class StringRedisResp extends AbstractRedisResp {

    /**
     * 字符串
     */
    private final String str;

    public StringRedisResp(byte[] str) {
        this(new String(str));
    }

    public StringRedisResp(String str) {
        this.str = str;
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisResp> getSubResp() {
        return Collections.emptyList();
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisRespTypeEnum type() {
        return RedisRespTypeEnum.STRING;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return str;
    }


    /**
     * 值
     *
     * @return
     */
    @Override
    protected List<byte[]> valueBytes() {
        ArrayList<byte[]> bytes = new ArrayList<>();
        bytes.add(value().getBytes(StandardCharsets.UTF_8));
        return bytes;
    }

}

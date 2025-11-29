package top.uhyils.usher.redis.pojo.cqe.resp.impl;


import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.AbstractRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.util.Asserts;
import top.uhyils.usher.util.StringUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时50分
 */
public class BigNumberRedisResp extends AbstractRedisResp {

    private final String value;

    public BigNumberRedisResp(byte[] value) {
        String valueStr = new String(value);
        Asserts.assertTrue(StringUtil.isDigit(valueStr), "数字中不能存在其他字符:{}", valueStr);
        this.value = valueStr;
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
        return RedisRespTypeEnum.BIG_NUMBER;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return value;
    }


    /**
     * 值
     *
     * @return
     */
    @Override
    protected List<byte[]> valueBytes() {
        ArrayList<byte[]> bytes = new ArrayList<>();
        bytes.add(value.getBytes(StandardCharsets.UTF_8));
        return bytes;
    }
}

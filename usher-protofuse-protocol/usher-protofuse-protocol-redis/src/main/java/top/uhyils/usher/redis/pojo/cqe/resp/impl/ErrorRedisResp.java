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
public class ErrorRedisResp extends AbstractRedisResp {

    /**
     * 错误类型字符串
     */
    public static final String ERROR_TYPE = "ERR";

    /**
     * 错误类型
     */
    private final String errorTypeStr;

    /**
     * 错误信息字符串
     */
    private final String str;

    public ErrorRedisResp(byte[] value) {

        String s = new String(value);
        int firstSpace = s.indexOf(" ");
        this.errorTypeStr = s.substring(0, firstSpace);
        this.str = s.substring(firstSpace + 1);
    }

    public ErrorRedisResp(String errorTypeStr, String str) {
        this.errorTypeStr = errorTypeStr;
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
        return RedisRespTypeEnum.ERROR;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return errorTypeStr + " " + str;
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

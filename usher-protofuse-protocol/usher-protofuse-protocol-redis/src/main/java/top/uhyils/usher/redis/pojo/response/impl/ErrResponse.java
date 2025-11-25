package top.uhyils.usher.redis.pojo.response.impl;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import top.uhyils.usher.redis.pojo.response.AbstractRedisResponse;
import top.uhyils.usher.redis.util.RedisUtil;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 20时39分
 */
public class ErrResponse extends AbstractRedisResponse {

    /**
     * redis错误返回代码
     */
    private RedisErrCodeEnum errCode;

    /**
     * redis服务器状态
     */
    private RedisServerStatusEnum status;

    /**
     * 服务器消息
     */
    private String msg;

    private ErrResponse(RedisErrCodeEnum errCode, RedisServerStatusEnum status, String msg) {
        super();
        this.errCode = errCode;
        this.status = status;
        this.msg = msg;
    }


    private ErrResponse(RedisErrCodeEnum errCode, RedisServerStatusEnum status) {
        super();
        this.errCode = errCode;
        this.status = status;
        this.msg = errCode.getMsg();
    }

    public static ErrResponse build(RedisErrCodeEnum errCode, RedisServerStatusEnum status, String msg) {
        return new ErrResponse(errCode, status, msg);
    }

    public static ErrResponse build(String msg) {
        return new ErrResponse(RedisErrCodeEnum.EE_STAT, RedisServerStatusEnum.SERVER_STATUS_NO_BACKSLASH_ESCAPES, msg);
    }

    @Override
    public byte getFirstByte() {
        return (byte) 0xFF;
    }

    @Override
    public String toResponseStr() {
        return "服务器报错:" + msg;
    }

    @Override
    public List<byte[]> toByteNoMarkIndex() {
        List<byte[]> listResult = new ArrayList<>();
        // header 恒为 FF
        listResult.add(new byte[]{(byte) 0xff});
        // 错误编号
        byte[] e = errCode.getByteCode();
        listResult.add(e);
        // 服务器状态标志,恒为 '#'
        listResult.add(new byte[]{'#'});
        // 服务器状态
        byte[] e1 = "HY000".getBytes(StandardCharsets.UTF_8);
        ;
        listResult.add(e1);
        // 添加服务器消息 EOF类型的字符串
        byte[] bytes1 = msg.getBytes(StandardCharsets.UTF_8);
        listResult.add(bytes1);

        return Arrays.asList(RedisUtil.mergeListBytes(listResult));
    }


    public RedisErrCodeEnum getErrCode() {
        return errCode;
    }

    public RedisServerStatusEnum getStatus() {
        return status;
    }

    public String getMsg() {
        return msg;
    }

}

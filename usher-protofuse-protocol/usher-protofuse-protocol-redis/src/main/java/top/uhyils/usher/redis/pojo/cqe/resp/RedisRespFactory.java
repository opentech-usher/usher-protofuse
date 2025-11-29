package top.uhyils.usher.redis.pojo.cqe.resp;


import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ErrorRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.StringRedisResp;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月29日 10时04分
 */
public class RedisRespFactory {


    public static SimpleRedisResp createErrorResponse(String errorMsg) {
        return new ErrorRedisResp(ErrorRedisResp.ERROR_TYPE, errorMsg);

    }

    public static SimpleRedisResp createOkResponse() {
        return new StringRedisResp(RedisContent.SUCESS_RESPONSE);
    }
}

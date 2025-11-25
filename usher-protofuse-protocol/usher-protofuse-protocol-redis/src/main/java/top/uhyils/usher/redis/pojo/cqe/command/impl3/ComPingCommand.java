package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.pojo.response.impl.OkResponse;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComPingCommand extends AbstractRedisCommand {

    public ComPingCommand(byte[] redisBytes) {
        super(redisBytes);
    }

    @Override
    public List<RedisResponse> invoke() {
        return Collections
            .singletonList(new OkResponse(SqlTypeEnum.NULL));
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_PING;
    }

    @Override
    protected void load() {
        // ping内容. 无需返回值
    }
}

package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.response.RedisResponse;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComProcessInfoCommand extends AbstractRedisCommand {

    public ComProcessInfoCommand(byte[] redisBytes) {
        super(redisBytes);
    }

    @Override
    public List<RedisResponse> invoke() {
        // todo 获取线程信息
        return null;
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_PROCESS_INFO;
    }

    @Override
    protected void load() {

    }
}

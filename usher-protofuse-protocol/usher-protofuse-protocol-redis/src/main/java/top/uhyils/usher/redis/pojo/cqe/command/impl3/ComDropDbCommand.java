package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.pojo.response.impl.ErrResponse;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComDropDbCommand extends AbstractRedisCommand {

    public ComDropDbCommand(byte[] redisBytes) {
        super(redisBytes);
    }

    @Override
    public List<RedisResponse> invoke() {
        return Collections.singletonList(ErrResponse.build("请去对接平台配置页面删除表"));
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_DROP_DB;
    }

    @Override
    protected void load() {

    }
}

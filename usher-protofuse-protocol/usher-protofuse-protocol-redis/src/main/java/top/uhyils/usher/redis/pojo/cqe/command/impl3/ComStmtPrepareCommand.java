package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.pojo.response.impl.OkResponse;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComStmtPrepareCommand extends AbstractRedisCommand {


    /**
     * 临时预处理缓存id
     */
    private long prepareId;

    public ComStmtPrepareCommand(byte[] redisBytes) {
        super(redisBytes);
    }

    @Override
    public List<RedisResponse> invoke() {
        return Collections.singletonList(new OkResponse(SqlTypeEnum.QUERY, 0L, prepareId, RedisServerStatusEnum.SERVER_STATUS_IN_TRANS, RedisContent.REDIS_TCP_INFO.get().warnCount(), "" + prepareId));
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_STMT_PREPARE;
    }

    @Override
    protected void load() {
        Proto proto = new Proto(redisBytes, 1);
        String sql = proto.get_lenenc_str();
        this.prepareId = RedisContent.REDIS_TCP_INFO.get().addPrepareSql(new PrepareInfo(sql));
    }

}

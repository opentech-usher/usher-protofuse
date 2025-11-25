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
public class ComFieldListCommand extends AbstractRedisCommand {

    private String tableName;

    private List<String> fieldList;

    public ComFieldListCommand(byte[] redisBytes) {
        super(redisBytes);
    }

    @Override
    public List<RedisResponse> invoke() {
        /*1.根据tableName去数据库获取*/
        return null;
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_FIELD_LIST;
    }

    @Override
    protected void load() {
        //        Proto proto = new Proto(findredisBytes(), 1);
        //        this.tableName = proto.get_null_str();
        //        String lenencStr = proto.get_lenenc_str();
        // todo 测试传过来的是什么

    }
}

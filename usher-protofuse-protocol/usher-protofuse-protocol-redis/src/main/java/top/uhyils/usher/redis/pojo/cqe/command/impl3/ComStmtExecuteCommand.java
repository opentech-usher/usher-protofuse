package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.ArrayList;
import java.util.List;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.util.RedisUtil;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComStmtExecuteCommand extends RedisCommand {


    private final RedisProtofuseHandler serviceHandler;

    /**
     * 预处理语句
     */
    private PrepareInfo prepareSql;

    /**
     * 处理完成的完整sql
     */
    private String sql;

    /**
     * 预处理语句占位符index
     */
    private List<Integer> placeholderIndexs;

    /**
     * 预处理语句标志位
     */
    private PrepareMarkEnum parse;

    public ComStmtExecuteCommand(byte[] redisBytes, RedisProtofuseHandler serviceHandler) {
        super(redisBytes);
        this.serviceHandler = serviceHandler;
    }

    @Override
    public List<RedisResponse> invoke() throws Exception {
        ComQueryCommand comQueryRequest = new ComQueryCommand(redisBytes, sql, serviceHandler);
        return comQueryRequest.invoke();
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_STMT_EXECUTE;
    }

    @Override
    protected void load() {
        Proto proto = new Proto(redisBytes, 1);
        long prepareId = proto.getFixedInt(4);
        // 预处理语句
        this.prepareSql = RedisContent.REDIS_TCP_INFO.get().findPrepareSql(prepareId);
        long fixedInt = proto.getFixedInt(1);
        byte[] bytes = RedisUtil.toBytes(fixedInt);
        // 预处理语句标志位
        this.parse = PrepareMarkEnum.parse(bytes[0]);
        proto.get_filler(4);
        Integer count = prepareSql.getCount();
        if (count != 0) {
            // null占位符
            int nullBit = (count + 7) / 8;
            proto.get_filler(nullBit);
            // 参数分割标志
            proto.get_filler(1);
            List<PrepareParamInfo> params = new ArrayList<>(count);
            for (int i = 0; i < count; i++) {
                long paramType = proto.getFixedInt(2);
                FieldTypeToByteEnum parse = FieldTypeToByteEnum.parse((byte) paramType);
                Object paramValue = parse.invokeProto(proto);
                PrepareParamInfo prepareParamInfo = new PrepareParamInfo(parse, paramValue);
                params.add(prepareParamInfo);
            }
            this.sql = prepareSql.replacePrepareSql(params);
        }
    }
}

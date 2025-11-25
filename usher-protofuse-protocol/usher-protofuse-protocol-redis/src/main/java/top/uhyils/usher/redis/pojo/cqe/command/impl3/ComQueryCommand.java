package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.plan.pojo.SqlComment;
import top.uhyils.usher.plan.util.SqlStringUtil;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.pojo.response.impl.ErrResponse;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComQueryCommand extends RedisCommand {

    private static final Logger logger = LoggerFactory.getLogger(ComQueryCommand.class);


    private final RedisProtofuseHandler redisServiceHandler;

    private String completeSql;

    public ComQueryCommand(byte[] redisBytes, String sql, RedisProtofuseHandler redisServiceHandler) {
        this(redisBytes, redisServiceHandler);
        this.completeSql = sql;
    }

    public ComQueryCommand(byte[] redisBytes, RedisProtofuseHandler redisServiceHandler) {
        super(redisBytes);
        this.redisServiceHandler = redisServiceHandler;
    }

    @Override
    public List<RedisResponse> invoke() throws RuntimeException {
        if (StringUtil.isEmpty(completeSql)) {
            return Collections.singletonList(ErrResponse.build("sql语句不能为空"));
        }

        SqlComment comment = SqlStringUtil.extractHeaderComment(sql);
        Long trace = comment != null ? comment.getTrace() : null;
        List<Integer> rpcIds = comment != null ? comment.getRpcIds() : null;

        if (redisServiceHandler.showSqlLog()) {
            logger.info("[protofuse] redis协议sql执行了:{}", completeSql);
        }

        String[] split = completeSql.split(";");
        split = redisServiceHandler.beforeSqlInvoke(split);
        List<RedisResponse> result = new ArrayList<>();
        for (String sql : split) {
            List<RedisResponse> execute = redisServiceHandler.execute(sql, trace, rpcIds);
            result.addAll(execute);
            redisServiceHandler.afterSqlInvoke(sql, execute);
        }
        redisServiceHandler.afterAllSqlInvoke(split, result);
        if (redisServiceHandler.showResponseLog()) {
            logger.info("[protofuse] redis协议sql回应:{}", result.stream().map(RedisResponse::toResponseStr).collect(Collectors.joining()));
        }
        return result;
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_QUERY;
    }

    @Override
    protected void load() {
        Proto proto = new Proto(redisBytes, 5);
        this.completeSql = proto.get_null_str();
    }

}

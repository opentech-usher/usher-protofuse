package top.uhyils.usher.redis.pojo.cqe.command.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.plan.pojo.SqlComment;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.RedisKeyInfo;
import top.uhyils.usher.redis.pojo.cqe.command.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.resp.RedisRespFactory;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ArraysRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;
import top.uhyils.usher.redis.util.RedisToSqlUtil;
import top.uhyils.usher.ustream.UStream;
import top.uhyils.usher.util.Asserts;
import top.uhyils.usher.util.LogUtil;

/**
 * 描述: APPEND命令
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月29日 09时53分
 */
public class AppendRedisCommand extends AbstractRedisCommand {

    private ArraysRedisResp arrays;


    public AppendRedisCommand(RedisProtofuseHandler handler, ArraysRedisResp arrays) {
        super(handler);
        this.arrays = arrays;
    }

    public AppendRedisCommand(RedisProtofuseHandler handler, AttributesRedisResp attributes, ArraysRedisResp arrays) {
        super(handler, attributes);
        this.arrays = arrays;
    }

    /**
     * 获取原始命令(如果有的话)
     *
     * @return
     */
    @Override
    public SimpleRedisResp getResp() {
        return arrays;
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.APPEND;
    }

    /**
     * 执行Redis命令转换为SQL并处理的主逻辑。
     * <p>
     * 该方法会从命令列表中提取参数，将Redis格式的命令转换为SQL语句，
     * 并通过handler执行SQL，最终返回执行结果。
     *
     * @return 执行结果列表，包含多个响应对象
     */
    @Override
    public List<SimpleRedisResp> invoke() {
        // 获取所有命令
        List<SimpleRedisResp> commands = arrays.getSubResp();
        // 提取命令中的字符串值
        List<String> arrayList = UStream.of(commands).map(SimpleRedisResp::value).toList();
        // 校验参数个数是否正确（应为3个）
        Asserts.assertTrue(arrayList.size() == 3, "参数数量错误:{}", value());
        String key = arrayList.get(1);
        String value = arrayList.get(2);

        // 解析key信息用于构建SQL
        RedisKeyInfo redisKeyInfo = new RedisKeyInfo(key);
        // 将Redis命令转换为完整的SQL语句
        String completeSql = RedisToSqlUtil.redisToAppendSql(redisKeyInfo, value.split(":"));

        // 检查生成的SQL是否为空
        if (StringUtil.isEmpty(completeSql)) {
            return Collections.singletonList(RedisRespFactory.createErrorResponse("redis解析sql不能为空"));
        }

        // 如果启用了SQL日志，则打印SQL执行信息
        if (handler.showSqlLog()) {
            LogUtil.info("[protofuse] redis协议sql执行了:{}", completeSql);
        }

        Optional<SqlComment> comment = traceInfo();
        Long trace = comment.map(SqlComment::getTrace).orElse(null);
        List<Integer> rpcIds = comment.map(SqlComment::getRpcIds).orElse(null);

        List<SimpleRedisResp> result = executeSql(completeSql, trace, rpcIds);

        // 如果启用了响应日志，则打印响应结果
        if (handler.showResponseLog()) {
            LogUtil.info("[protofuse] redis协议回应:{}", result.stream().map(SimpleRedisResp::value).collect(Collectors.joining()));
        }

        return result;
    }


}

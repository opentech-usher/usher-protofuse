package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.entity.RedisTcpLink;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.pojo.response.impl.ResultSetResponse;


/**
 * 获取服务器某个信息的请求
 *
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComStatisticsCommand extends AbstractRedisCommand {

    /**
     * 静态信息表
     */
    private static final String STATIC_TABLE_NAME = "static_info";

    /**
     * 根节点数据库名称
     */
    private final String root;

    public ComStatisticsCommand(byte[] redisBytes) {
        super(redisBytes);
        root = System.getProperty("redis.db-name", "root");
    }

    @Override
    public List<RedisResponse> invoke() {
        List<FieldInfo> fields = new ArrayList<>();
        RedisTcpLink redisTcpLink = RedisContent.REDIS_TCP_INFO.get();
        fields.add(new FieldInfo(root, STATIC_TABLE_NAME, STATIC_TABLE_NAME, "运行时间", "time", 3, (int) redisTcpLink.index(), FieldTypeEnum.FIELD_TYPE_LONG, FieldMarkEnum.TIMESTAMP_FLAG
            .getCode(), (byte) 3));

        fields
            .add(new FieldInfo(root, STATIC_TABLE_NAME, STATIC_TABLE_NAME, "每秒执行次数", "executions_per_second", 3, (int) redisTcpLink.index(), FieldTypeEnum.FIELD_TYPE_LONG, FieldMarkEnum.ZEROFILL_FLAG
                .getCode(), (byte) 3));

        List<JSONObject> jsonArrayObj = new ArrayList<>(1);
        JSONObject jsonResult = new JSONObject(2);
        jsonResult.put("time", 0L);
        jsonResult.put("executions_per_second", 0L);
        jsonArrayObj.add(jsonResult);
        return Collections.singletonList(new ResultSetResponse(fields, jsonArrayObj, RedisServerStatusEnum.SERVER_STATUS_IN_TRANS, redisTcpLink.warnCount()));
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_STATISTICS;
    }

    @Override
    protected void load() {
    }
}

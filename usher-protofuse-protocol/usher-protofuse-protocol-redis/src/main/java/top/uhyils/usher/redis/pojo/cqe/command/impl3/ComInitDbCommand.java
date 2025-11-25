package top.uhyils.usher.redis.pojo.cqe.command.impl3;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.response.RedisResponse;
import top.uhyils.usher.redis.pojo.response.impl.ErrResponse;
import top.uhyils.usher.redis.pojo.response.impl.OkResponse;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComInitDbCommand extends AbstractRedisCommand {

    /**
     * 使用
     */
    private static final String SQL_START = "USE ";

    private final RedisProtofuseHandler redisSdkService;

    private String sql;

    public ComInitDbCommand(byte[] redisBytes, RedisProtofuseHandler handler) {
        super(redisBytes);
        this.redisSdkService = handler;
    }

    @Override
    public List<RedisResponse> invoke() {
        ProtofuseSession protofuseSession = ProtofuseContent.getCallerInfo();

        // 数据库名称和标准名称一致
        if (RedisContent.SYS_DATABASE.contains(sql)) {
            protofuseSession.setNamespace(sql);
            return Collections.singletonList(new OkResponse(SqlTypeEnum.USE));
        }
        // 获取这个人有权限的数据库列表
        List<NamespaceInfo> namespaceInfos = redisSdkService.getAllNamespaceInfo();
        Optional<NamespaceInfo> first = namespaceInfos.stream().filter(t -> StringUtil.equalsIgnoreCase(t.getSchemaName(), sql)).findFirst();
        if (first.isPresent()) {
            NamespaceInfo namespaceInfo = first.get();
            protofuseSession.setNamespace(namespaceInfo.getSchemaName());
            return Collections.singletonList(new OkResponse(SqlTypeEnum.USE));
        }
        // 不一致就报错
        return Collections.singletonList(ErrResponse.build("没有发现数据库: " + sql));
    }

    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.COM_INIT_DB;
    }

    @Override
    protected void load() {
        Proto proto = new Proto(redisBytes, 4);
        this.sql = proto.get_lenenc_str().trim().toUpperCase(Locale.ROOT);

    }

}

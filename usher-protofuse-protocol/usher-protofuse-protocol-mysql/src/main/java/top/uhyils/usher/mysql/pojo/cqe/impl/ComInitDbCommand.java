package top.uhyils.usher.mysql.pojo.cqe.impl;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.content.MysqlContent;
import top.uhyils.usher.mysql.enums.MysqlCommandTypeEnum;
import top.uhyils.usher.mysql.enums.SqlTypeEnum;
import top.uhyils.usher.mysql.pojo.cqe.AbstractMysqlCommand;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ErrResponse;
import top.uhyils.usher.mysql.pojo.response.impl.OkResponse;
import top.uhyils.usher.mysql.util.MysqlProto;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComInitDbCommand extends AbstractMysqlCommand {

    /**
     * 使用
     */
    private static final String SQL_START = "USE ";

    private final MysqlProtofuseHandler mysqlSdkService;

    private String sql;

    public ComInitDbCommand(byte[] mysqlBytes, MysqlProtofuseHandler handler) {
        super(mysqlBytes);
        this.mysqlSdkService = handler;
    }

    @Override
    public List<MysqlResponse> invoke() {
        ProtofuseSession protofuseSession = ProtofuseContent.getCallerInfo();

        // 数据库名称和标准名称一致
        if (MysqlContent.SYS_DATABASE.contains(sql)) {
            protofuseSession.setNamespace(sql);
            return Collections.singletonList(new OkResponse(SqlTypeEnum.USE));
        }
        // 获取这个人有权限的数据库列表
        List<NamespaceInfo> namespaceInfos = mysqlSdkService.getAllNamespaceInfo();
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
    public MysqlCommandTypeEnum type() {
        return MysqlCommandTypeEnum.COM_INIT_DB;
    }

    @Override
    protected void load() {
        MysqlProto mysqlProto = new MysqlProto(mysqlBytes, 4);
        this.sql = mysqlProto.get_lenenc_str().trim().toUpperCase(Locale.ROOT);

    }

}

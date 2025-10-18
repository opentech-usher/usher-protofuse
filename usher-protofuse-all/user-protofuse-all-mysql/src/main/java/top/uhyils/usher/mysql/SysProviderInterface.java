package top.uhyils.usher.mysql;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.node.pojo.NodeTableInfo;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.enums.SysTableEnum;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.pojo.sys.SysTable;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年09月01日 11时02分
 */
public class SysProviderInterface implements CallNode {


    /**
     * 请求信息
     */
    private final SqlInvokeCommand mysqlInvokeCommand;

    /**
     * 节点处理
     */
    private final PlanHandler handler;

    public SysProviderInterface(SqlInvokeCommand mysqlInvokeCommand, PlanHandler handler) {
        this.mysqlInvokeCommand = mysqlInvokeCommand;
        this.handler = handler;
    }


    @Override
    public Pair<List<FieldInfo>, List<Map<String, Object>>> call(Map<String, String> header, JSONObject params) {
        if (!(StringUtil.isNotEmpty(mysqlInvokeCommand.getDatabase()) && StringUtil.isNotEmpty(mysqlInvokeCommand.getTable()))) {
            throw new RuntimeException("数据库不存在或表不存在");
        }
        SysTableEnum parse = SysTableEnum.parse(mysqlInvokeCommand.getDatabase(), mysqlInvokeCommand.getTable());
        SysTable sysTable = parse.getSysTable(handler, params);
        NodeInvokeResult result = sysTable.getResult(mysqlInvokeCommand.getAlias());
        return new Pair<>(result.getFieldInfos(), result.getResult());
    }

    @Override
    public DatabaseInfo changeToDatabaseInfo() {
        return null;
    }

    @Override
    public NodeTableInfo changeToTableInfo() {
        return null;
    }
}

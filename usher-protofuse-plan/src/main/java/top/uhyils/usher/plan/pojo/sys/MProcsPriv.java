package top.uhyils.usher.plan.pojo.sys;

import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月21日 09时16分
 */
public class MProcsPriv extends AbstractSysModule {


    public MProcsPriv(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Host", "Host", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Db", "Db", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "User", "User", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Routine_name", "Routine_name", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Routine_type", "Routine_type", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Grantor", "Grantor", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Proc_priv", "Proc_priv", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("mysql", "procs_priv", "procs_priv", "Timestamp", "Timestamp", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));

        List<JSONObject> result = new ArrayList<>();
        return NodeInvokeResult.build(fieldInfos, result, null);
    }
}

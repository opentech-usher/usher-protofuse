package top.uhyils.usher.plan.pojo.sys;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年01月21日 09时16分
 */
public class ITriggers extends AbstractSysModule {


    public ITriggers(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "TRIGGER_CATALOG", "TRIGGER_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "TRIGGER_SCHEMA", "TRIGGER_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "TRIGGER_NAME", "TRIGGER_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "EVENT_MANIPULATION", "EVENT_MANIPULATION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "EVENT_OBJECT_CATALOG", "EVENT_OBJECT_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "EVENT_OBJECT_SCHEMA", "EVENT_OBJECT_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "EVENT_OBJECT_TABLE", "EVENT_OBJECT_TABLE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_ORDER", "ACTION_ORDER", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_CONDITION", "ACTION_CONDITION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_STATEMENT", "ACTION_STATEMENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_ORIENTATION", "ACTION_ORIENTATION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_TIMING", "ACTION_TIMING", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_REFERENCE_OLD_TABLE", "ACTION_REFERENCE_OLD_TABLE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_REFERENCE_NEW_TABLE", "ACTION_REFERENCE_NEW_TABLE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_REFERENCE_OLD_ROW", "ACTION_REFERENCE_OLD_ROW", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "ACTION_REFERENCE_NEW_ROW", "ACTION_REFERENCE_NEW_ROW", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "CREATED", "CREATED", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "SQL_MODE", "SQL_MODE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "DEFINER", "DEFINER", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "CHARACTER_SET_CLIENT", "CHARACTER_SET_CLIENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "COLLATION_CONNECTION", "COLLATION_CONNECTION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "triggers", "triggers", "DATABASE_COLLATION", "DATABASE_COLLATION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        return NodeInvokeResult.build(fieldInfos, new ArrayList<>(), null);
    }
}

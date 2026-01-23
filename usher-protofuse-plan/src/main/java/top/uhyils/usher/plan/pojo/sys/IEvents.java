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
public class IEvents extends AbstractSysModule {


    public IEvents(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_CATALOG", "EVENT_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_SCHEMA", "EVENT_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_NAME", "EVENT_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "DEFINER", "DEFINER", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "TIME_ZONE", "TIME_ZONE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_BODY", "EVENT_BODY", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_DEFINITION", "EVENT_DEFINITION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_TYPE", "EVENT_TYPE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EXECUTE_AT", "EXECUTE_AT", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "INTERVAL_VALUE", "INTERVAL_VALUE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "INTERVAL_FIELD", "INTERVAL_FIELD", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "SQL_MODE", "SQL_MODE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "STARTS", "STARTS", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "ENDS", "ENDS", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "STATUS", "STATUS", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "ON_COMPLETION", "ON_COMPLETION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "CREATED", "CREATED", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "LAST_ALTERED", "LAST_ALTERED", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "LAST_EXECUTED", "LAST_EXECUTED", 0, 1, FieldTypeEnum.FIELD_TYPE_DATETIME, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "EVENT_COMMENT", "EVENT_COMMENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "ORIGINATOR", "ORIGINATOR", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "CHARACTER_SET_CLIENT", "CHARACTER_SET_CLIENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "COLLATION_CONNECTION", "COLLATION_CONNECTION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "events", "events", "DATABASE_COLLATION", "DATABASE_COLLATION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));

        return NodeInvokeResult.build(fieldInfos, new ArrayList<>(), null);
    }
}

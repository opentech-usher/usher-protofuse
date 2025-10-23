package top.uhyils.usher.plan.pojo.sys;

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
public class IKeyColumnUsage extends AbstractSysModule {


    public IKeyColumnUsage(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "CONSTRAINT_CATALOG", "CONSTRAINT_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "CONSTRAINT_SCHEMA", "CONSTRAINT_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "CONSTRAINT_NAME", "CONSTRAINT_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "TABLE_CATALOG", "TABLE_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "TABLE_SCHEMA", "TABLE_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "TABLE_NAME", "TABLE_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "COLUMN_NAME", "COLUMN_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "ORDINAL_POSITION", "ORDINAL_POSITION", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "POSITION_IN_UNIQUE_CONSTRAINT", "POSITION_IN_UNIQUE_CONSTRAINT", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "REFERENCED_TABLE_SCHEMA", "REFERENCED_TABLE_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "REFERENCED_TABLE_NAME", "REFERENCED_TABLE_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "key_column_usage", "key_column_usage", "REFERENCED_COLUMN_NAME", "REFERENCED_COLUMN_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));

        return NodeInvokeResult.build(fieldInfos, new ArrayList<>(), null);
    }
}

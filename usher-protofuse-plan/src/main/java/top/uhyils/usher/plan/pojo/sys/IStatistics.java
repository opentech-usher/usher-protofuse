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
public class IStatistics extends AbstractSysModule {


    public IStatistics(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();

        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "TABLE_CATALOG", "TABLE_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "TABLE_SCHEMA", "TABLE_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "TABLE_NAME", "TABLE_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "NON_UNIQUE", "NON_UNIQUE", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "INDEX_SCHEMA", "INDEX_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "INDEX_NAME", "INDEX_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "SEQ_IN_INDEX", "SEQ_IN_INDEX", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "COLUMN_NAME", "COLUMN_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "COLLATION", "COLLATION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "CARDINALITY", "CARDINALITY", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "SUB_PART", "SUB_PART", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "PACKED", "PACKED", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "NULLABLE", "NULLABLE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "INDEX_TYPE", "INDEX_TYPE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "COMMENT", "COMMENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "statistics", "statistics", "INDEX_COMMENT", "INDEX_COMMENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));

        return NodeInvokeResult.build(fieldInfos, new ArrayList<>(), null);
    }
}

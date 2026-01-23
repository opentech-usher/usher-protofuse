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
public class IPartitions extends AbstractSysModule {


    public IPartitions(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "TABLE_CATALOG", "TABLE_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "TABLE_SCHEMA", "TABLE_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "TABLE_NAME", "TABLE_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "PARTITION_NAME", "PARTITION_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "SUBPARTITION_NAME", "SUBPARTITION_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "PARTITION_ORDINAL_POSITION", "PARTITION_ORDINAL_POSITION", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "SUBPARTITION_ORDINAL_POSITION", "SUBPARTITION_ORDINAL_POSITION", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "PARTITION_METHOD", "PARTITION_METHOD", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "SUBPARTITION_METHOD", "SUBPARTITION_METHOD", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "PARTITION_EXPRESSION", "PARTITION_EXPRESSION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "SUBPARTITION_EXPRESSION", "SUBPARTITION_EXPRESSION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "PARTITION_DESCRIPTION", "PARTITION_DESCRIPTION", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "TABLE_ROWS", "TABLE_ROWS", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "AVG_ROW_LENGTH", "AVG_ROW_LENGTH", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "DATA_LENGTH", "DATA_LENGTH", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "MAX_DATA_LENGTH", "MAX_DATA_LENGTH", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "INDEX_LENGTH", "INDEX_LENGTH", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "DATA_FREE", "DATA_FREE", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "CREATE_TIME", "CREATE_TIME", 0, 1, FieldTypeEnum.FIELD_TYPE_TIMESTAMP, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "UPDATE_TIME", "UPDATE_TIME", 0, 1, FieldTypeEnum.FIELD_TYPE_TIMESTAMP, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "CHECK_TIME", "CHECK_TIME", 0, 1, FieldTypeEnum.FIELD_TYPE_TIMESTAMP, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "CHECKSUM", "CHECKSUM", 0, 1, FieldTypeEnum.FIELD_TYPE_LONG, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "PARTITION_COMMENT", "PARTITION_COMMENT", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "NODEGROUP", "NODEGROUP", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "partitions", "partitions", "TABLESPACE_NAME", "TABLESPACE_NAME", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));

        return NodeInvokeResult.build(fieldInfos, new ArrayList<>(), null);
    }
}

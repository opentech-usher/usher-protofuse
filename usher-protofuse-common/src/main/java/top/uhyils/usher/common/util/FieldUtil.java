package top.uhyils.usher.common.util;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.FieldInfo;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年01月10日 10时05分
 */
public class FieldUtil {

    public static List<FieldInfo> makeFieldInfo(String dbName, String tableName, String tableRealName, int startIndex, List<JSONObject> values) {
        if (values.isEmpty()) {
            return new ArrayList<>();
        }
        Map<String, Object> jsonObject = values.get(0);
        List<FieldInfo> fieldInfos = new ArrayList<>();
        for (Entry<String, Object> entry : jsonObject.entrySet()) {
            Object value = entry.getValue();
            FieldTypeEnum type = null;
            if (value instanceof String) {
                type = FieldTypeEnum.FIELD_TYPE_VARCHAR;
            } else if (value instanceof Integer) {
                type = FieldTypeEnum.FIELD_TYPE_INT24;
            } else if (value instanceof Long) {
                type = FieldTypeEnum.FIELD_TYPE_LONGLONG;
            } else if (value instanceof Boolean) {
                type = FieldTypeEnum.FIELD_TYPE_TINY;
            } else if (value instanceof Double) {
                type = FieldTypeEnum.FIELD_TYPE_DOUBLE;
            } else if (value instanceof JSON) {
                type = FieldTypeEnum.FIELD_TYPE_VARCHAR;
            } else if (value instanceof JSONArray) {
                type = FieldTypeEnum.FIELD_TYPE_VARCHAR;
            } else if (value == null) {
                type = FieldTypeEnum.FIELD_TYPE_NULL;
            } else {
                throw new ProtofuseException("未找到的字段类型:" + value.getClass().getName());
            }
            fieldInfos.add(new FieldInfo(dbName, tableName, tableRealName, entry.getKey(), entry.getKey(), 0, startIndex++, type, (short) 0, (byte) 0));
        }
        return fieldInfos;
    }

    /**
     * 空白字段
     *
     * @return
     */
    public static FieldInfo nullFieldInfo(String fieldRealName, String fieldName) {
        return new FieldInfo(ProtofuseContent.CATALOG_NAME, ProtofuseContent.DEFAULT_NULL_TABLE, ProtofuseContent.DEFAULT_NULL_TABLE, fieldName, fieldRealName, 0, 0, FieldTypeEnum.FIELD_TYPE_NULL, (short) 0, (byte) 0);
    }

}

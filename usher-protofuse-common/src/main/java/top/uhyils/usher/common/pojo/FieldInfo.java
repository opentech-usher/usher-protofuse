package top.uhyils.usher.common.pojo;

import java.util.Objects;
import top.uhyils.usher.common.enums.FieldTypeEnum;

/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月04日 14时11分
 */
public class FieldInfo {


    /**
     * 库名
     */
    private String dbName;

    /**
     * 表名
     */
    private String tableName;

    /**
     * 表原始名称
     */
    private String tableRealName;

    /**
     * 字段名称
     */
    private String fieldName;

    /**
     * 字段真实名称
     */
    private String fieldRealName;

    /**
     * 列长度
     */
    private int length;

    /**
     * 本次返回在字段列表中的位置
     */
    private int index;


    /**
     * 列类型
     */
    private FieldTypeEnum fieldType;

    /**
     * 列标志
     */
    private short fieldMark;

    /**
     * 精度
     */
    private byte accuracy;


    public FieldInfo(String dbName, String tableName, String tableRealName, String fieldName, String fieldRealName, int length, int index, FieldTypeEnum fieldType, short fieldMark, byte accuracy) {
        this.dbName = dbName;
        this.tableName = tableName;
        this.tableRealName = tableRealName;
        this.fieldName = fieldName;
        this.fieldRealName = fieldRealName;
        this.length = length;
        this.index = index;
        this.fieldType = fieldType;
        this.fieldMark = fieldMark;
        this.accuracy = accuracy;
    }


    /**
     * 根据新名字复制一个字段
     *
     * @param newFieldName
     *
     * @return
     */
    public FieldInfo copyWithNewFieldName(String newFieldName) {
        return new FieldInfo(this.dbName, this.tableName, this.tableRealName, newFieldName, this.fieldRealName, this.length, this.index, this.fieldType, this.fieldMark, this.accuracy);
    }

    /**
     * 根据新信息复制一个字段
     *
     * @param newTableName 新表名
     * @param newFieldName 新字段名
     *
     * @return
     */
    public FieldInfo copyWithNewFieldName(String newTableName, String newFieldName) {
        return new FieldInfo(this.dbName, newTableName, this.tableRealName, newFieldName, this.fieldRealName, this.length, this.index, this.fieldType, this.fieldMark, this.accuracy);
    }

    /**
     * 根据新名字复制一个字段
     *
     * @param index 复制为第几个
     *
     * @return
     */
    public FieldInfo copyWithNewFieldName(Integer index) {
        return copyWithNewFieldName(this.fieldName + "(" + index + ")");
    }

    public String getDbName() {
        return dbName;
    }

    public String getTableRealName() {
        return tableRealName;
    }

    public void changeByTableAlias(String tableAlias) {
        this.tableName = tableAlias;
    }

    public int getLength() {
        return length;
    }

    public FieldTypeEnum getFieldType() {
        return fieldType;
    }

    public short getFieldMark() {
        return fieldMark;
    }

    public byte getAccuracy() {
        return accuracy;
    }

    public String getFieldRealName() {
        return fieldRealName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public int getIndex() {
        return index;
    }

    public String getTableName() {
        return tableName;
    }

    /**
     * 获取 表名.列表格式
     *
     * @return
     */
    public String getTableNameDotFieldName() {
        if (tableName != null && !tableName.isEmpty()) {
            return tableName + "." + fieldName;
        }
        return fieldName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FieldInfo fieldInfo = (FieldInfo) o;
        return length == fieldInfo.length && index == fieldInfo.index && fieldMark == fieldInfo.fieldMark && accuracy == fieldInfo.accuracy && Objects.equals(dbName, fieldInfo.dbName) && Objects.equals(tableName, fieldInfo.tableName) && Objects.equals(tableRealName, fieldInfo.tableRealName) && Objects.equals(fieldName, fieldInfo.fieldName) && Objects.equals(fieldRealName, fieldInfo.fieldRealName) && fieldType == fieldInfo.fieldType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dbName, tableName, tableRealName, fieldName, fieldRealName, length, index, fieldType, fieldMark, accuracy);
    }

    @Override
    public String toString() {
        return new StringBuilder("{")
            .append("\"dbName\":\"")
            .append(dbName).append('\"')
            .append(",\"tableName\":\"")
            .append(tableName).append('\"')
            .append(",\"tableRealName\":\"")
            .append(tableRealName).append('\"')
            .append(",\"fieldName\":\"")
            .append(fieldName).append('\"')
            .append(",\"fieldRealName\":\"")
            .append(fieldRealName).append('\"')
            .append(",\"length\":")
            .append(length)
            .append(",\"index\":")
            .append(index)
            .append(",\"fieldType\":")
            .append(fieldType)
            .append(",\"fieldMark\":")
            .append(fieldMark)
            .append(",\"accuracy\":")
            .append(accuracy)
            .append('}')
            .toString();
    }
}

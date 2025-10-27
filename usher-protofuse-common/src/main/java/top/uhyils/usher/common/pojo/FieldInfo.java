package top.uhyils.usher.common.pojo;

import java.util.Objects;
import top.uhyils.usher.common.enums.FieldTypeEnum;

/**
 * 数据库字段信息封装类
 * <p>
 * 用于描述数据库表字段的元信息，包括字段名、类型、长度等属性
 * 主要用于SQL执行结果的字段描述和元数据传递
 * </p>
 *
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月04日 14时11分
 */
public class FieldInfo {


    /**
     * 库名
     */
    private String namespace;

    /**
     * 表名
     */
    private String module;

    /**
     * 表原始名称
     */
    private String moduleRealName;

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


    public FieldInfo(String namespace, String module, String moduleRealName, String fieldName, String fieldRealName, int length, int index, FieldTypeEnum fieldType, short fieldMark, byte accuracy) {
        this.namespace = namespace;
        this.module = module;
        this.moduleRealName = moduleRealName;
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
        return new FieldInfo(this.namespace, this.module, this.moduleRealName, newFieldName, this.fieldRealName, this.length, this.index, this.fieldType, this.fieldMark, this.accuracy);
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
        return new FieldInfo(this.namespace, newTableName, this.moduleRealName, newFieldName, this.fieldRealName, this.length, this.index, this.fieldType, this.fieldMark, this.accuracy);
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

    public String getNamespace() {
        return namespace;
    }

    public String getModuleRealName() {
        return moduleRealName;
    }

    public void changeByModuleAlias(String moduleAlias) {
        this.module = moduleAlias;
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

    public String getModule() {
        return module;
    }

    /**
     * 获取 表名.列表格式
     *
     * @return
     */
    public String getTableNameDotFieldName() {
        if (module != null && !module.isEmpty()) {
            return module + "." + fieldName;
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
        return length == fieldInfo.length && index == fieldInfo.index && fieldMark == fieldInfo.fieldMark && accuracy == fieldInfo.accuracy && Objects.equals(namespace, fieldInfo.namespace) && Objects.equals(module, fieldInfo.module) && Objects.equals(moduleRealName, fieldInfo.moduleRealName) && Objects.equals(fieldName, fieldInfo.fieldName) && Objects.equals(fieldRealName, fieldInfo.fieldRealName) && fieldType == fieldInfo.fieldType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(namespace, module, moduleRealName, fieldName, fieldRealName, length, index, fieldType, fieldMark, accuracy);
    }

    @Override
    public String toString() {
        return new StringBuilder("{")
            .append("\"dbName\":\"")
            .append(namespace).append('\"')
            .append(",\"tableName\":\"")
            .append(module).append('\"')
            .append(",\"tableRealName\":\"")
            .append(moduleRealName).append('\"')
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

package top.uhyils.usher.common.pojo;

import com.alibaba.fastjson2.JSONObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.exception.ProtofuseException;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年08月15日 09时19分
 */
public class SqlInvokeCommandBuilder {

    private static final String SPLIT_DOT = ".";

    /**
     * 参数
     */
    private final JSONObject params = new JSONObject();

    /**
     * header
     */
    private final Map<String, String> header = new HashMap<>();

    /**
     * 库名称
     */
    private String namespace;

    /**
     * 表名称
     */
    private String module;


    /**
     * 别名
     */
    private String alias;

    /**
     * 修改时的字段
     */
    private Map<String, String> updateItems;

    /**
     * 类型
     */
    private InvokeTypeEnum type;

    public SqlInvokeCommandBuilder() {
    }

    public void type(InvokeTypeEnum type) {
        this.type = type;
    }

    /**
     * 添加post参数
     *
     * @param postMap
     *
     * @return
     */
    public SqlInvokeCommandBuilder addPostMap(Map<String, Object> postMap) {
        params.putAll(postMap);
        return this;
    }

    public SqlInvokeCommandBuilder updateItem(Map<String, String> itemMap) {
        this.updateItems = itemMap;
        return this;
    }

    /**
     * 添加get参数
     *
     * @param getMap
     *
     * @return
     */
    public SqlInvokeCommandBuilder addGetMap(Map<String, String[]> getMap) {
        Map<String, Object> result = new HashMap<>();
        for (Entry<String, String[]> stringEntry : getMap.entrySet()) {
            String key = stringEntry.getKey();
            String[] value = stringEntry.getValue();
            if (value.length == 1) {
                result.put(key, value[0]);
            } else {
                result.put(key, value);
            }
        }
        params.putAll(result);
        return this;
    }

    /**
     * 添加table
     *
     * @param module
     *
     * @return
     */
    public SqlInvokeCommandBuilder fillModule(String module) {
        this.module = module;
        return this;
    }

    /**
     * 添加库
     *
     * @param namespace
     *
     * @return
     */
    public SqlInvokeCommandBuilder fillNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    /**
     * 添加自定义参数
     *
     * @param path sql调用过来的形式
     *
     * @return
     */
    public SqlInvokeCommandBuilder addArgs(Map<String, Object> path) {
        this.params.putAll(path);
        return this;
    }

    /**
     * 添加header参数
     *
     * @param header
     *
     * @return
     */
    public SqlInvokeCommandBuilder addHeader(Map<String, String> header) {
        this.header.putAll(header);
        return this;
    }


    /**
     * 构建command
     *
     * @return
     */
    public SqlInvokeCommand build() {
        checkBuild();
        delParamAlias();
        SqlInvokeCommand invokeCommand = new SqlInvokeCommand();
        invokeCommand.setAlias(this.alias);
        invokeCommand.setHeader(this.header);
        invokeCommand.setParams(this.params);
        invokeCommand.setNamespace(this.namespace);
        invokeCommand.setModule(this.module);
        invokeCommand.setType(this.type);
        invokeCommand.setUpdateItems(this.updateItems);
        return invokeCommand;
    }

    public void addAlias(String alias) {
        this.alias = alias;
    }

    private void checkBuild() {
        if (this.type == null) {
            throw new ProtofuseException("type不能为空");
        }
    }

    /**
     * 删除参数中的别名前缀
     * 当参数键以别名开头时，移除别名前缀以获取真实参数名
     */
    private void delParamAlias() {
        if (this.alias == null || this.alias.isEmpty()) {
            return;
        }
        String s = this.alias + SPLIT_DOT;
        Map<String, Object> result = new HashMap<>(8);
        for (Entry<String, Object> entry : params.entrySet()) {
            String key = entry.getKey();
            if (key.startsWith(s)) {
                String newKey = key.substring(s.length());
                result.put(newKey, entry.getValue());
                continue;
            }
            result.put(key, entry.getValue());
        }
        this.params.clear();
        this.params.putAll(result);
    }


}

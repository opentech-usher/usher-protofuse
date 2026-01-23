package top.uhyils.usher.common.pojo;

import com.alibaba.fastjson2.JSONObject;
import java.io.Serializable;
import java.util.Map;
import top.uhyils.usher.common.enums.InvokeTypeEnum;

/**
 * 对接中心执行方法command
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年08月12日 10时19分
 */
public class SqlInvokeCommand implements Serializable {


    /**
     * 入参
     */
    private JSONObject params;

    /**
     * 请求头
     */
    private Map<String, String> header;


    /**
     * 库名称
     */
    private String namespace;

    /**
     * 表名称
     */
    private String module;

    /**
     * 类型
     */
    private InvokeTypeEnum type;


    /**
     * 别名
     */
    private String alias;

    /**
     * 修改时的字段
     */
    private Map<String, String> updateItems;

    public JSONObject getParams() {
        return params;
    }

    public void setParams(JSONObject params) {
        this.params = params;
    }

    public Map<String, String> getHeader() {
        return header;
    }

    public void setHeader(Map<String, String> header) {
        this.header = header;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public InvokeTypeEnum getType() {
        return type;
    }

    public void setType(InvokeTypeEnum type) {
        this.type = type;
    }

    public Map<String, String> getUpdateItems() {
        return updateItems;
    }

    public void setUpdateItems(Map<String, String> updateItems) {
        this.updateItems = updateItems;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }
}

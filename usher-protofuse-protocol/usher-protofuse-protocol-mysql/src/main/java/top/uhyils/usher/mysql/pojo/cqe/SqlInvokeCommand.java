package top.uhyils.usher.mysql.pojo.cqe;

import com.alibaba.fastjson2.JSONObject;
import java.io.Serializable;
import java.util.Map;
import top.uhyils.usher.common.enums.QuerySqlTypeEnum;

/**
 * 对接中心执行方法command
 *
 * @author uhyils <247452312@qq.com>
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
    private String database;

    /**
     * 表名称
     */
    private String table;

    /**
     * 类型
     */
    private QuerySqlTypeEnum type;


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

    public String getDatabase() {
        return database;
    }

    public void setDatabase(String database) {
        this.database = database;
    }

    public String getTable() {
        return table;
    }

    public void setTable(String table) {
        this.table = table;
    }

    public QuerySqlTypeEnum getType() {
        return type;
    }

    public void setType(QuerySqlTypeEnum type) {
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

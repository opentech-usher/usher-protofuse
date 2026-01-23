package top.uhyils.usher.node.pojo;

import com.alibaba.fastjson2.JSONObject;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.enums.InvokeTypeEnum;

/**
 * 叶子节点真正执行时需要的信息
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年01月10日 09时39分
 */
public class CallInfo implements Serializable {

    /**
     * 支持的类型
     */
    private List<InvokeTypeEnum> supportSqlTypes;

    /**
     * 对应的类型支持的参数
     */
    private Map<InvokeTypeEnum, JSONObject> params;

    public List<InvokeTypeEnum> getSupportSqlTypes() {
        return supportSqlTypes;
    }

    public void setSupportSqlTypes(List<InvokeTypeEnum> supportSqlTypes) {
        this.supportSqlTypes = supportSqlTypes;
    }

    public Map<InvokeTypeEnum, JSONObject> getParams() {
        return params;
    }

    public void setParams(Map<InvokeTypeEnum, JSONObject> params) {
        this.params = params;
    }
}

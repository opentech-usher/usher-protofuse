package top.uhyils.usher.plan.pojo;

import com.alibaba.fastjson2.JSONObject;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.plan.plan.SqlPlan;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年03月24日 19时03分
 */
public class NodeInvokeResult implements Serializable {

    /**
     * 字段
     */
    private List<FieldInfo> fieldInfos;

    /**
     * 结果
     */
    private List<JSONObject> result;

    /**
     * 来源执行计划
     */
    private SqlPlan sourcePlan;

    public NodeInvokeResult(SqlPlan sourcePlan) {
        this.sourcePlan = sourcePlan;
    }

    public static NodeInvokeResult build(List<FieldInfo> fieldInfos, List<JSONObject> result, SqlPlan plan) {
        NodeInvokeResult build = new NodeInvokeResult(plan);
        build.setFieldInfos(fieldInfos);
        build.setResult(result);
        return build;
    }

    public List<FieldInfo> getFieldInfos() {
        return fieldInfos;
    }

    public void setFieldInfos(List<FieldInfo> fieldInfos) {
        this.fieldInfos = fieldInfos;
    }

    public List<JSONObject> getResult() {
        return result;
    }

    public void setResult(List<JSONObject> result) {
        this.result = result;
    }

    public SqlPlan getSourcePlan() {
        return sourcePlan;
    }

    public void setSourcePlan(SqlPlan sourcePlan) {
        this.sourcePlan = sourcePlan;
    }
}

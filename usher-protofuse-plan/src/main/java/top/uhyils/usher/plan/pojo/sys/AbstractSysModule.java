package top.uhyils.usher.plan.pojo.sys;

import com.alibaba.fastjson2.JSONObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.util.SqlStringUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月01日 10时14分
 */
public abstract class AbstractSysModule implements SysTable {

    /**
     * 入参
     */
    protected Map<String, Object> params;

    protected PlanHandler handler;

    protected AbstractSysModule(PlanHandler handler, Map<String, Object> params) {
        this.params = params;
        this.handler = handler;
    }

    @Override
    public NodeInvokeResult getResult(String moduleAlias) {
        NodeInvokeResult nodeInvokeResult = doGetResultNoParams();
        if (SqlStringUtil.isNotEmpty(moduleAlias)) {
            for (FieldInfo fieldInfo : nodeInvokeResult.getFieldInfos()) {
                fieldInfo.changeByModuleAlias(moduleAlias);
            }
        }
        if (params == null || params.isEmpty()) {
            return nodeInvokeResult;
        }

        List<JSONObject> result = nodeInvokeResult.getResult();
        Iterator<JSONObject> iterator = result.iterator();
        while (iterator.hasNext()) {
            JSONObject jsonNext = iterator.next();
            boolean pass = true;
            // 遍历条件.筛选
            for (Entry<String, Object> param : params.entrySet()) {
                Object o = jsonNext.get(param.getKey().toUpperCase());
                if (param.getValue() instanceof List) {
                    if (!((List<?>) param.getValue()).contains(o)) {
                        pass = false;
                        break;
                    }
                } else if (!Objects.equals(o, param.getValue())) {
                    pass = false;
                    break;
                }
            }
            if (!pass) {
                iterator.remove();
            }
        }
        return nodeInvokeResult;
    }

    /**
     * 无参数获取指定结果
     *
     * @return
     */
    protected abstract NodeInvokeResult doGetResultNoParams();


}

package top.uhyils.usher.plan.pojo.sys;

import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月11日 16时15分
 */
public class MDual extends AbstractSysTable {


    public MDual(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
        this.params = params.entrySet().stream().collect(Collectors.toMap(t -> t.getKey().toLowerCase(), Entry::getValue));
    }

    @Override
    public NodeInvokeResult doGetResultNoParams() {
        // dual查询的时候返回结果至少一行,用来给其他常量提前填充值
        List<Map<String, Object>> result = new ArrayList<>();
        result.add(new JSONObject());
        return NodeInvokeResult.build(new ArrayList<>(), result, null);
    }
}

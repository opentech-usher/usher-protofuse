package top.uhyils.usher.plan.plan.use;

import java.util.Map;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.plan.plan.UsePlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月29日 10时27分
 */
public class UseSqlPlanImpl extends UsePlan {

    public UseSqlPlanImpl(String namespace, Map<String, String> headers, Map<String, Object> params) {
        super(namespace, headers, params);
    }


    @Override
    public NodeInvokeResult invoke(Map<String, String> headers) {
        ProtofuseSession protofuseSession = ProtofuseContent.CALLER_INFO.get();
        protofuseSession.setNamespace(namespace);
        return new NodeInvokeResult(this);
    }
}

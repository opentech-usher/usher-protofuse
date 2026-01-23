package top.uhyils.usher.mysql.node;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.enums.SysTableEnum;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.pojo.sys.SysTable;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年09月01日 11时02分
 */
public class SysProviderCallNode implements CallNode {


    /**
     * 节点处理
     */
    private final PlanHandler handler;

    private String namespace;

    private String module;

    private String alias;

    public SysProviderCallNode(String namespace, String module, String alias, PlanHandler handler) {
        this.namespace = namespace;
        this.module = module;
        this.alias = alias;
        this.handler = handler;
    }


    @Override
    public Pair<List<FieldInfo>, List<JSONObject>> call(Map<String, String> header, JSONObject params, Long traceId, List<Integer> rpcIds) {
        if (StringUtil.isEmpty(namespace)) {
            throw new ProtofuseException("命名空间不存在");
        }
        if (StringUtil.isEmpty(module)) {
            throw new ProtofuseException("模块不存在");
        }
        SysTableEnum parse = SysTableEnum.parse(namespace, module);
        SysTable sysTable = parse.getSysTable(handler, params);
        NodeInvokeResult result = sysTable.getResult(alias);
        return new Pair<>(result.getFieldInfos(), result.getResult());
    }

    @Override
    public NamespaceInfo changeToNamespaceInfo() {
        return null;
    }

    @Override
    public NodeModuleInfo changeToModuleInfo() {
        return null;
    }
}

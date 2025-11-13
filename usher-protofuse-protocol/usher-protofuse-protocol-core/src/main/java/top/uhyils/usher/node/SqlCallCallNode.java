package top.uhyils.usher.node;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.CallInfo;
import top.uhyils.usher.node.pojo.NodeFactory;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.pojo.call.AbstractCallNode;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.util.PlanUtil;

/**
 * 执行中间节点, 在宏观上是一个图,每个节点中都保存着一条sql语句用来递归执行后面的节点 具体哪个节点是根据解析的执行计划来确定
 * mysql可以根据请求的sql语句组成一个临时的节点
 * rpc可以根据请求的节点拼装为一个sql语句 再跑mysql的逻辑
 * mq可以根据topic 和tag 来确定一个节点 拼装撑sql后执行
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月08日 16时34分
 */
public class SqlCallCallNode extends AbstractCallNode {


    private static final String SQL_KEY = "sql";

    private final String sql;

    public SqlCallCallNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo, AbstractNodeHandler nodeHandler) {
        super(myInvokeCommand, nodeModuleInfo, nodeHandler);
        CallInfo callInfo = nodeModuleInfo.getCallInfo();
        if (!callInfo.getSupportSqlTypes().contains(myInvokeCommand.getType())) {
            throw new ProtofuseException("库:" + nodeModuleInfo.getNamespace() + ",表:" + nodeModuleInfo.getModule() + ", 不支持" + myInvokeCommand.getType() + "模式");
        }
        JSONObject jsonObject = callInfo.getParams().get(myInvokeCommand.getType());

        this.sql = jsonObject.getString(SQL_KEY);
    }

    @Override
    public Pair<List<FieldInfo>, List<JSONObject>> call(Map<String, String> header, JSONObject params, Long traceId, List<Integer> rpcIds) {
        NodeInvokeResult execute = PlanUtil.execute(sql, header, params, command -> {
            CallNode callNode = NodeFactory.makeNode(command, nodeHandler);
            Pair<List<FieldInfo>, List<JSONObject>> call = callNode.call(command.getHeader(), command.getParams(), traceId, rpcIds);
            NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(null);
            nodeInvokeResult.setFieldInfos(call.getKey());
            nodeInvokeResult.setResult(call.getValue());
            return nodeInvokeResult;
        });
        return new Pair<>(execute.getFieldInfos(), execute.getResult());
    }


    /**
     * 节点对应的sql
     *
     * @return
     */
    protected String sql() {
        return sql;
    }

}

package top.uhyils.usher.protocol;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.context.TraceContext;
import top.uhyils.usher.node.SqlCallCallNode;
import top.uhyils.usher.node.pojo.NodeFactory;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.plan.PlanFactory;
import top.uhyils.usher.plan.plan.SqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.util.PlanUtil;

/**
 * 抽象协议核心处理模板
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月27日 14时04分
 */
public abstract class AbstractProtocolCoreHandler implements ProtocolCoreHandler {

    static {
        NodeFactory.addSupportType("call_node", SqlCallCallNode::new);
    }

    /**
     * 调用核心 执行sql
     *
     * @param sql     需要执行的sql
     * @param headers 请求头
     * @param context 上下文
     *
     * @return
     */
    @Override
    public NodeInvokeResult invoke(String sql, Map<String, String> headers, ProtocolContext context, Function<SqlInvokeCommand, CallNode> handler, Long traceId, List<Integer> rpcId) {
        List<SqlPlan> sqlPlans = PlanUtil.analysisSqlToPlan(sql);
        if (CollectionUtil.isEmpty(sqlPlans)) {
            return new NodeInvokeResult(null);
        }
        return invoke(sqlPlans, headers, context, handler, traceId, rpcId);
    }

    /**
     * 调用核心 执行对应模块
     *
     * @param namespace 命名空间
     * @param module    模块
     * @param params    参数
     * @param headers
     * @param context   上下文
     * @param handler
     *
     * @return
     */
    @Override
    public NodeInvokeResult invoke(String namespace, String module, Map<String, Object> params, Map<String, String> headers, ProtocolContext context, Function<SqlInvokeCommand, CallNode> handler, Long traceId, List<Integer> rpcId) {
        SqlPlan sqlPlan = PlanFactory.buildBlockQuerySelectSqlPlan(namespace, module, headers, params);
        return invoke(Collections.singletonList(sqlPlan), headers, context, handler, traceId, rpcId);
    }

    /**
     * 调用核心 执行执行计划
     *
     * @param sqlPlans 需要执行的执行计划
     * @param headers
     * @param context  上下文
     * @param handler
     *
     * @return
     */
    @Override
    public NodeInvokeResult invoke(List<SqlPlan> sqlPlans, Map<String, String> headers, ProtocolContext context, Function<SqlInvokeCommand, CallNode> handler, Long traceId, List<Integer> rpcIds) {

        Long traceId_ = initTraceId(traceId);
        List<Integer> rpcIds_ = initRpcIds(rpcIds);

        return PlanUtil.execute(sqlPlans, headers, new JSONObject(), command -> {
            CallNode callNode = handler.apply(command);
            Pair<List<FieldInfo>, List<JSONObject>> call = callNode.call(command.getHeader(), command.getParams(), traceId_, rpcIds_);
            NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(null);
            nodeInvokeResult.setFieldInfos(call.getKey());
            nodeInvokeResult.setResult(call.getValue());
            return nodeInvokeResult;
        });
    }

    /**
     * 初始化rpcIds
     *
     * @param rpcIds
     *
     * @return
     */
    private List<Integer> initRpcIds(List<Integer> rpcIds) {
        if (CollectionUtil.isNotEmpty(rpcIds)) {
            TraceContext.setRpcId(rpcIds);
            return rpcIds;
        }
        return TraceContext.getNextRpcIds();
    }

    /**
     * 初始化traceId
     *
     * @param traceId
     *
     * @return
     */
    private Long initTraceId(Long traceId) {
        if (traceId != null) {
            TraceContext.setThraceId(traceId);
            return traceId;
        }
        return TraceContext.getThraceId();
    }
}

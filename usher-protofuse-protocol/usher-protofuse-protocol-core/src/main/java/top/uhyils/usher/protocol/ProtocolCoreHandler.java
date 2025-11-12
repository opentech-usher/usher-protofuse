package top.uhyils.usher.protocol;


import java.util.List;
import java.util.Map;
import java.util.function.Function;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.plan.SqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * 协议核心处理
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月27日 11时22分
 */
public interface ProtocolCoreHandler {


    /**
     * 调用核心 执行sql
     *
     * @param sql     需要执行的sql
     * @param context 上下文
     *
     * @return
     */
    NodeInvokeResult invoke(String sql, Map<String, String> headers, ProtocolContext context, Function<SqlInvokeCommand, CallNode> handler, String traceId, List<String> rpcId);

    /**
     * 调用核心 执行对应模块
     *
     * @param namespace 命名空间
     * @param module    模块
     * @param params    参数
     * @param context   上下文
     *
     * @return
     */
    NodeInvokeResult invoke(String namespace, String module, Map<String, Object> params, Map<String, String> headers, ProtocolContext context, Function<SqlInvokeCommand, CallNode> handler, String traceId, List<String> rpcId);


    /**
     * 调用核心 执行执行计划
     *
     * @param sqlPlans 需要执行的执行计划
     * @param context  上下文
     *
     * @return
     */
    NodeInvokeResult invoke(List<SqlPlan> sqlPlans, Map<String, String> headers, ProtocolContext context, Function<SqlInvokeCommand, CallNode> handler, String traceId, List<String> rpcId);


}

//package top.uhyils.usher.node.pojo.call;
//
//import com.alibaba.fastjson2.JSONObject;
//import java.util.Map;
//import java.util.function.Function;
//import top.uhyils.usher.common.exception.ProtofuseException;
//import top.uhyils.usher.node.pojo.CallInfo;
//import top.uhyils.usher.node.pojo.NodeInvokeResult;
//import top.uhyils.usher.node.pojo.SqlInvokeCommand;
//import top.uhyils.usher.node.pojo.TableInfo;
//
///**
// * 执行中间节点, 在宏观上是一个图,每个节点中都保存着一条sql语句用来递归执行后面的节点 具体哪个节点是根据解析的执行计划来确定
// * mysql可以根据请求的sql语句组成一个临时的节点
// * rpc可以根据请求的节点拼装为一个sql语句 再跑mysql的逻辑
// * mq可以根据topic 和tag 来确定一个节点 拼装撑sql后执行
// *todo 这里记得放开
// * @author uhyils <247452312@qq.com>
// * @date 文件创建日期 2025年01月08日 16时34分
// */
//public class SqlCallCallNode extends AbstractCallNode {
//
//
//    private static final String SQL_KEY = "sql";
//
//    private final String sql;
//
//    private final Function<SqlInvokeCommand, NodeInvokeResult> handler;
//
//    public SqlCallCallNode(SqlInvokeCommand myInvokeCommand, TableInfo tableInfo, Function<SqlInvokeCommand, NodeInvokeResult> handler) {
//        super(myInvokeCommand, tableInfo);
//        CallInfo callInfo = tableInfo.getCallInfo();
//        if (!callInfo.getSupportSqlTypes().contains(myInvokeCommand.getType())) {
//            throw new ProtofuseException("库:" + tableInfo.getDatabaseName() + ",表:" + tableInfo.getTableName() + ", 不支持" + myInvokeCommand.getType() + "模式");
//        }
//        JSONObject jsonObject = callInfo.getParams().get(myInvokeCommand.getType());
//
//        this.sql = jsonObject.getString(SQL_KEY);
//        this.handler = handler;
//    }
//
//    public SqlCallCallNode(String sql, Function<SqlInvokeCommand, NodeInvokeResult> handler) {
//        super(null, null);
//        this.sql = sql;
//        this.handler = handler;
//    }
//
//    @Override
//    public NodeInvokeResult call(Map<String, String> header, JSONObject params) {
//        return PlanUtil.execute(sql, header, params, handler);
//    }
//
//    /**
//     * 节点对应的sql
//     *
//     * @return
//     */
//    protected String sql() {
//        return sql;
//    }
//
//}

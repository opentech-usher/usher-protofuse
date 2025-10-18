package top.uhyils.usher.plan.plan.delete;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLPropertyExpr;
import com.alibaba.druid.sql.ast.statement.SQLExprTableSource;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlCharExpr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.QuerySqlTypeEnum;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.common.pojo.SqlInvokeCommandBuilder;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.plan.AbstractSqlSqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.pojo.SqlTableSourceBinaryTreeInfo;
import top.uhyils.usher.plan.sql.ExprParseResultInfo;
import top.uhyils.usher.plan.util.SqlStringUtil;
import top.uhyils.usher.plan.util.UsherSqlPlanUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月09日 16时36分
 */
public class DeleteSqlPlanImpl extends AbstractSqlSqlPlan {

    private final SqlTableSourceBinaryTreeInfo froms;

    public DeleteSqlPlanImpl(SqlTableSourceBinaryTreeInfo froms, Map<String, String> headers, Map<String, Object> params) {
        super("delete " + froms.getTableSource().getName(), headers, params);
        this.froms = froms;
    }

    @Override
    public NodeInvokeResult invoke(Map<String, String> headers) {
        SqlInvokeCommandBuilder sqlInvokeCommandBuilder = new SqlInvokeCommandBuilder();
        sqlInvokeCommandBuilder.type(QuerySqlTypeEnum.DELETE);
        sqlInvokeCommandBuilder.addArgs(params);
        sqlInvokeCommandBuilder.addHeader(headers);
        SQLExprTableSource tableSource = froms.getTableSource();
        sqlInvokeCommandBuilder.addAlias(tableSource.getAlias());
        SQLPropertyExpr expr = (SQLPropertyExpr) tableSource.getExpr();
        String owner = expr.getOwnernName();
        String tableName = expr.getName();

        if (tableName.startsWith("&")) {
            throw new SqlParseException("错误,delete语句的table不能是子查询或引用类型");
        }
        List<SQLBinaryOpExpr> where = froms.getWhere();
        Map<String, Object> whereParams = new HashMap<>();
        if (where != null) {
            for (SQLBinaryOpExpr sqlBinaryOpExpr : where) {
                SQLExpr left = sqlBinaryOpExpr.getLeft();
                SQLExpr right = sqlBinaryOpExpr.getRight();

                // where两边都不是属性的时候直接忽略
                if (!(left instanceof SQLIdentifierExpr) && !(right instanceof SQLIdentifierExpr)) {
                    continue;
                }
                String leftStr = null;
                // 这里解析符号左边的参数
                if (left.toString().startsWith("&")) {
                    ExprParseResultInfo<Object> leftResponseInfo = UsherSqlPlanUtil.parse(left, lastAllPlanResult, lastNodeInvokeResult);
                    leftStr = leftResponseInfo.get().toString();
                } else {
                    leftStr = left.toString();
                }
                List<Object> rightObjs = new ArrayList<>();
                // 这里解析符号右边的参数
                if (right instanceof MySqlCharExpr && ((MySqlCharExpr) right).getText().startsWith("&")) {
                    ExprParseResultInfo<Object> rightResponseInfo = UsherSqlPlanUtil.parse(right, lastAllPlanResult, lastNodeInvokeResult);
                    rightObjs.addAll(rightResponseInfo.getListResult());
                } else {
                    rightObjs.add(right.toString());
                }
                whereParams.put(leftStr, rightObjs);
            }
        }
        sqlInvokeCommandBuilder.addArgs(whereParams);
        String database = ProtofuseContent.CALLER_INFO.get().getDatabaseName();
        if (owner != null) {
            sqlInvokeCommandBuilder.fillDatabase(owner);
        } else if (SqlStringUtil.isNotEmpty(database)) {
            sqlInvokeCommandBuilder.fillDatabase(database);
        } else {
            throw new SqlParseException("No database selected");
        }
        sqlInvokeCommandBuilder.fillTable(tableName);
        SqlInvokeCommand build = sqlInvokeCommandBuilder.build();
        NodeInvokeResult nodeInvokeResult = handler.apply(build);
        nodeInvokeResult.setSourcePlan(this);

        // 平铺/展开结果中的json
        nodeInvokeResult = tileResultJson(nodeInvokeResult);
        return nodeInvokeResult;
    }
}

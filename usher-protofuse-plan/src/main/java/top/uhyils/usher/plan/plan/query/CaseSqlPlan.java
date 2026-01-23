package top.uhyils.usher.plan.plan.query;

import com.alibaba.druid.sql.ast.expr.SQLCaseExpr.Item;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.plan.plan.AbstractSqlSqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * case语句执行计划
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年08月26日 15时56分
 */
public abstract class CaseSqlPlan extends AbstractSqlSqlPlan {

    /**
     * case语句
     */
    protected List<Item> items;

    protected String alias;

    protected Long parentSqlPlanId;

    protected NodeInvokeResult parentSqlResult;

    protected CaseSqlPlan(String sql, Map<String, String> headers, List<Item> items, String alias, Long parentSqlPlanId) {
        super(sql, headers, new HashMap<>());
        this.items = items;
        this.alias = alias;
        this.parentSqlPlanId = parentSqlPlanId;
    }

    @Override
    public void complete(Map<Long, NodeInvokeResult> planArgs, Function<SqlInvokeCommand, NodeInvokeResult> handler) {
        super.complete(planArgs, handler);
        this.parentSqlResult = planArgs.get(parentSqlPlanId);
    }
}

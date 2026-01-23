package top.uhyils.usher.plan.plan.query.impl;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOperator;
import com.alibaba.druid.sql.ast.expr.SQLCaseExpr.Item;
import com.alibaba.druid.sql.ast.expr.SQLCharExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLNumberExpr;
import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.plan.plan.query.CaseSqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.util.SqlStringUtil;
import top.uhyils.usher.util.CollectionUtil;
import top.uhyils.usher.util.MapUtil;

/**
 * case sql执行计划
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年08月26日 16时31分
 */
public class CaseSqlPlanImpl extends CaseSqlPlan {


    public CaseSqlPlanImpl(String sql, Map<String, String> headers, List<Item> items, String alias, Long parentSqlPlanId) {
        super(sql, headers, items, alias, parentSqlPlanId);
    }


    @Override
    public NodeInvokeResult invoke(Map<String, String> headers) {

        ProtofuseSession mysqlTcpLink = ProtofuseContent.getCallerInfo();
        if (CollectionUtil.isEmpty(items)) {
            return new NodeInvokeResult(null);
        }
        Item firstItem = items.get(0);
        Class<?> fieldType = null;
        SQLExpr valueExpr = firstItem.getValueExpr();
        if (valueExpr instanceof SQLCharExpr) {
            fieldType = String.class;
        } else {
            throw new ProtofuseException("未知的case结果值");
        }
        List<JSONObject> result = new ArrayList<>();

        for (JSONObject jsonObject : parentSqlResult.getResult()) {
            boolean haveLineResult = false;
            for (Item item : items) {
                SQLExpr conditionExpr = item.getConditionExpr();
                if (conditionExpr instanceof SQLBinaryOpExpr) {
                    SQLExpr left = ((SQLBinaryOpExpr) conditionExpr).getLeft();
                    SQLExpr right = ((SQLBinaryOpExpr) conditionExpr).getRight();
                    SQLBinaryOperator operator = ((SQLBinaryOpExpr) conditionExpr).getOperator();
                    Object parseLeft = parseSqlExpr(left, jsonObject);
                    Object parseRight = parseSqlExpr(right, jsonObject);
                    boolean operatorResult;
                    switch (operator) {
                        case Like:
                            operatorResult = SqlStringUtil.likeMatching(parseLeft.toString(), parseRight);
                            break;
                        case Equality:
                            operatorResult = StringUtil.equalsObject(parseLeft, parseRight);
                            break;
                        case NotEqual:
                            operatorResult = !StringUtil.equalsObject(parseLeft, parseRight);
                            break;
                        default:
                            throw new ProtofuseException("case 未支持的判断类型:{}", operator.toString());
                    }
                    if (operatorResult) {
                        Object lineResult = parseSqlExpr(item.getValueExpr(), jsonObject);
                        JSONObject e = new JSONObject();
                        e.put(alias, lineResult);
                        result.add(e);
                        haveLineResult = true;
                        break;
                    }
                }
            }
            if (!haveLineResult) {
                JSONObject e = new JSONObject();
                e.put(alias, null);
                result.add(e);
            }
        }
        NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(null);
        nodeInvokeResult.setFieldInfos(Collections.singletonList(FieldTypeEnum.makeFieldInfo(mysqlTcpLink.getNamespace(), ProtofuseContent.DEFAULT_METHOD_CALL_TABLE, ProtofuseContent.DEFAULT_METHOD_CALL_TABLE, fieldType, 0, alias)));
        nodeInvokeResult.setResult(result);

        return nodeInvokeResult;
    }

    /**
     * 解析sql表达式
     *
     * @param sqlExpr    sql表达式
     * @param jsonObject JSON结果
     *
     * @return
     */
    private Object parseSqlExpr(SQLExpr sqlExpr, JSONObject jsonObject) {
        if (sqlExpr instanceof SQLCharExpr) {
            return sqlExpr.toString();
        }
        if (sqlExpr instanceof SQLIdentifierExpr) {
            return MapUtil.getIgnoreCase(jsonObject, sqlExpr.toString());
        }
        if (sqlExpr instanceof SQLNumberExpr) {
            return ((SQLNumberExpr) sqlExpr).getNumber();
        }
        throw new ProtofuseException("case 下不支持的变量:{}", sqlExpr.toString());
    }


}

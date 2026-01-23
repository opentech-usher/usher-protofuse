package top.uhyils.usher.plan.plan.query.impl;

import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.plan.plan.query.InnerJoinSqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.pojo.SqlTableSourceBinaryTreeInfo;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2022年08月26日 16时32分
 */
public class InnerJoinSqlPlanImpl extends InnerJoinSqlPlan {

    public InnerJoinSqlPlanImpl(Map<String, String> headers, SqlTableSourceBinaryTreeInfo tree, Long leftPlanId, Long rightPlanId) {
        super(headers, tree, leftPlanId, rightPlanId);
    }

    @Override
    public NodeInvokeResult invoke(Map<String, String> headers) {
        NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(this);
        nodeInvokeResult.setFieldInfos(allFieldInfo());
        /*此处两个不同行列数的table 需要融合在一起 on中的条件是融合前需要遵守的,也是合并表的依据 where 是合并后进行筛选*/
        // on里的条件
        List<List<SQLBinaryOpExpr>> lists = splitCondition();

        List<JSONObject> leftResults = this.leftResult.getResult();
        List<JSONObject> rightResults = this.rightResult.getResult();

        List<JSONObject> result = new ArrayList<>();
        String leftAlias = leftTree.getTableSource().getAlias();
        String rightAlias = rightTree.getTableSource().getAlias();

        List<JSONObject> leftCopy = copyList(leftResults);
        List<JSONObject> rightCopy = copyList(rightResults);

        for (Object rightResult : rightResults) {
            JSONObject jsonRightResult = (JSONObject) rightResult;
            for (Object leftResult : leftResults) {
                JSONObject jsonLeftResult = (JSONObject) leftResult;
                // 如果这是一个可以合并的行
                if (checkMerge(jsonLeftResult, jsonRightResult, lists, leftAlias, rightAlias)) {
                    JSONObject copy = jsonRightResult.clone();
                    copy.putAll(jsonLeftResult);
                    result.add(copy);
                    leftCopy.remove(leftResult);
                    rightCopy.remove(rightResult);
                }
            }
        }
        //这里加left
        for (JSONObject leftResult : leftCopy) {
            JSONObject jsonLeftResult = leftResult;
            JSONObject copy = jsonLeftResult.clone();
            result.add(copy);
        }
        //这里加 right
        for (JSONObject rightResult : rightCopy) {
            JSONObject jsonRightResult = rightResult;
            JSONObject copy = jsonRightResult.clone();
            result.add(copy);
        }
        nodeInvokeResult.setResult(result);
        return nodeInvokeResult;
    }

    private List<JSONObject> copyList(List<JSONObject> list) {
        List<JSONObject> results = new ArrayList<>();
        for (JSONObject objectMap : list) {
            results.add(objectMap.clone());
        }
        return results;
    }
}

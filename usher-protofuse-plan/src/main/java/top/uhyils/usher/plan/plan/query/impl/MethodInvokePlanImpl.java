package top.uhyils.usher.plan.plan.query.impl;

import com.alibaba.druid.sql.ast.SQLExpr;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.helpers.MessageFormatter;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.plan.plan.query.MethodInvokePlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年08月26日 16时33分
 */
public class MethodInvokePlanImpl extends MethodInvokePlan {


    public MethodInvokePlanImpl(Map<String, String> headers, Integer index, String methodName, List<SQLExpr> arguments, String asName) {
        super(headers, index, methodName, arguments, asName);
    }

    @Override
    public NodeInvokeResult invoke(Map<String, String> headers) {
        ProtofuseSession mysqlTcpLink = ProtofuseContent.CALLER_INFO.get();
        NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(this);
        String fieldName = toFieldName();

        nodeInvokeResult.setFieldInfos(Collections.singletonList(methodEnum.makeFieldInfo(mysqlTcpLink.getNamespace(), ProtofuseContent.DEFAULT_METHOD_CALL_TABLE, ProtofuseContent.DEFAULT_METHOD_CALL_TABLE, this.index, fieldName)));
        nodeInvokeResult.setResult(methodEnum.makeResult(lastAllPlanResult, lastNodeInvokeResult, arguments, fieldName, headers, handler));
        return nodeInvokeResult;
    }

    private String toFieldName() {
        if (asName != null) {
            return asName;
        }
        String collect = arguments.stream().map(Object::toString).collect(Collectors.joining(","));
        return MessageFormatter.arrayFormat("{}({})", new Object[]{methodName, collect}).getMessage();
    }

}

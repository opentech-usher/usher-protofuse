package top.uhyils.usher.plan.plan;

import java.util.Map;

/**
 * use命令
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2023年08月29日 10时25分
 */
public abstract class UsePlan extends AbstractSqlSqlPlan {

    protected String namespace;

    protected UsePlan(String namespace, Map<String, String> headers, Map<String, Object> params) {
        super("use " + namespace, headers, params);
        this.namespace = namespace;
    }

}

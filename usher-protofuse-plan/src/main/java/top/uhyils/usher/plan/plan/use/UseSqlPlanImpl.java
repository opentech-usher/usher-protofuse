package top.uhyils.usher.plan.plan.use;

import java.util.Map;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.MysqlSession;
import top.uhyils.usher.plan.plan.UsePlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月29日 10时27分
 */
public class UseSqlPlanImpl extends UsePlan {

    public UseSqlPlanImpl(String database, Map<String, String> headers, Map<String, Object> params) {
        super(database, headers, params);
    }


    @Override
    public NodeInvokeResult invoke(Map<String, String> headers) {
        MysqlSession mysqlSession = ProtofuseContent.CALLER_INFO.get();
        mysqlSession.setDatabaseName(database);
        return new NodeInvokeResult(this);
    }
}

package top.uhyils.usher.plan.pojo;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import top.uhyils.usher.annotation.Nullable;

/**
 * sql注释部分
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月12日 09时55分
 */
public class SqlComment implements Serializable {

    /**
     * 链路追踪id
     */
    private String trace;

    /**
     * rpc链路id
     */
    private List<String> rpcIds;

    @Nullable
    public static SqlComment tryParse(String comment) {
        if (!comment.contains(".")) {
            return null;
        }
        String[] split = comment.split("\\.");
        SqlComment sqlComment = new SqlComment();
        sqlComment.setTrace(split[0]);
        sqlComment.setRpcIds(new ArrayList<>(Arrays.asList(split).subList(1, split.length)));
        return sqlComment;
    }


    public String getTrace() {
        return trace;
    }

    public void setTrace(String trace) {
        this.trace = trace;
    }

    public List<String> getRpcIds() {
        return rpcIds;
    }

    public void setRpcIds(List<String> rpcIds) {
        this.rpcIds = rpcIds;
    }
}

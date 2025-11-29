package top.uhyils.usher.plan.pojo;


import java.io.Serializable;
import java.util.List;
import top.uhyils.usher.annotation.Nullable;
import top.uhyils.usher.ustream.UStream;
import top.uhyils.usher.util.StringUtil;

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
    private Long trace;

    /**
     * rpc链路id
     */
    private List<Integer> rpcIds;

    @Nullable
    public static SqlComment tryParse(String comment) {
        if (!comment.contains(".")) {
            return null;
        }
        String[] split = comment.split("\\.");
        SqlComment sqlComment = new SqlComment();
        if (StringUtil.isDigit(split[0])) {
            sqlComment.setTrace(Long.valueOf(split[0]));
        }
        sqlComment.setRpcIds(UStream.of(split).skip(1).filter(StringUtil::isDigit).map(t -> Integer.parseInt(t)).toList());
        return sqlComment;
    }

    @Nullable
    public static SqlComment tryParse(String traceIdStr, String rpcIdStr) {
        return tryParse(traceIdStr + "." + rpcIdStr);
    }


    public Long getTrace() {
        return trace;
    }

    public void setTrace(Long trace) {
        this.trace = trace;
    }

    public List<Integer> getRpcIds() {
        return rpcIds;
    }

    public void setRpcIds(List<Integer> rpcIds) {
        this.rpcIds = rpcIds;
    }
}

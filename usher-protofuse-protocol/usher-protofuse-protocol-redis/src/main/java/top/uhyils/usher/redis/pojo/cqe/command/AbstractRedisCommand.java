package top.uhyils.usher.redis.pojo.cqe.command;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.context.TraceContext;
import top.uhyils.usher.plan.pojo.SqlComment;
import top.uhyils.usher.redis.RedisProtofuseHandler;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.content.RedisLoginInfoHelper;
import top.uhyils.usher.redis.pojo.cqe.resp.RedisRespFactory;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月24日 18时16分
 */
public abstract class AbstractRedisCommand implements SimpleRedisCommand {

    /**
     * 属性
     */
    protected AttributesRedisResp attributes;

    /**
     * 处理器
     */
    protected RedisProtofuseHandler handler;

    public AbstractRedisCommand(RedisProtofuseHandler handler, AttributesRedisResp attributes) {
        this(handler);
        this.attributes = attributes;
    }

    protected AbstractRedisCommand(RedisProtofuseHandler handler) {
        this.handler = handler;
        ProtofuseSession protofuseSession = ProtofuseContent.getCallerInfo();
        LoginUserDTO userInfo = protofuseSession.getUserDTO();
        if (userInfo != null) {
            String token = userInfo.findToken();
            RedisLoginInfoHelper.setToken(token);
            RedisLoginInfoHelper.setUser(userInfo);
        }
    }

    @Override
    public String toString() {
        return value();
    }

    /**
     * Compares this object with the specified object for order.  Returns a
     * negative integer, zero, or a positive integer as this object is less
     * than, equal to, or greater than the specified object.
     *
     * <p>The implementor must ensure <tt>sgn(x.compareTo(y)) ==
     * -sgn(y.compareTo(x))</tt> for all <tt>x</tt> and <tt>y</tt>.  (This
     * implies that <tt>x.compareTo(y)</tt> must throw an exception iff
     * <tt>y.compareTo(x)</tt> throws an exception.)
     *
     * <p>The implementor must also ensure that the relation is transitive:
     * <tt>(x.compareTo(y)&gt;0 &amp;&amp; y.compareTo(z)&gt;0)</tt> implies
     * <tt>x.compareTo(z)&gt;0</tt>.
     *
     * <p>Finally, the implementor must ensure that <tt>x.compareTo(y)==0</tt>
     * implies that <tt>sgn(x.compareTo(z)) == sgn(y.compareTo(z))</tt>, for
     * all <tt>z</tt>.
     *
     * <p>It is strongly recommended, but <i>not</i> strictly required that
     * <tt>(x.compareTo(y)==0) == (x.equals(y))</tt>.  Generally speaking, any
     * class that implements the <tt>Comparable</tt> interface and violates
     * this condition should clearly indicate this fact.  The recommended
     * language is "Note: this class has a natural ordering that is
     * inconsistent with equals."
     *
     * <p>In the foregoing description, the notation
     * <tt>sgn(</tt><i>expression</i><tt>)</tt> designates the mathematical
     * <i>signum</i> function, which is defined to return one of <tt>-1</tt>,
     * <tt>0</tt>, or <tt>1</tt> according to whether the value of
     * <i>expression</i> is negative, zero or positive.
     *
     * @param o the object to be compared.
     *
     * @return a negative integer, zero, or a positive integer as this object
     *     is less than, equal to, or greater than the specified object.
     *
     * @throws NullPointerException if the specified object is null
     * @throws ClassCastException   if the specified object's type prevents it
     *                              from being compared to this object.
     */
    @Override
    public int compareTo(SimpleRedisCommand o) {
        if (Objects.equals(this, o)) {
            return 0;
        }
        return 0;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        AbstractRedisCommand that = (AbstractRedisCommand) o;
        return Objects.equals(type(), that.type()) && Objects.equals(value(), that.value());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(type());
        result = 31 * result + Objects.hashCode(value());
        return result;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        StringBuilder sb = new StringBuilder();
        if (attributes != null) {
            sb.append(attributes.value());
        }
        sb.append(RedisContent.DELIMITER);
        sb.append(getResp().value());
        sb.append(RedisContent.DELIMITER);
        return sb.toString();
    }

    /**
     * 执行命令
     *
     * @return
     */
    @Override
    public List<SimpleRedisResp> invoke() {
        return Collections.singletonList(RedisRespFactory.createErrorResponse("暂未支持命令: " + type().getCode()));
    }

    /**
     * 获取链路追踪信息
     *
     * @return
     */
    protected Optional<SqlComment> traceInfo() {
        // 获取链路追踪相关信息
        SimpleRedisResp traceId = attributes.get(TraceContext.NORMAL_HEADER_TRACE_ID);
        SimpleRedisResp rpcIdsStr = attributes.get(TraceContext.HEADER_RPC);
        // 尝试解析SQL注释中的链路追踪信息
        return Optional.ofNullable(SqlComment.tryParse(traceId.value(), rpcIdsStr.value()));
    }

    /**
     * 执行SQL
     *
     * @param completeSql
     * @param trace
     * @param rpcIds
     *
     * @return
     */
    protected List<SimpleRedisResp> executeSql(String completeSql, Long trace, List<Integer> rpcIds) {
        // 分割多条SQL语句，并进行前置处理
        String[] split = completeSql.split(";");
        split = handler.beforeSqlInvoke(split);

        // 逐条执行SQL，并收集结果
        List<SimpleRedisResp> result = new ArrayList<>();
        for (String sql : split) {
            List<SimpleRedisResp> execute = handler.execute(sql, trace, rpcIds);
            result.addAll(execute);
            handler.afterSqlInvoke(sql, execute);
        }

        // 所有SQL执行完成后的后置处理
        handler.afterAllSqlInvoke(split, result);
        return result;
    }
}

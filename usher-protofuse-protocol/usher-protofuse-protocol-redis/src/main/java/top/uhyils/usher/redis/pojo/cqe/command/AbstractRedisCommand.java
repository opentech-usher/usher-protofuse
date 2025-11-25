package top.uhyils.usher.redis.pojo.cqe.command;


import java.util.List;
import java.util.Objects;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.content.RedisLoginInfoHelper;
import top.uhyils.usher.redis.pojo.cqe.command.impl.AttributesRedisCommand;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时16分
 */
public abstract class AbstractRedisCommand implements SimpleRedisCommand {

    private AttributesRedisCommand attributes;


    public AbstractRedisCommand(AttributesRedisCommand attributes) {
        this();
        this.attributes = attributes;
    }

    protected AbstractRedisCommand() {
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
     * 移除掩码
     *
     * @param value
     *
     * @return
     */
    protected String removeMask(String value) {
        return value.substring(type().getMask().length());
    }


    /**
     * 根据分隔符获取所有值
     *
     * @return
     */
    protected List<String> findByDelimiter(String value) {
        return UStream.of(value.split(RedisContent.DELIMITER)).toList();
    }

    /**
     * 根据分隔符获取所有值
     *
     * @return
     */
    protected String findFirstByDelimiter(String value) {

    }
}

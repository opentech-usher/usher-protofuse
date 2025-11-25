package top.uhyils.usher.redis.pojo.cqe.resp;


import java.util.Objects;
import top.uhyils.usher.redis.content.RedisContent;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时16分
 */
public abstract class AbstractRedisResp implements SimpleRedisResp {

    @Override
    public String toString() {
        return type().getMask() + value() + RedisContent.DELIMITER;
    }

    @Override
    public int compareTo(SimpleRedisResp o) {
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

        AbstractRedisResp that = (AbstractRedisResp) o;
        return Objects.equals(type(), that.type()) && Objects.equals(value(), that.value());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(type());
        result = 31 * result + Objects.hashCode(value());
        return result;
    }
}

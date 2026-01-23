package top.uhyils.usher.redis.pojo.cqe.resp;


import java.util.Collections;
import java.util.List;
import java.util.Objects;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月24日 18时16分
 */
public abstract class AbstractRedisResp implements SimpleRedisResp {

    private static byte[] FINAL_SUFFIX = new byte[]{RedisContent.FIRST_DELIMITER, RedisContent.SECOND_DELIMITER};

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

    @Override
    public byte[] toByte() {
        List<byte[]> prefix = prefix();
        List<byte[]> valueBytes = valueBytes();
        List<byte[]> suffix = suffix();
        byte[] bytes = new byte[UStream.of(prefix).mapToInt(t -> t.length).sum() + UStream.of(valueBytes).mapToInt(t -> t.length).sum() + UStream.of(suffix).mapToInt(t -> t.length).sum()];
        int index = 0;
        for (byte[] pre : prefix) {
            System.arraycopy(pre, 0, bytes, index, pre.length);
            index += pre.length;
        }
        for (byte[] valueByte : valueBytes) {
            System.arraycopy(valueByte, 0, bytes, index, valueByte.length);
            index += valueByte.length;
        }
        for (byte[] suf : suffix) {
            System.arraycopy(suf, 0, bytes, index, suf.length);
            index += suf.length;
        }
        return bytes;
    }

    /**
     * 值
     *
     * @return
     */
    protected abstract List<byte[]> valueBytes();


    /**
     * 前缀
     *
     * @return
     */
    protected List<byte[]> prefix() {
        return Collections.singletonList(new byte[]{(byte) type().getMask()});
    }

    /**
     * 后缀
     *
     * @return
     */
    protected List<byte[]> suffix() {
        return Collections.singletonList(FINAL_SUFFIX);
    }
}

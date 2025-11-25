package top.uhyils.usher.redis.enums;


import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ArraysRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.AttributesRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.BigNumberRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.BulkStringsRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.DoubleRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.ErrorRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.IntegerRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.MapRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.NullRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.SetRedisResp;
import top.uhyils.usher.redis.pojo.cqe.resp.impl.StringRedisResp;
import top.uhyils.usher.redis.util.RedisProto;
import top.uhyils.usher.util.Pair;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 17时52分
 */
public enum RedisRespTypeEnum {
    /**
     * 名称同意义
     */
    STRING('+', "简单字符串", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        byte[] string = proto.get_string();
        int finalOffset = proto.getOffset();
        return new Pair<>(new StringRedisResp(string), finalOffset);
    }),
    ERROR('-', "简单错误", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        byte[] string = proto.get_string();
        int finalOffset = proto.getOffset();
        return new Pair<>(new ErrorRedisResp(string), finalOffset);
    }),
    INTEGER(':', "整形", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        byte[] toDelimiter = proto.get_to_delimiter();
        int finalOffset = proto.getOffset();
        return new Pair<>(new IntegerRedisResp(toDelimiter), finalOffset);
    }),
    BIG_NUMBER('(', "大整形", (bytes, offset) -> {

        RedisProto proto = new RedisProto(bytes, offset);
        byte[] toDelimiter = proto.get_to_delimiter();
        int finalOffset = proto.getOffset();
        return new Pair<>(new BigNumberRedisResp(toDelimiter), finalOffset);
    }),
    BULK_STRINGS('$', "批量字符串", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        byte[] byteByFirstLength = proto.get_byte_by_first_length();
        int finalOffset = proto.getOffset();
        return new Pair<>(new BulkStringsRedisResp(byteByFirstLength), finalOffset);
    }),
    ARRAYS('*', "数组", (bytes, offset) -> {

        RedisProto proto = new RedisProto(bytes, offset);
        List<SimpleRedisResp> arrayByFirstLength = proto.get_array_by_first_length();
        int finalOffset = proto.getOffset();
        return new Pair<>(new ArraysRedisResp(arrayByFirstLength), finalOffset);
    }),
    MAP('%', "字典", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        List<SimpleRedisResp> arrayByFirstLength = proto.get_array_by_first_length();
        int finalOffset = proto.getOffset();
        return new Pair<>(new MapRedisResp(arrayByFirstLength), finalOffset);
    }),
    SET('~', "set", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        List<SimpleRedisResp> arrayByFirstLength = proto.get_array_by_first_length();
        int finalOffset = proto.getOffset();
        return new Pair<>(new SetRedisResp(arrayByFirstLength), finalOffset);
    }),
    NULL('_', "null", (bytes, offset) -> new Pair<>(new NullRedisResp(), offset + 3)),
    DOUBLE(',', "Double", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        byte[] toDelimiter = proto.get_to_delimiter();
        int finalOffset = proto.getOffset();
        return new Pair<>(new DoubleRedisResp(toDelimiter), finalOffset);
    }),
    ATTRIBUTES('|', "携带的header", (bytes, offset) -> {
        RedisProto proto = new RedisProto(bytes, offset);
        List<SimpleRedisResp> arrayByFirstLength = proto.get_array_by_first_length();
        int finalOffset = proto.getOffset();
        return new Pair<>(new AttributesRedisResp(arrayByFirstLength), finalOffset);
    }),

    ;

    /**
     * 编码
     */
    private final char mask;

    /**
     * 名称
     */
    private final String name;

    /**
     * 解析器
     */
    private final BiFunction<byte[], Integer, Pair<SimpleRedisResp, Integer>> function;

    RedisRespTypeEnum(char mask, String name, BiFunction<byte[], Integer, Pair<SimpleRedisResp, Integer>> function) {
        this.mask = mask;
        this.name = name;
        this.function = function;
    }

    /**
     * 根据code获取对应的枚举
     *
     * @param code 编码
     *
     * @return code对应的枚举, 如果没有 返回null
     */
    public static RedisRespTypeEnum findByCode(char code) {
        for (RedisRespTypeEnum value : values()) {
            if (Objects.equals(value.mask, code)) {
                return value;
            }
        }
        return null;
    }

    /**
     * 是否存在
     *
     * @param code 编码
     *
     * @return 编码对应枚举是否存在
     */
    public static boolean isExist(char code) {
        for (RedisRespTypeEnum value : values()) {
            if (Objects.equals(value.mask, code)) {
                return true;
            }
        }
        return false;
    }

    public Pair<SimpleRedisResp, Integer> parse(byte[] bytes, int offset) {
        return function.apply(bytes, offset);
    }

    public char getMask() {
        return mask;
    }

    public String getName() {
        return name;
    }
}

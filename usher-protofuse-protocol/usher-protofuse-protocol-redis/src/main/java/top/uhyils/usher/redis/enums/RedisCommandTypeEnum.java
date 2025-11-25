package top.uhyils.usher.redis.enums;


import java.util.Objects;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 17时52分
 */
public enum RedisCommandTypeEnum {
    /**
     * 名称同意义
     */
    STRING("+", "简单字符串"),
    ERROR("-", "简单错误"),
    INTEGER(":", "整形"),
    BIG_NUMBER("(", "大整形"),
    BULK_STRINGS("$", "批量字符串"),
    ARRAYS("*", "数组"),
    MAP("%", "字典"),
    SET("~", "set"),
    NULL("_", "null"),
    DOUBLE(",", "Double"),
    ATTRIBUTES("|", "携带的header"),

    ;

    /**
     * 编码
     */
    private final String mask;

    /**
     * 名称
     */
    private final String name;


    RedisCommandTypeEnum(String mask, String name) {
        this.mask = mask;
        this.name = name;
    }

    /**
     * 根据code获取对应的枚举
     *
     * @param code 编码
     *
     * @return code对应的枚举, 如果没有 返回null
     */
    public static RedisCommandTypeEnum findByCode(String code) {
        for (RedisCommandTypeEnum value : values()) {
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
    public static boolean isExist(String code) {
        for (RedisCommandTypeEnum value : values()) {
            if (Objects.equals(value.mask, code)) {
                return true;
            }
        }
        return false;
    }

    public String getMask() {
        return mask;
    }

    public String getName() {
        return name;
    }
}

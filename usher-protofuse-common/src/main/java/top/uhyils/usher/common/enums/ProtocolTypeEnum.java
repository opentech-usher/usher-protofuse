package top.uhyils.usher.common.enums;


import java.util.Objects;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月27日 11时10分
 */
public enum ProtocolTypeEnum {
    /**
     * 名称同意义
     */
    MYSQL("MYSQL", "实例"),

    ;

    /**
     * 编码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;


    ProtocolTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * 根据code获取对应的枚举
     *
     * @param code 编码
     *
     * @return code对应的枚举, 如果没有 返回null
     */
    public static ProtocolTypeEnum findByCode(String code) {
        for (ProtocolTypeEnum value : values()) {
            if (Objects.equals(value.code, code)) {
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
        for (ProtocolTypeEnum value : values()) {
            if (Objects.equals(value.code, code)) {
                return true;
            }
        }
        return false;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}

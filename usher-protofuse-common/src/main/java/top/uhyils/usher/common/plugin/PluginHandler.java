package top.uhyils.usher.common.plugin;


import top.uhyils.usher.common.enums.ProtocolTypeEnum;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月27日 11时09分
 */
public interface PluginHandler {

    /**
     * 获取协议类型,默认使用{@link ProtocolTypeEnum#code}, 如果自行扩展协议,则可以使用自定义协议名称
     *
     * @return
     */
    String protocolType();

}

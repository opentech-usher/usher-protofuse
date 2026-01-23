package top.uhyils.usher.protocol;


import java.util.HashMap;
import java.util.Map;
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * 存储协议上下文信息
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月27日 11时23分
 */
public class ProtocolContext {

    /**
     * 登录用户
     */
    private LoginUserDTO loginUserDTO;

    /**
     * ip
     */
    private String ip;

    /**
     * 其他参数
     */
    private Map<String, Object> other = new HashMap<>();

    public LoginUserDTO getLoginUserDTO() {
        return loginUserDTO;
    }

    public void setLoginUserDTO(LoginUserDTO loginUserDTO) {
        this.loginUserDTO = loginUserDTO;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Object get(String key) {
        return other.get(key);
    }

    public void put(String key, Object value) {
        other.put(key, value);
    }

    /**
     * 清空other
     */
    public void clear() {
        other.clear();
    }
}

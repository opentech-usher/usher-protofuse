package top.uhyils.usher.common.user;

import java.io.Serializable;

/**
 * 协议融合会话信息
 * <p>
 * 用于存储当前请求的会话上下文信息，包括当前数据库和用户信息
 * 通过ThreadLocal在请求处理链中传递
 * </p>
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月08日 16时51分
 */
public class ProtofuseSession implements Serializable {

    /**
     * 当前所在数据库
     */
    private String namespace;

    /**
     * 当前用户
     */
    private LoginUserDTO userDTO;

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public LoginUserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(LoginUserDTO userDTO) {
        this.userDTO = userDTO;
    }
}

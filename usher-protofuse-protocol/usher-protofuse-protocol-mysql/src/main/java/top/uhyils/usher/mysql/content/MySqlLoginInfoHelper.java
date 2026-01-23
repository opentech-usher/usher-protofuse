package top.uhyils.usher.mysql.content;

import com.alibaba.ttl.TransmittableThreadLocal;
import java.util.Optional;
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * @author uhyils 「247452312@qq.com」
 * @version 1.0
 * @date 文件创建日期 2021年08月22日 16时27分
 */
public class MySqlLoginInfoHelper {

    /**
     * mysql协议的角色id
     */
    public static final Long MYSQL_ROLE_ID = -1L;

    /**
     * 用户在rpc的header中的用户ip的key
     */
    public static final String USER_IP_RPC_KEY = "user_ip";

    private static final ThreadLocal<LoginUserDTO> USER = new TransmittableThreadLocal<>();

    private static final ThreadLocal<String> TOKEN = new TransmittableThreadLocal<>();

    private static final ThreadLocal<String> IP = new TransmittableThreadLocal<>();

    /**
     * 超级管理员的id
     */
    private static Long ADMIN_USER_ID = 0L;

    public static LoginUserDTO setUser(LoginUserDTO userDO) {
        LoginUserDTO lastUser = USER.get();
        USER.set(userDO);
        return lastUser;
    }

    public static LoginUserDTO clean() {
        LoginUserDTO userDO = USER.get();
        USER.remove();
        TOKEN.remove();
        cleanIp();
        return userDO;
    }

    public static void cleanIp() {
        IP.remove();
    }

    public static Optional<LoginUserDTO> get() {
        return Optional.ofNullable(USER.get());
    }

    public static Optional<String> getToken() {
        return Optional.ofNullable(TOKEN.get());
    }

    public static void setToken(String token) {
        TOKEN.set(token);
    }

    public static void setIp(String ip) {
        IP.set(ip);
    }

    public static LoginUserDTO doGet() {
        LoginUserDTO userDO = USER.get();
        if (userDO == null) {
            USER.set(getAdminUserDTO());
        }
        return USER.get();
    }

    /**
     * 获取默认用户
     *
     * @return
     */
    public static LoginUserDTO getAdminUserDTO() {
        LoginUserDTO user = new LoginUserDTO();
        user.setId(ADMIN_USER_ID);
        user.setUsername("admin");
        return user;
    }

    public static Optional<String> getUserIp() {
        return Optional.ofNullable(IP.get());
    }
}

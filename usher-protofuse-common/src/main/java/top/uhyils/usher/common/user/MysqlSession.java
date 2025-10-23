package top.uhyils.usher.common.user;

import java.io.Serializable;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月08日 16时51分
 */
public class MysqlSession implements Serializable {

    /**
     * 当前所在数据库
     */
    private String databaseName;

    /**
     * 当前用户
     */
    private LoginUserDTO userDTO;

    public String getDatabaseName() {
        return databaseName;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public LoginUserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(LoginUserDTO userDTO) {
        this.userDTO = userDTO;
    }
}

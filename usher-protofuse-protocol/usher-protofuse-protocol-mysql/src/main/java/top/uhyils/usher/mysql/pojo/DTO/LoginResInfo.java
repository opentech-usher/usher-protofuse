package top.uhyils.usher.mysql.pojo.DTO;


import java.io.Serializable;
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * 登录spi返回信息
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月27日 08时53分
 */
public class LoginResInfo implements Serializable {

    /**
     * 是否成功
     */
    private Boolean success;

    /**
     * 登录用户信息
     */
    private LoginUserDTO loginUserDTO;

    /**
     * 错误信息
     */
    private String errorMsg;

    private LoginResInfo() {

    }

    /**
     * 快捷创建成功请求
     */
    public static LoginResInfo buildSuccess(LoginUserDTO loginUserDTO) {
        LoginResInfo build = new LoginResInfo();
        build.setSuccess(true);
        build.setLoginUserDTO(loginUserDTO);
        return build;
    }

    /**
     * 快捷创建失败请求
     */
    public static LoginResInfo buildError(String errorMsg) {
        LoginResInfo build = new LoginResInfo();
        build.setSuccess(false);
        build.setErrorMsg(errorMsg);
        return build;
    }


    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public LoginUserDTO getLoginUserDTO() {
        return loginUserDTO;
    }

    public void setLoginUserDTO(LoginUserDTO loginUserDTO) {
        this.loginUserDTO = loginUserDTO;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }
}

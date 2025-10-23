package top.uhyils.usher.mysql.pojo.cqe;


import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.mysql.content.MySqlLoginInfoHelper;

/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 15时03分
 */
public abstract class AbstractMysqlCommand implements MysqlCommand {

    /**
     * 要处理的字节数组
     */
    protected byte[] mysqlBytes;

    protected AbstractMysqlCommand(byte[] mysqlBytes) {
        ProtofuseSession protofuseSession = ProtofuseContent.CALLER_INFO.get();
        LoginUserDTO userInfo = protofuseSession.getUserDTO();
        if (userInfo != null) {
            String token = userInfo.findToken();
            MySqlLoginInfoHelper.setToken(token);
            MySqlLoginInfoHelper.setUser(userInfo);
        }
        this.mysqlBytes = mysqlBytes;
        load();
    }

    /**
     * 加载
     */
    protected abstract void load();
}

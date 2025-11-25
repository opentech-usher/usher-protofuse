package top.uhyils.usher.mysql.pojo.cqe.impl;

import java.util.Collections;
import java.util.List;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.content.MysqlContent;
import top.uhyils.usher.mysql.enums.ClientPowerEnum;
import top.uhyils.usher.mysql.enums.MysqlCommandTypeEnum;
import top.uhyils.usher.mysql.enums.SqlTypeEnum;
import top.uhyils.usher.mysql.pojo.DTO.LoginResInfo;
import top.uhyils.usher.mysql.pojo.cqe.AbstractMysqlCommand;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ErrResponse;
import top.uhyils.usher.mysql.pojo.response.impl.OkResponse;
import top.uhyils.usher.mysql.util.MysqlProto;
import top.uhyils.usher.mysql.util.MysqlUtil;


/**
 * 客户端登录请求
 *
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 15时03分
 */
public class MysqlAuthCommand extends AbstractMysqlCommand {


    /**
     * 对接平台服务
     */
    private final MysqlProtofuseHandler service;

    /**
     * 客户端权能标志
     */
    private long abilityFlags;


    /**
     * 最大消息长度
     */
    private long maxMsgSize;

    /**
     * 字符编码
     */
    private long charset;

    /**
     * 用户名
     */
    private String username;

    /**
     * 挑战认证数据
     */
    private long challengeLength;

    /**
     * 挑战认证数据
     */
    private String challenge;

    /**
     * 数据库名称
     */
    private String dbName;

    /**
     * 序列id
     */
    private long sequenceId;

    /**
     * 插件名称 todo 未有效
     */
    private String pluginName;


    public MysqlAuthCommand(byte[] mysqlBytes, MysqlProtofuseHandler handler) {
        super(mysqlBytes);
        this.service = handler;
    }

    @Override
    public List<MysqlResponse> invoke() {
        LoginResInfo response = service.mysqlLogin(this, MysqlContent.MYSQL_TCP_INFO.get());
        if (Boolean.TRUE.equals(response.getSuccess())) {
            ProtofuseContent.getCallerInfo().setUserDTO(response.getLoginUserDTO());
            return Collections.singletonList(new OkResponse(SqlTypeEnum.NULL));
        } else {
            return Collections.singletonList(ErrResponse.build(response.getErrorMsg()));
        }
    }

    @Override
    public MysqlCommandTypeEnum type() {
        return null;
    }

    public long getAbilityFlags() {
        return abilityFlags;
    }

    public void setAbilityFlags(long abilityFlags) {
        this.abilityFlags = abilityFlags;
    }

    public long getMaxMsgSize() {
        return maxMsgSize;
    }

    public void setMaxMsgSize(long maxMsgSize) {
        this.maxMsgSize = maxMsgSize;
    }

    public long getCharset() {
        return charset;
    }

    public void setCharset(long charset) {
        this.charset = charset;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getChallengeLength() {
        return challengeLength;
    }

    public void setChallengeLength(long challengeLength) {
        this.challengeLength = challengeLength;
    }

    public String getChallenge() {
        return challenge;
    }

    public void setChallenge(String challenge) {
        this.challenge = challenge;
    }

    public String getDbName() {
        return dbName;
    }

    public void setDbName(String dbName) {
        this.dbName = dbName;
    }

    public long getSequenceId() {
        return sequenceId;
    }

    public void setSequenceId(long sequenceId) {
        this.sequenceId = sequenceId;
    }

    public String getPluginName() {
        return pluginName;
    }

    public void setPluginName(String pluginName) {
        this.pluginName = pluginName;
    }

    @Override
    protected void load() {
        MysqlProto mysqlProto = new MysqlProto(mysqlBytes, 3);
        this.sequenceId = mysqlProto.getFixedInt(1);
        this.abilityFlags = mysqlProto.getFixedInt(4);
        this.maxMsgSize = mysqlProto.getFixedInt(4);
        this.charset = mysqlProto.getFixedInt(1);
        // 32位填充值
        mysqlProto.get_filler(23);
        if (!mysqlProto.has_remaining_data()) {
            throw new RuntimeException("暂不支持mysql的SSL连接,请在连接串后添加<useSSL=false>");
        }
        this.username = mysqlProto.get_null_str();

        this.challengeLength = mysqlProto.get_lenenc_int();
        this.challenge = mysqlProto.get_fixed_str(this.challengeLength, true);

        if (MysqlUtil.hasAbility(this.abilityFlags, ClientPowerEnum.CLIENT_CONNECT_WITH_DB.getCode())) {
            this.dbName = mysqlProto.get_null_str();
            if (StringUtil.isNotEmpty(dbName)) {
                ProtofuseSession value = ProtofuseContent.getCallerInfo();
                value.setNamespace(dbName);
            }
        }

        if (MysqlUtil.hasAbility(this.abilityFlags, ClientPowerEnum.CLIENT_SECURE_CONNECTION.getCode())) {
            this.pluginName = mysqlProto.get_null_str();
        }
    }
}

package top.uhyils.usher.plan.assembler;

import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.plan.pojo.IUserPrivilegesInfo;
import top.uhyils.usher.plan.pojo.MUserInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月10日 16时32分
 */
public class CompanyAssembler {

    public static MUserInfo toMUser(LoginUserDTO user) {

        MUserInfo mUserInfo = new MUserInfo();
        mUserInfo.setHost("%");
        mUserInfo.setUser(user.getUsername());
        mUserInfo.setSelectPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setInsertPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setUpdatePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setDeletePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setCreatePriv(ProtofuseContent.SQL_NO);
        mUserInfo.setDropPiv(ProtofuseContent.SQL_NO);
        mUserInfo.setReloadPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setShutdownPriv(ProtofuseContent.SQL_NO);
        mUserInfo.setProcessPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setFilePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setGrantPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setReferencesPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setIndexPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setAlterPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setShowDbPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setSuperPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setCreateTmpTablePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setLockTablesPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setExecutePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setReplSlavePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setReplClientPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setCreateViewPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setShowViewPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setCreateRoutinePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setAlterRoutinePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setCreateUserPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setEventPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setTriggerPriv(ProtofuseContent.SQL_YES);
        mUserInfo.setCreateTablespacePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setSslType(null);
        mUserInfo.setSslCipher(null);
        mUserInfo.setX509Issuer(null);
        mUserInfo.setX509Subject(null);
        mUserInfo.setMaxQuestions(0);
        mUserInfo.setMaxUpdates(0);
        mUserInfo.setMaxConnections(0);
        mUserInfo.setMaxUserConnections(0);
        mUserInfo.setPlugin(null);
        mUserInfo.setAuthenticationString(user.getUsername());
        mUserInfo.setPasswordExpired(ProtofuseContent.SQL_NO);
        mUserInfo.setPasswordLastChanged(null);
        mUserInfo.setPasswordLifetime(null);
        mUserInfo.setAccountLocked(ProtofuseContent.SQL_NO);
        mUserInfo.setCreateRolePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setDropRolePriv(ProtofuseContent.SQL_YES);
        mUserInfo.setPasswordReuseHistory(null);
        mUserInfo.setPasswordReuseTime(null);
        mUserInfo.setPasswordRequireCurrent(null);
        mUserInfo.setUserAttributes(null);
        return mUserInfo;
    }

    public static IUserPrivilegesInfo toIUserPrivileges(LoginUserDTO user) {
        IUserPrivilegesInfo iUserPrivilegesInfo = new IUserPrivilegesInfo();
        iUserPrivilegesInfo.setGrantee(user.getUsername() + "@%");
        iUserPrivilegesInfo.setTableCatalog(ProtofuseContent.CATALOG_NAME);
        iUserPrivilegesInfo.setPrivilegeType("SELECT");
        iUserPrivilegesInfo.setIsGrantable(ProtofuseContent.SQL_NO);
        return iUserPrivilegesInfo;
    }

}

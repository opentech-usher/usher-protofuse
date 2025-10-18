package top.uhyils.usher.plan.pojo.sys;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.assembler.CompanyAssembler;
import top.uhyils.usher.plan.pojo.IUserPrivilegesInfo;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月23日 13时51分
 */
public class IUserPrivileges extends AbstractSysTable {


    public IUserPrivileges(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        /*数据从company里取,*/
        List<LoginUserDTO> users = handler.queryUser();

        List<IUserPrivilegesInfo> userInfos = new ArrayList<>();
        for (LoginUserDTO user : users) {
            IUserPrivilegesInfo mUserInfo = CompanyAssembler.toIUserPrivileges(user);
            userInfos.add(mUserInfo);
        }

        fieldInfos.add(new FieldInfo("information_schema", "user_privileges", "user_privileges", "GRANTEE", "GRANTEE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "user_privileges", "user_privileges", "TABLE_CATALOG", "TABLE_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "user_privileges", "user_privileges", "PRIVILEGE_TYPE", "PRIVILEGE_TYPE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "user_privileges", "user_privileges", "IS_GRANTABLE", "IS_GRANTABLE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        JSONArray objects = JSON.parseArray(JSON.toJSONString(userInfos));
        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 0; i < objects.size(); i++) {
            JSONObject jsonObject = objects.getJSONObject(i);
            result.add(jsonObject);
        }

        return NodeInvokeResult.build(fieldInfos, result, null);
    }
}

package top.uhyils.usher.plan.pojo.sys;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.enums.FieldTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.pojo.ISchemaPrivilegesInfo;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月23日 13时51分
 */
public class ISchemaPrivileges extends AbstractSysTable {

    public ISchemaPrivileges(PlanHandler handler, Map<String, Object> params) {
        super(handler, params);
    }

    public ISchemaPrivilegesInfo toISchemaPrivilegesInfo(TableDTO callNodeDTO) {
        ISchemaPrivilegesInfo iSchemaPrivilegesInfo = new ISchemaPrivilegesInfo();
        iSchemaPrivilegesInfo.setGrantee(callNodeDTO.getDatabase() + "@%");
        iSchemaPrivilegesInfo.setTableCatalog(ProtofuseContent.CATALOG_NAME);
        iSchemaPrivilegesInfo.setPrivilegeType("SELECT");
        iSchemaPrivilegesInfo.setIsGrantable(ProtofuseContent.SQL_NO);
        iSchemaPrivilegesInfo.setTableSchema(callNodeDTO.getDatabase());
        return iSchemaPrivilegesInfo;
    }

    @Override
    protected NodeInvokeResult doGetResultNoParams() {
        List<FieldInfo> fieldInfos = new ArrayList<>();
        /*数据从company里取,*/
        List<TableDTO> callNodeDTOS = handler.queryTable();

        List<ISchemaPrivilegesInfo> userInfos = new ArrayList<>();
        for (TableDTO user : callNodeDTOS) {
            ISchemaPrivilegesInfo mUserInfo = toISchemaPrivilegesInfo(user);
            userInfos.add(mUserInfo);
        }

        fieldInfos.add(new FieldInfo("information_schema", "schema_privileges", "schema_privileges", "GRANTEE", "GRANTEE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "schema_privileges", "schema_privileges", "TABLE_CATALOG", "TABLE_CATALOG", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "schema_privileges", "schema_privileges", "TABLE_SCHEMA", "TABLE_SCHEMA", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "schema_privileges", "schema_privileges", "PRIVILEGE_TYPE", "PRIVILEGE_TYPE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        fieldInfos.add(new FieldInfo("information_schema", "schema_privileges", "schema_privileges", "IS_GRANTABLE", "IS_GRANTABLE", 0, 1, FieldTypeEnum.FIELD_TYPE_VARCHAR, (short) 0, (byte) 0));
        JSONArray objects = JSON.parseArray(JSON.toJSONString(userInfos));
        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 0; i < objects.size(); i++) {
            JSONObject jsonObject = objects.getJSONObject(i);
            result.add(jsonObject);
        }

        return NodeInvokeResult.build(fieldInfos, result, null);
    }

}

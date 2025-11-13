package top.uhyils.usher.http;


import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.user.LoginUserDTO;
import top.uhyils.usher.node.pojo.CallInfo;
import top.uhyils.usher.node.pojo.NodeModuleInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 15时26分
 */
public class TestHttpProtofuseHandler extends AbstractHttpProtofuseHandler {


    private List<ModuleDTO> moduleDTOS;


    {

        moduleDTOS = new ArrayList<>();
        ModuleDTO e = new ModuleDTO();
        e.setUserId(1L);
        e.setNodeId(1L);
        e.setNamespace("db1");
        e.setModule("tb1");
        moduleDTOS.add(e);

        e = new ModuleDTO();
        e.setUserId(1L);
        e.setNodeId(1L);
        e.setNamespace("db1");
        e.setModule("tb2");
        moduleDTOS.add(e);

        e = new ModuleDTO();
        e.setUserId(1L);
        e.setNodeId(1L);
        e.setNamespace("db2");
        e.setModule("tb21");
        moduleDTOS.add(e);
    }

    /**
     * 检查是否在白名单中
     *
     * @param namespace 请求命名空间
     * @param module    请求模块
     * @param method    请求方法
     *
     * @return
     */
    @Override
    public boolean isWhitelistPath(String namespace, String module, HttpMethod method) {
        return false;
    }


    @Override
    protected LoginUserDTO authenticateUser(String username, String password, String clientIp) {

        LoginUserDTO userInfo = new LoginUserDTO();
        userInfo.setNickName(username);
        userInfo.setMail("");
        userInfo.setPhone("");
        userInfo.setHeadPortrait("");
        userInfo.setRoleId(1L);
        userInfo.setStatus(1);
        userInfo.setToken("");
        userInfo.setUserType("");
        userInfo.setIp(clientIp);

        userInfo.setId(1L);
        userInfo.setUsername(username);

        return userInfo;
    }

    /**
     * 验证token是否正确
     *
     * @param token
     * @param clientIp
     *
     * @return
     */
    @Override
    protected LoginUserDTO validateToken(String token, String clientIp) {

        LoginUserDTO userInfo = new LoginUserDTO();
        userInfo.setNickName("admin");
        userInfo.setMail("");
        userInfo.setPhone("");
        userInfo.setHeadPortrait("");
        userInfo.setRoleId(1L);
        userInfo.setStatus(1);
        userInfo.setToken("");
        userInfo.setUserType("");
        userInfo.setIp(clientIp);

        userInfo.setId(1L);
        userInfo.setUsername("admin");

        return userInfo;
    }

    /**
     * 构建成功返回
     *
     * @param fieldInfos 返回字段
     * @param results    返回结果
     *
     * @return
     */
    @Override
    protected FullHttpResponse buildSuccessResponse(List<FieldInfo> fieldInfos, List<JSONObject> results) {
        // 创建结果数组
        JSONArray resultArray = new JSONArray();

        // 遍历每行结果
        for (JSONObject result : results) {
            JSONObject rowObject = new JSONObject();
            // 根据字段信息构建行对象
            for (FieldInfo fieldInfo : fieldInfos) {
                String fieldName = fieldInfo.getFieldName();
                Object value = result.get(fieldName);
                rowObject.put(fieldName, value);
            }
            resultArray.add(rowObject);
        }

        // 转换为JSON字符串
        String jsonResponse = resultArray.toJSONString();
        ByteBuf content = Unpooled.copiedBuffer(jsonResponse, StandardCharsets.UTF_8);

        // 构建HTTP响应
        FullHttpResponse response = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.OK, content);
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, "application/json; charset=UTF-8");
        response.headers().set(HttpHeaderNames.CONTENT_LENGTH, content.readableBytes());

        return response;
    }

    /**
     * 根据数据库和表名获取节点构建信息
     *
     * @param namespace
     * @param module
     * @param typeEnum
     *
     * @return
     */
    @Override
    protected NodeModuleInfo findInfo(String namespace, String module, InvokeTypeEnum typeEnum) {
        NodeModuleInfo tableInfo = new NodeModuleInfo();
        tableInfo.setNodeId(1L);
        tableInfo.setNamespace(namespace);
        tableInfo.setModule(module);
        CallInfo callInfo = new CallInfo();
        Map<InvokeTypeEnum, JSONObject> params = new HashMap<>();
        JSONObject value = new JSONObject();
        value.put("url", "http://www.baidu.com");
        value.put("method", "GET");

        params.put(InvokeTypeEnum.QUERY, value);
        callInfo.setParams(params);
        callInfo.setSupportSqlTypes(Collections.singletonList(InvokeTypeEnum.QUERY));
        tableInfo.setCallInfo(callInfo);
        tableInfo.setType("HTTP");
        return tableInfo;
    }
}

package top.uhyils.usher.node.pojo.call;

import cn.hutool.core.lang.Pair;
import cn.hutool.http.Method;
import com.alibaba.fastjson2.JSONObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import top.uhyils.usher.common.enums.InvokeTypeEnum;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.node.exception.CallNodeException;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.CallInfo;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.util.HttpUtil;
import top.uhyils.usher.util.LogUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月10日 09时01分
 */
public class HttpLeafCallNode extends AbstractLeafCallNode {

    private static final String URL_KEY = "url";

    private static final String METHOD_KEY = "method";

    private static final String PARAMS_KEY = "params";

    private static final String HEADER_KEY = "headers";

    private Map<String, Object> defaultParams;

    private Map<String, String> defaultHeaders;

    private String url;

    private Method method;

    public HttpLeafCallNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo, AbstractNodeHandler nodeHandler) {
        super(myInvokeCommand, nodeModuleInfo, nodeHandler);
        init(myInvokeCommand);
    }

    @Override
    public Pair<List<FieldInfo>, List<JSONObject>> call(Map<String, String> header, JSONObject params, Long traceId, List<Integer> rpcIds) {

        // header来源有三处 1. 默认 2. 请求的header 3. 传入的header
        Map<String, String> sendHeaders = new HashMap<>(defaultHeaders);
        sendHeaders.putAll(header);
        String paramHeader = params.getString(HEADER_KEY);
        if (StringUtil.isNotEmpty(paramHeader)) {
            JSONObject headerJSONObject = JSONObject.parseObject(paramHeader);
            for (Entry<String, Object> entry : headerJSONObject.entrySet()) {
                sendHeaders.put(entry.getKey(), entry.getValue().toString());
            }
        }

        // params来源有两处 1.默认 2.传入的params
        Map<String, Object> sendParams = new HashMap<>(defaultParams);
        String string = params.getString(PARAMS_KEY);
        if (StringUtil.isNotEmpty(string)) {
            if (!StringUtil.isJson(string)) {
                LogUtil.info("发送http请求, method:{}, url:{}", method, url);
                String send = HttpUtil.send(method, url, header, string);
                return dealStrResult(send);
            }
            sendParams.putAll(JSONObject.parseObject(string));
        }
        LogUtil.info("发送http请求, method:{}, url:{}", method, url);
        String send = HttpUtil.send(method, url, sendHeaders, sendParams);
        return dealStrResult(send);
    }


    /**
     * 初始化构建当前类,主要是获取url和method
     */
    private void init(SqlInvokeCommand myInvokeCommand) {
        CallInfo callInfo = nodeModuleInfo.getCallInfo();
        InvokeTypeEnum type = myInvokeCommand.getType();
        if (!callInfo.getSupportSqlTypes().contains(type)) {
            throw new CallNodeException("http根节点未设置指定调用方式:{}", type.getCode());
        }
        JSONObject jsonObject = callInfo.getParams().get(type);
        this.defaultParams = (Map<String, Object>) jsonObject.getOrDefault(PARAMS_KEY, new HashMap<>());
        this.defaultHeaders = (Map<String, String>) jsonObject.getOrDefault(HEADER_KEY, new HashMap<>());
        this.url = jsonObject.getString(URL_KEY);
        switch (jsonObject.getString(METHOD_KEY)) {
            case "GET":
                method = Method.GET;
                break;
            case "POST":
                method = Method.POST;
                break;
            case "DELETE":
                method = Method.DELETE;
                break;
            case "PUT":
                method = Method.PUT;
                break;
            case "PATCH":
                method = Method.PATCH;
                break;
            default:
                throw new CallNodeException("不支持的方法");
        }
    }
}

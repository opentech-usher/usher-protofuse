package top.uhyils.usher.node.pojo.call;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.util.ArrayList;
import java.util.List;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.common.util.FieldUtil;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;

/**
 * 叶子节点,承担着对实际业务发布的正常业务进行调用的功能,可以分别对不同种类的服务进行调用, 包括但不限于 http,mysql,mq,rpc
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年01月08日 16时34分
 */
public abstract class AbstractLeafCallNode extends AbstractCallNode {


    public AbstractLeafCallNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo, AbstractNodeHandler nodeHandler) {
        super(myInvokeCommand, nodeModuleInfo, nodeHandler);
    }

    protected Pair<List<FieldInfo>, List<JSONObject>> dealStrResult(String send) {
        List<JSONObject> result;
        if (StringUtil.isJson(send)) {
            if (StringUtil.isJsonObject(send)) {
                result = new ArrayList<>();
                result.add(JSONObject.parseObject(send));
            } else {
                JSONArray objects = JSONArray.parseArray(send);
                result = new ArrayList<>();
                for (int i = 0; i < objects.size(); i++) {
                    JSONObject jsonObject = objects.getJSONObject(i);
                    result.add(jsonObject);
                }

            }
        } else {
            result = new ArrayList<>();
            JSONObject resultItem = new JSONObject();
            resultItem.put(ProtofuseContent.DEFAULT_RESULT_NAME, send);
            result.add(resultItem);
        }
        List<FieldInfo> fieldInfos = FieldUtil.makeFieldInfo(nodeModuleInfo.getNamespace(), StringUtil.isNotEmpty(myInvokeCommand.getAlias()) ? myInvokeCommand.getAlias() : nodeModuleInfo.getModule(), nodeModuleInfo.getModule(), 0, result);

        return new Pair<>(fieldInfos, result);
    }
}

package top.uhyils.usher.node.pojo.call;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.node.pojo.NodeModuleInfo;

/**
 * 执行节点
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月08日 16时26分
 */
public interface CallNode {


    /**
     * 节点执行
     *
     * @param header 请求头,按需使用
     * @param params 请求体
     */
    Pair<List<FieldInfo>, List<JSONObject>> call(Map<String, String> header, JSONObject params, String traceId, List<String> rpcIds);

    /**
     * 节点执行
     *
     * @param params 请求体
     */
    default Pair<List<FieldInfo>, List<JSONObject>> call(JSONObject params, String traceId, List<String> rpcIds) {
        return call(new HashMap<>(16), params, traceId, rpcIds);
    }


    /**
     * 将节点信息转换为数据库信息
     *
     * @return
     */
    NamespaceInfo changeToNamespaceInfo();

    /**
     * 将节点信息转换为数据库信息
     *
     * @return
     */
    NodeModuleInfo changeToModuleInfo();
}

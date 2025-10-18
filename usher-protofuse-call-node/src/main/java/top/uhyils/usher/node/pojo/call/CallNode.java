package top.uhyils.usher.node.pojo.call;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.node.pojo.NodeTableInfo;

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
    Pair<List<FieldInfo>, List<Map<String, Object>>> call(Map<String, String> header, JSONObject params);

    /**
     * 节点执行
     *
     * @param params 请求体
     */
    default Pair<List<FieldInfo>, List<Map<String, Object>>> call(JSONObject params) {
        return call(new HashMap<>(16), params);
    }


    /**
     * 将节点信息转换为数据库信息
     *
     * @return
     */
    DatabaseInfo changeToDatabaseInfo();

    /**
     * 将节点信息转换为数据库信息
     *
     * @return
     */
    NodeTableInfo changeToTableInfo();
}

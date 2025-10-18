package top.uhyils.usher.node.pojo;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.node.pojo.call.HttpLeafCallNode;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月10日 09时44分
 */
public class NodeFactory {

    private static final Logger logger = LoggerFactory.getLogger(NodeFactory.class);

    private static Map<String, BiFunction<SqlInvokeCommand, NodeTableInfo, CallNode>> NODE_BUILD_MAP = new HashMap<>();

    static {
        NODE_BUILD_MAP.put("HTTP", HttpLeafCallNode::new);
    }

    /**
     * 根据提前设置好的方式进行一个构的建
     *
     * @param invokeCommand
     * @param nodeTableInfo
     *
     * @return
     */
    public static CallNode makeNode(SqlInvokeCommand invokeCommand, NodeTableInfo nodeTableInfo) {
        if (!NODE_BUILD_MAP.containsKey(nodeTableInfo.getType())) {
            throw new RuntimeException("不支持的节点类型:" + nodeTableInfo.getType());
        }
        return NODE_BUILD_MAP.get(nodeTableInfo.getType()).apply(invokeCommand, nodeTableInfo);
    }

    /**
     * 根据提前设置好的方式进行一个构的建
     *
     * @param nodeTableInfo
     *
     * @return
     */
    public static CallNode makeNode(NodeTableInfo nodeTableInfo) {
        return makeNode(null, nodeTableInfo);
    }

    /**
     * 添加支持的构建方式,如果已经有,则覆盖之前的构建方式
     *
     * @param type  支持根类型
     * @param build 构建方式
     */
    public static void addSupportType(String type, BiFunction<SqlInvokeCommand, NodeTableInfo, CallNode> build) {
        if (NODE_BUILD_MAP.containsKey(type)) {
            logger.warn("类型:{} 节点已支持,正在覆盖节点构建方式!", type);
        }
        NODE_BUILD_MAP.put(type, build);
    }

}

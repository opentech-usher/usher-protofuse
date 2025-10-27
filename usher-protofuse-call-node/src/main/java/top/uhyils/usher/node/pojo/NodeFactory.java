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

    /**
     * 节点构建器映射表
     * 用于根据节点类型动态构建对应的CallNode实例
     * Key: 节点类型字符串(如"HTTP")
     * Value: 节点构建函数，接收SqlInvokeCommand和NodeModuleInfo参数，返回CallNode实例
     */
    private static Map<String, BiFunction<SqlInvokeCommand, NodeModuleInfo, CallNode>> NODE_BUILD_MAP = new HashMap<>();

    static {
        NODE_BUILD_MAP.put("HTTP", HttpLeafCallNode::new);
    }

    /**
     * 根据提前设置好的方式进行一个构的建
     *
     * @param invokeCommand
     * @param nodeModuleInfo
     *
     * @return
     */
    public static CallNode makeNode(SqlInvokeCommand invokeCommand, NodeModuleInfo nodeModuleInfo) {
        if (!NODE_BUILD_MAP.containsKey(nodeModuleInfo.getType())) {
            throw new RuntimeException("不支持的节点类型:" + nodeModuleInfo.getType());
        }
        return NODE_BUILD_MAP.get(nodeModuleInfo.getType()).apply(invokeCommand, nodeModuleInfo);
    }

    /**
     * 根据提前设置好的方式进行一个构的建
     *
     * @param nodeModuleInfo
     *
     * @return
     */
    public static CallNode makeNode(NodeModuleInfo nodeModuleInfo) {
        return makeNode(null, nodeModuleInfo);
    }

    /**
     * 添加支持的构建方式,如果已经有,则覆盖之前的构建方式
     *
     * @param type  支持根类型
     * @param build 构建方式
     */
    public static void addSupportType(String type, BiFunction<SqlInvokeCommand, NodeModuleInfo, CallNode> build) {
        if (NODE_BUILD_MAP.containsKey(type)) {
            logger.warn("类型:{} 节点已支持,正在覆盖节点构建方式!", type);
        }
        NODE_BUILD_MAP.put(type, build);
    }

}

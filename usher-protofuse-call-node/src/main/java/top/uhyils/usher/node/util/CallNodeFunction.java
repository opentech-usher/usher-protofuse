package top.uhyils.usher.node.util;


import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.pojo.call.CallNode;

/**
 * 节点调用方法
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月13日 14时27分
 */
@FunctionalInterface
public interface CallNodeFunction<T extends CallNode> {

    /**
     * 生成CallNode
     *
     * @param myInvokeCommand
     * @param nodeModuleInfo
     * @param nodeHandler
     *
     * @return
     */
    T createNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo, AbstractNodeHandler nodeHandler);


}

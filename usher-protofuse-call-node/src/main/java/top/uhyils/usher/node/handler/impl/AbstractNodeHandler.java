package top.uhyils.usher.node.handler.impl;


import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.handler.NodeHandler;
import top.uhyils.usher.node.pojo.NodeFactory;
import top.uhyils.usher.node.pojo.call.CallNode;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年01月10日 08时53分
 */
public abstract class AbstractNodeHandler implements NodeHandler {

    @Override
    public CallNode makeNode(SqlInvokeCommand build) {
        return NodeFactory.makeNode(build, this);
    }

}

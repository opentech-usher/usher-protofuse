package top.uhyils.usher.node.handler;


import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.pojo.call.CallNode;

/**
 * mysql这一层需要的service
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年08月16日 17时19分
 */
public interface NodeHandler {


    /**
     * 根据命令创建节点
     *
     * @param build
     *
     * @return
     */
    CallNode makeNode(SqlInvokeCommand build);


    /**
     * 获取节点信息
     *
     * @param build
     *
     * @return
     */
    NodeModuleInfo findInfo(SqlInvokeCommand build);
}

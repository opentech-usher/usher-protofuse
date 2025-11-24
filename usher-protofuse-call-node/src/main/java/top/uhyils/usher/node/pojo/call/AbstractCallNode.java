package top.uhyils.usher.node.pojo.call;


import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月10日 13时48分
 */
public abstract class AbstractCallNode implements CallNode {

    /**
     * 节点信息
     */
    protected NodeModuleInfo nodeModuleInfo;

    /**
     * 节点处理器
     */
    protected AbstractNodeHandler nodeHandler;

    /**
     * 当前节点的调用命令
     */
    protected SqlInvokeCommand myInvokeCommand;

    public AbstractCallNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo, AbstractNodeHandler nodeHandler) {
        this.nodeHandler = nodeHandler;
        this.myInvokeCommand = myInvokeCommand;
        this.nodeModuleInfo = nodeModuleInfo;
    }

    /**
     * 获取当前节点的数据库名
     */
    public String namespace() {
        return nodeModuleInfo.getNamespace();
    }

    /**
     * 获取当前节点的表名
     */
    public String module() {
        return nodeModuleInfo.getModule();
    }

    /**
     * 转换为数据库格式
     *
     * @return
     */
    @Override
    public NamespaceInfo changeToNamespaceInfo() {
        NamespaceInfo namespaceInfo = new NamespaceInfo();
        namespaceInfo.setCatalogName(ProtofuseContent.CATALOG_NAME);
        namespaceInfo.setSchemaName(namespace());
        namespaceInfo.setDefaultCharacterSetName(ProtofuseContent.DEFAULT_CHARACTER_SET_NAME);
        namespaceInfo.setDefaultCollationName(ProtofuseContent.DEFAULT_COLLATION_NAME);
        namespaceInfo.setSqlPath(null);
        namespaceInfo.setDefaultEncryption("NO");
        return namespaceInfo;
    }

    @Override
    public NodeModuleInfo changeToModuleInfo() {
        return nodeModuleInfo;
    }
}

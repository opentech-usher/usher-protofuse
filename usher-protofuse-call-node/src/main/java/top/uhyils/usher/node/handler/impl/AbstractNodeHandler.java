package top.uhyils.usher.node.handler.impl;


import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.handler.NodeHandler;
import top.uhyils.usher.node.pojo.NodeFactory;
import top.uhyils.usher.node.pojo.NodeTableInfo;
import top.uhyils.usher.node.pojo.call.CallNode;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月10日 08时53分
 */
public abstract class AbstractNodeHandler implements NodeHandler {

    @Override
    public CallNode makeNode(SqlInvokeCommand build) {
        NodeTableInfo nodeTableInfo = findInfo(build);
        return NodeFactory.makeNode(build, nodeTableInfo);
    }

    @Override
    public NodeTableInfo findInfo(SqlInvokeCommand build) {
        String database = build.getDatabase();
        String table = build.getTable();
        return findByDatabaseAndTable(database, table);
    }

    /**
     * 根据数据库和表名获取表信息
     *
     * @param database
     * @param table
     *
     * @return
     */
    protected abstract NodeTableInfo findByDatabaseAndTable(String database, String table);

}

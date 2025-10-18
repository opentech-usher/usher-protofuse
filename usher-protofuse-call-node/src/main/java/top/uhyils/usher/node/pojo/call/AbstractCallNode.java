package top.uhyils.usher.node.pojo.call;


import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.node.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.pojo.TableInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月10日 13时48分
 */
public abstract class AbstractCallNode implements CallNode {

    protected TableInfo tableInfo;

    protected SqlInvokeCommand myInvokeCommand;

    public AbstractCallNode(SqlInvokeCommand myInvokeCommand, TableInfo tableInfo) {
        this.tableInfo = tableInfo;
        this.myInvokeCommand = myInvokeCommand;
    }

    /**
     * 获取当前节点的数据库名
     */
    public String database() {
        return tableInfo.getDatabaseName();
    }

    /**
     * 获取当前节点的表名
     */
    public String tableName() {
        return tableInfo.getTableName();
    }

    /**
     * 转换为数据库格式
     *
     * @return
     */
    @Override
    public DatabaseInfo changeToDatabaseInfo() {
        DatabaseInfo databaseInfo = new DatabaseInfo();
        databaseInfo.setCatalogName(ProtofuseContent.CATALOG_NAME);
        databaseInfo.setSchemaName(database());
        databaseInfo.setDefaultCharacterSetName(ProtofuseContent.DEFAULT_CHARACTER_SET_NAME);
        databaseInfo.setDefaultCollationName(ProtofuseContent.DEFAULT_COLLATION_NAME);
        databaseInfo.setSqlPath(null);
        databaseInfo.setDefaultEncryption("NO");
        return databaseInfo;
    }

    @Override
    public TableInfo changeToTableInfo() {
        return tableInfo;
    }
}

package top.uhyils.usher.plan.enums;

import java.util.Map;
import java.util.function.BiFunction;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.plan.PlanHandler;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.pojo.sys.ICollatinos;
import top.uhyils.usher.plan.pojo.sys.IColumnPrivileges;
import top.uhyils.usher.plan.pojo.sys.IColumns;
import top.uhyils.usher.plan.pojo.sys.IEngines;
import top.uhyils.usher.plan.pojo.sys.IEvents;
import top.uhyils.usher.plan.pojo.sys.IKeyColumnUsage;
import top.uhyils.usher.plan.pojo.sys.IParameters;
import top.uhyils.usher.plan.pojo.sys.IPartitions;
import top.uhyils.usher.plan.pojo.sys.IProfiling;
import top.uhyils.usher.plan.pojo.sys.IRoutines;
import top.uhyils.usher.plan.pojo.sys.ISchemaPrivileges;
import top.uhyils.usher.plan.pojo.sys.ISchemata;
import top.uhyils.usher.plan.pojo.sys.IStatistics;
import top.uhyils.usher.plan.pojo.sys.ITableConstraints;
import top.uhyils.usher.plan.pojo.sys.ITablePrivileges;
import top.uhyils.usher.plan.pojo.sys.ITables;
import top.uhyils.usher.plan.pojo.sys.ITriggers;
import top.uhyils.usher.plan.pojo.sys.IUserPrivileges;
import top.uhyils.usher.plan.pojo.sys.IView;
import top.uhyils.usher.plan.pojo.sys.MDual;
import top.uhyils.usher.plan.pojo.sys.MProc;
import top.uhyils.usher.plan.pojo.sys.MProcsPriv;
import top.uhyils.usher.plan.pojo.sys.MUser;
import top.uhyils.usher.plan.pojo.sys.PGlobalVariables;
import top.uhyils.usher.plan.pojo.sys.SysTable;

/**
 * 系统表枚举
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年09月01日 13时46分
 */
public enum SysTableEnum {
    /**
     * 库表元数据存储表
     */
    INFORMATION_SCHEMA_SCHEMATA("information_schema", "schemata", ISchemata::new),
    /**
     * 表元数据存储
     */
    INFORMATION_SCHEMA_TABLES("information_schema", "tables", ITables::new),
    /**
     * 列信息
     */
    INFORMATION_SCHEMA_COLUMNS("information_schema", "columns", IColumns::new),
    /**
     * 视图信息
     */
    INFORMATION_SCHEMA_PARAMETERS("information_schema", "parameters", IParameters::new),
    /**
     * 存储子程序（存储程序和函数）的信息
     */
    INFORMATION_SCHEMA_ROUTINES("information_schema", "routines", IRoutines::new),
    /**
     * 存储引擎相关的信息
     */
    INFORMATION_SCHEMA_ENGINES("information_schema", "engines", IEngines::new),
    /**
     * 视图相关的信息
     */
    INFORMATION_SCHEMA_VIEW("information_schema", "views", IView::new),
    /**
     * 可以用来分析每一条SQL在它执行的各个阶段的用时
     */
    INFORMATION_SCHEMA_PROFILING("information_schema", "profiling", IProfiling::new),
    /**
     * 排序规则
     */
    INFORMATION_SCHEMA_COLLATIONS("information_schema", "collations", ICollatinos::new),
    /**
     * 用户表另一个显示
     */
    INFORMATION_SCHEMA_USER_PRIVILEGES("information_schema", "user_privileges", IUserPrivileges::new),
    /**
     * 存储索引信息
     */
    INFORMATION_SCHEMA_STATICS("information_schema", "statistics", IStatistics::new),
    /**
     * 元数据表，用于存储关于表的键列信息，包括主键、唯一键以及外键的详细信息
     */
    INFORMATION_SCHEMA_KEY_COLUMN_USAGE("information_schema", "key_column_usage", IKeyColumnUsage::new),
    /**
     * 系统视图，用于存储分区表的相关信息。该视图从V1.4版本开始引入，提供了关于分区表的详细数据，包括表名、分区名、分区类型、分区表达式等信息‌
     */
    INFORMATION_SCHEMA_PARTITIONS("information_schema", "partitions", IPartitions::new),
    /**
     * 存储约束
     */
    INFORMATION_SCHEMA_TABLE_CONSTRAINTS("information_schema", "table_constraints", ITableConstraints::new),
    /**
     * 存储约束
     */
    INFORMATION_SCHEMA_TRIGGERS("information_schema", "triggers", ITriggers::new),
    /**
     * 系统视图，用于记录所有事件（Event）的信息。该视图从V4.2.1 BP5版本开始引入，尽管可以查询该视图，但查询结果为空‌
     */
    INFORMATION_SCHEMA_EVENTS("information_schema", "events", IEvents::new),
    /**
     * 用于存储用户对特定表列的权限信息。该表包含了关于哪些用户拥有对哪些表列的哪些权限的详细信息。
     */
    INFORMATION_SCHEMA_COLUMN_PRIVILEGES("information_schema", "column_privileges", IColumnPrivileges::new),
    /**
     * 记录了所有用户的权限信息，包括对表的权限。这个表提供了关于表权限的详细信息，包括被授予权限的用户、表名、权限类型等‌
     */
    INFORMATION_SCHEMA_TABLE_PRIVILEGES("information_schema", "table_privileges", ITablePrivileges::new),
    /**
     * 数据库表权限
     */
    INFORMATION_SCHEMA_SCHEMA_PRIVILEGES("information_schema", "schema_privileges", ISchemaPrivileges::new),
    /**
     * 系统参数
     */
    PERFORMANCE_SCHEMA_GLOBAL_VARIABLES("performance_schema", "global_variables", PGlobalVariables::new),
    /**
     * 用户参数表
     */
    MYSQL_USER("mysql", "user", MUser::new),
    /**
     * 可以对存储过程和存储函数设置操作权限。
     */
    MYSQL_PROCS_PRIV("mysql", "procs_priv", MProcsPriv::new),
    /**
     * 系统参数
     */
    MYSQL_DUAL("mysql", "dual", MDual::new),
    /**
     * 系统函数
     */
    MYSQL_PROC("mysql", "proc", MProc::new),
    ;

    /**
     * 库名称
     */
    private final String namespace;

    /**
     * 表名
     */
    private final String module;

    /**
     * 创建新SysTable的方法
     */
    private final BiFunction<PlanHandler, Map<String, Object>, SysTable> newSysTable;

    SysTableEnum(String namespace, String module, BiFunction<PlanHandler, Map<String, Object>, SysTable> newSysTable) {
        this.namespace = namespace;
        this.module = module;
        this.newSysTable = newSysTable;
    }

    /**
     * @param namespace
     * @param module
     *
     * @return
     */
    public static SysTableEnum parse(String namespace, String module) {
        for (SysTableEnum value : values()) {
            if (StringUtil.equalsIgnoreCase(value.namespace, namespace)) {
                if (StringUtil.equalsIgnoreCase(value.module, module) || StringUtil.equalsIgnoreCaseAndQuotes(value.module, module)) {
                    return value;
                }
            }
        }
        throw new SqlParseException("未定义此系统表:" + namespace + "," + module);
    }

    public String getNamespace() {
        return namespace;
    }

    public String getModule() {
        return module;
    }

    /**
     * 获取系统表查询类
     *
     * @param params 入参
     *
     * @return
     */
    public SysTable getSysTable(PlanHandler handler, Map<String, Object> params) {
        return newSysTable.apply(handler, params);
    }
}

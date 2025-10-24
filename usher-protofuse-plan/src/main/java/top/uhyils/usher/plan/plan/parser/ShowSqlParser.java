package top.uhyils.usher.plan.plan.parser;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowColumnsStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowCreateTableStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowDatabasesStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowIndexesStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowTablesStatement;
import com.alibaba.druid.sql.ast.statement.SQLShowVariantsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowCharacterSetStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowCollationStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowEnginesStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowEventsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowFunctionCodeStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowFunctionStatusStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowGrantsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowMasterLogsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowMasterStatusStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowOpenTablesStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowPluginsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowPrivilegesStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowProcedureCodeStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowProcedureStatusStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowProcessListStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowProfileStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowProfilesStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowRelayLogEventsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowSlaveHostsStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowSlaveStatusStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowStatusStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowTableStatusStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowTriggersStatement;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlShowWarningsStatement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.plan.EmptySqlPlan;
import top.uhyils.usher.plan.plan.SqlPlan;
import top.uhyils.usher.plan.util.PlanUtil;
import top.uhyils.usher.plan.util.SqlStringUtil;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月20日 14时11分
 */
public class ShowSqlParser implements SqlParser {

    private static final Logger logger = LoggerFactory.getLogger(ShowSqlParser.class);

    @Override
    public boolean canParse(SQLStatement sql) {
        if (sql instanceof MySqlShowStatement) {
            return true;
        }
        if (sql instanceof SQLShowStatement) {
            return true;
        }
        if (sql instanceof SQLShowTablesStatement) {
            return true;
        }
        return false;
    }


    @Override
    public List<SqlPlan> parse(SQLStatement sql, Map<String, String> headers) {
        // todo show命令解析
        logger.debug("[protofuse] show:{}", sql.toLowerCaseString());
        List<SqlPlan> result = null;
        try {
            Method doParse = this.getClass().getDeclaredMethod("doParse", sql.getClass(), Map.class);
            doParse.setAccessible(true);
            Object invoke = doParse.invoke(this, sql, headers);
            if (invoke == null) {
                throw new SqlParseException("未知的show语句:" + sql.toLowerCaseString());
            }
            result = (List<SqlPlan>) invoke;
            doParse.setAccessible(false);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            logger.error("", e);
        }
        return result;
    }

    private List<SqlPlan> doParse(MySqlShowEventsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(SQLShowCreateTableStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(SQLShowColumnsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowFunctionCodeStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowFunctionStatusStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowGrantsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(SQLShowIndexesStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowEnginesStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowCharacterSetStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowCollationStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowMasterLogsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowMasterStatusStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowOpenTablesStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowPluginsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowPrivilegesStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowProcedureCodeStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowProcedureStatusStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowProcessListStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowProfileStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowProfilesStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowRelayLogEventsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowSlaveHostsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowSlaveStatusStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(MySqlShowStatusStatement sql, Map<String, String> headers) {
        SQLExpr like = sql.getLike();
        StringBuilder transSql = new StringBuilder("select VARIABLE_NAME as VariableName,VARIABLE_VALUE as `Value` from performance_schema.GLOBAL_VARIABLES where 1=1");
        if (like != null) {
            transSql.append(" and VARIABLE_NAME like '");
            transSql.append(like);
            transSql.append("'");
        }
        return PlanUtil.analysisSqlToPlan(transSql.toString(), headers);
    }

    private List<SqlPlan> doParse(MySqlShowTableStatusStatement sql, Map<String, String> headers) {
        ProtofuseSession protofuseSession = ProtofuseContent.CALLER_INFO.get();
        if (protofuseSession == null) {
            throw new SqlParseException("No database selected");
        }
        String namespace = protofuseSession.getNamespace();
        if (StringUtil.isEmpty(namespace)) {
            throw new SqlParseException("No database selected");
        }

        SQLExpr like = sql.getLike();
        StringBuilder transSql = new StringBuilder().append("SELECT\n").append("\tTABLE_NAME AS `Name`,\n").append("\t`ENGINE` AS `Engine`,\n").append("\t`VERSION` AS `Version`,\n").append("\tROW_FORMAT AS Row_format,\n").append("\tTABLE_ROWS AS `Rows`,\n").append("\tAVG_ROW_LENGTH AS `Avg_row_length`,\n").append("\tDATA_LENGTH AS `Data_length`,\n").append("\tMAX_DATA_LENGTH AS `Max_data_length`,\n").append("\tINDEX_LENGTH AS `Index_length`,\n").append("\tDATA_FREE as `Data_free`,\n").append("\tAUTO_INCREMENT as `Auto_increment`,\n").append("\tCREATE_TIME as `Create_time`,\n").append("\tUPDATE_TIME as `Update_time`,\n").append("\tCHECK_TIME as `Check_time`,\n").append("\tTABLE_COLLATION as `Collation`,\n")
                                                    /*.append("\tCHECKSUB as `Checksub`,\n")*/.append("\tCREATE_OPTIONS as `Create_options`,\n").append("\tTABLE_COMMENT as `Comment`\n").append("FROM\n").append("\tinformation_schema.`TABLES` where TABLE_SCHEMA='").append(namespace).append("' ");
        if (like != null) {
            transSql.append(" and TABLE_NAME like '");
            transSql.append(like);
            transSql.append("'");
        }
        return PlanUtil.analysisSqlToPlan(transSql.toString(), headers);
    }

    private List<SqlPlan> doParse(MySqlShowTriggersStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(SQLShowVariantsStatement sql, Map<String, String> headers) {
        SQLExpr like = sql.getLike();
        StringBuilder transSql = new StringBuilder("select VARIABLE_NAME as VariableName,VARIABLE_VALUE as `Value` from performance_schema.GLOBAL_VARIABLES where 1=1");
        if (like != null) {
            transSql.append(" and VARIABLE_NAME like '");
            transSql.append(SqlStringUtil.trimTarget(like.toString(), "'"));
            transSql.append("'");
        }
        return PlanUtil.analysisSqlToPlan(transSql.toString(), headers);
    }

    private List<SqlPlan> doParse(MySqlShowWarningsStatement sql, Map<String, String> headers) {
        return Arrays.asList(new EmptySqlPlan(headers));
    }

    private List<SqlPlan> doParse(SQLShowTablesStatement sql, Map<String, String> headers) {
        String simpleName = StringUtil.removeQuotes(sql.getDatabase().getSimpleName());
        if (StringUtil.isEmpty(simpleName)) {
            ProtofuseSession protofuseSession = ProtofuseContent.CALLER_INFO.get();
            if (protofuseSession == null) {
                throw new SqlParseException("No database selected");
            }
            simpleName = protofuseSession.getNamespace();
        }
        if (StringUtil.isEmpty(simpleName)) {
            throw new SqlParseException("No database selected");
        }

        StringBuilder transSql = new StringBuilder("select TABLE_NAME as 'Tables_in_" + simpleName + "' from information_schema.`TABLES` where TABLE_SCHEMA = '");
        transSql.append(simpleName);
        transSql.append("'");

        return PlanUtil.analysisSqlToPlan(transSql.toString(), headers);
    }

    private List<SqlPlan> doParse(SQLShowDatabasesStatement sql, Map<String, String> headers) {
        SQLExpr like = sql.getLike();
        SQLExpr where = sql.getWhere();
        return PlanUtil.showTable(like, where, "Database");
    }

}

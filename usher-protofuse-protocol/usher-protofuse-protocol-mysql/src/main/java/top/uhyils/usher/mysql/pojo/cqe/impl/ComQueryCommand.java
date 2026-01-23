package top.uhyils.usher.mysql.pojo.cqe.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.util.StringUtil;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.enums.MysqlCommandTypeEnum;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.pojo.response.impl.ErrResponse;
import top.uhyils.usher.mysql.util.MysqlProto;
import top.uhyils.usher.plan.pojo.SqlComment;
import top.uhyils.usher.plan.util.SqlStringUtil;


/**
 * @author uhyils 「247452312@qq.com」
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComQueryCommand extends MysqlSqlCommand {

    private static final Logger logger = LoggerFactory.getLogger(ComQueryCommand.class);


    private final MysqlProtofuseHandler mysqlServiceHandler;

    private String completeSql;

    public ComQueryCommand(byte[] mysqlBytes, String sql, MysqlProtofuseHandler mysqlServiceHandler) {
        this(mysqlBytes, mysqlServiceHandler);
        this.completeSql = sql;
    }

    public ComQueryCommand(byte[] mysqlBytes, MysqlProtofuseHandler mysqlServiceHandler) {
        super(mysqlBytes);
        this.mysqlServiceHandler = mysqlServiceHandler;
    }

    @Override
    public List<MysqlResponse> invoke() throws Exception {
        if (StringUtil.isEmpty(completeSql)) {
            return Collections.singletonList(ErrResponse.build("sql语句不能为空"));
        }

        SqlComment comment = SqlStringUtil.extractHeaderComment(sql);
        Long trace = comment != null ? comment.getTrace() : null;
        List<Integer> rpcIds = comment != null ? comment.getRpcIds() : null;

        if (mysqlServiceHandler.showSqlLog()) {
            logger.info("[protofuse] mysql协议sql执行了:{}", completeSql);
        }

        String[] split = completeSql.split(";");
        split = mysqlServiceHandler.beforeSqlInvoke(split);
        List<MysqlResponse> result = new ArrayList<>();
        for (String sql : split) {
            List<MysqlResponse> execute = mysqlServiceHandler.execute(sql, trace, rpcIds);
            result.addAll(execute);
            mysqlServiceHandler.afterSqlInvoke(sql, execute);
        }
        mysqlServiceHandler.afterAllSqlInvoke(split, result);
        if (mysqlServiceHandler.showResponseLog()) {
            logger.info("[protofuse] mysql协议sql回应:{}", result.stream().map(MysqlResponse::toResponseStr).collect(Collectors.joining()));
        }
        return result;
    }

    @Override
    public MysqlCommandTypeEnum type() {
        return MysqlCommandTypeEnum.COM_QUERY;
    }

    @Override
    protected void load() {
        MysqlProto mysqlProto = new MysqlProto(mysqlBytes, 5);
        this.completeSql = mysqlProto.get_null_str();
    }

}

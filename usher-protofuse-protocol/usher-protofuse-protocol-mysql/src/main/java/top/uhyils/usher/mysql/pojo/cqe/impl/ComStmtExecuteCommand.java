package top.uhyils.usher.mysql.pojo.cqe.impl;

import java.util.ArrayList;
import java.util.List;
import top.uhyils.usher.mysql.MysqlProtofuseHandler;
import top.uhyils.usher.mysql.content.MysqlContent;
import top.uhyils.usher.mysql.enums.FieldTypeToByteEnum;
import top.uhyils.usher.mysql.enums.MysqlCommandTypeEnum;
import top.uhyils.usher.mysql.enums.PrepareMarkEnum;
import top.uhyils.usher.mysql.pojo.DTO.PrepareInfo;
import top.uhyils.usher.mysql.pojo.DTO.PrepareParamInfo;
import top.uhyils.usher.mysql.pojo.response.MysqlResponse;
import top.uhyils.usher.mysql.util.MysqlProto;
import top.uhyils.usher.mysql.util.MysqlUtil;


/**
 * @author uhyils 「247452312@qq.com」
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 18时42分
 */
public class ComStmtExecuteCommand extends MysqlSqlCommand {


    private final MysqlProtofuseHandler serviceHandler;

    /**
     * 预处理语句
     */
    private PrepareInfo prepareSql;

    /**
     * 处理完成的完整sql
     */
    private String sql;

    /**
     * 预处理语句占位符index
     */
    private List<Integer> placeholderIndexs;

    /**
     * 预处理语句标志位
     */
    private PrepareMarkEnum parse;

    public ComStmtExecuteCommand(byte[] mysqlBytes, MysqlProtofuseHandler serviceHandler) {
        super(mysqlBytes);
        this.serviceHandler = serviceHandler;
    }

    @Override
    public List<MysqlResponse> invoke() throws Exception {
        ComQueryCommand comQueryRequest = new ComQueryCommand(mysqlBytes, sql, serviceHandler);
        return comQueryRequest.invoke();
    }

    @Override
    public MysqlCommandTypeEnum type() {
        return MysqlCommandTypeEnum.COM_STMT_EXECUTE;
    }

    @Override
    protected void load() {
        MysqlProto mysqlProto = new MysqlProto(mysqlBytes, 1);
        long prepareId = mysqlProto.getFixedInt(4);
        // 预处理语句
        this.prepareSql = MysqlContent.MYSQL_TCP_INFO.get().findPrepareSql(prepareId);
        long fixedInt = mysqlProto.getFixedInt(1);
        byte[] bytes = MysqlUtil.toBytes(fixedInt);
        // 预处理语句标志位
        this.parse = PrepareMarkEnum.parse(bytes[0]);
        mysqlProto.get_filler(4);
        Integer count = prepareSql.getCount();
        if (count != 0) {
            // null占位符
            int nullBit = (count + 7) / 8;
            mysqlProto.get_filler(nullBit);
            // 参数分割标志
            mysqlProto.get_filler(1);
            List<PrepareParamInfo> params = new ArrayList<>(count);
            for (int i = 0; i < count; i++) {
                long paramType = mysqlProto.getFixedInt(2);
                FieldTypeToByteEnum parse = FieldTypeToByteEnum.parse((byte) paramType);
                Object paramValue = parse.invokeProto(mysqlProto);
                PrepareParamInfo prepareParamInfo = new PrepareParamInfo(parse, paramValue);
                params.add(prepareParamInfo);
            }
            this.sql = prepareSql.replacePrepareSql(params);
        }
    }
}

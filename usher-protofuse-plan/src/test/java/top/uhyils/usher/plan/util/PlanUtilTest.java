package top.uhyils.usher.plan.util;


import org.junit.jupiter.api.Test;
import top.uhyils.usher.plan.pojo.SqlComment;

/**
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年11月12日 09时29分
 */
class PlanUtilTest {

    @Test
    void analysisSqlToPlan() {
        String sql = "/* 124124124.1.3333.444 */select * from user a where a.user = 'abc'";
        SqlComment sqlComment = SqlStringUtil.extractHeaderComment(sql);

        sql = " /* 124124124.1.3.1 */update user set name = 'cb' where id = 1";
        sqlComment = SqlStringUtil.extractHeaderComment(sql);

        sql = " /* 124124124.1.3.4 */insert into user(name) values('aa')";
        sqlComment = SqlStringUtil.extractHeaderComment(sql);

        sql = " insert into user(name) values('aa')";
        sqlComment = SqlStringUtil.extractHeaderComment(sql);

        int i = 1;
        // druid似乎除了查询语句外并不可以解析注释

    }
}

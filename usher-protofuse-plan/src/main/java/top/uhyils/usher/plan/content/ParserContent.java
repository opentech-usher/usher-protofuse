package top.uhyils.usher.plan.content;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import top.uhyils.usher.plan.plan.parser.SetSqlParser;
import top.uhyils.usher.plan.plan.parser.ShowSqlParser;
import top.uhyils.usher.plan.plan.parser.SqlParser;
import top.uhyils.usher.plan.plan.parser.UseSqlParser;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年01月11日 13时20分
 */
public class ParserContent {

    private static final Collection<SqlParser> PARSERS = new HashSet<>();

    static {
        ParserContent.addParser(new SetSqlParser(), new ShowSqlParser(), new UseSqlParser());
    }

    public static void addParser(Collection<SqlParser> parsers) {
        if (parsers != null && !parsers.isEmpty()) {
            parsers.addAll(parsers);
        }
    }

    public static void addParser(SqlParser... parsers) {
        if (parsers != null && parsers.length != 0) {
            List<SqlParser> collect = new ArrayList<>(Arrays.asList(parsers));
            PARSERS.addAll(collect);
        }
    }

    public static Collection<SqlParser> otherParsers() {
        return PARSERS;
    }

}

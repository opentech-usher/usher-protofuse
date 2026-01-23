package top.uhyils.usher.plan.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import top.uhyils.usher.annotation.Nullable;
import top.uhyils.usher.plan.pojo.SqlComment;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2023年05月16日 14时50分
 */
public final class SqlStringUtil {

    public static final String DEFAULT_PLACEHOLDER_PREFIX = "#{";

    public static final String DEFAULT_PLACEHOLDER_SUFFIX = "}";

    public static final String DEFAULT_VALUE_SEPARATOR = ":";

    // 使用命名捕获组
    private static final Pattern HEADER_COMMENT_PATTERN = Pattern.compile("^\\s*/\\*(?<content>[\\s\\S]*?)\\*/");

    /**
     * sql引用
     */
    private static final String PREFIX = "`";

    /**
     * 单引号
     */
    private static final String PREFIX_SINGLE_QUOTATION_MARK = "\'";

    /**
     * 双引号
     */
    private static final String PREFIX_DUBBO_QUOTATION_MARK = "\"";

    /**
     * 提取SQL语句开头的注释
     *
     * @param sql SQL语句
     *
     * @return 开头的注释内容，如果没有则返回空字符串
     */
    @Nullable
    public static SqlComment extractHeaderComment(String sql) {
        if (sql == null || sql.isEmpty()) {
            return null;
        }

        Matcher matcher = HEADER_COMMENT_PATTERN.matcher(sql);
        if (matcher.find()) {
            String trim = matcher.group("content").trim();
            return SqlComment.tryParse(trim);
        }

        return null;
    }

    /**
     * 匹配like
     *
     * @param key 字段名称
     * @param o   入参(可能带有%)
     *
     * @return
     */
    public static boolean likeMatching(String key, Object o) {
        if (o == null) {
            return false;
        }
        if (o instanceof String) {
            String pattern = trimTarget((String) o, "'");
            // 处理null的key情况
            if (key == null) {
                return false;
            }
            // 将MySQL的LIKE模式转换为Java正则表达式
            String regex = pattern
                .replace("%", ".*")
                .replace("_", ".");

            return key.matches(regex);
        }
        // 对于非字符串对象，转换为字符串进行匹配
        return key != null && key.equals(String.valueOf(o));
    }

    /**
     * 返回字符串是否为空
     *
     * @param cs
     *
     * @return
     */
    public static boolean isEmpty(final CharSequence cs) {
        return cs == null || cs.length() == 0;
    }

    /**
     * 忽略大小比较字符串
     *
     * @param s1
     * @param s2
     *
     * @return
     */
    public static boolean equalsIgnoreCase(String s1, String s2) {
        if (s1 == null) {
            return false;
        }
        return s1.equalsIgnoreCase(s2);
    }

    /**
     * 是否不为空
     *
     * @param cs
     *
     * @return
     */
    public static boolean isNotEmpty(final CharSequence cs) {
        return !isEmpty(cs);
    }

    /**
     * 下划线转驼峰式命名法
     */
    public static String toCamelCase(String s) {
        if (s == null) {
            return null;
        }
        s = s.toLowerCase();
        StringBuilder sb = new StringBuilder(s.length());
        boolean upperCase = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Objects.equals(c, '_')) {
                upperCase = true;
            } else if (upperCase) {
                sb.append(Character.toUpperCase(c));
                upperCase = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 字符串是否为空
     *
     * @param value
     *
     * @return
     */
    public static boolean isBlack(String value) {
        if (isEmpty(value)) {
            return true;
        }
        if (value.trim().isEmpty()) {
            return true;
        }
        return false;
    }

    public static String trimTarget(String source, String target) {
        if (source.startsWith(target) && source.endsWith(target) && source.length() > 1) {
            source = source.substring(1, source.length() - 1);
            return trimTarget(source, target);
        }
        return source;
    }

    /**
     * 去除sql引用标识
     * `name` -> name
     * A.`name` -> A.name
     * `A`.`name` -> A.name
     *
     * @param str
     *
     * @return
     */
    public static String cleanQuotation(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        List<String> punctuations = Arrays.asList(PREFIX, PREFIX_SINGLE_QUOTATION_MARK, PREFIX_DUBBO_QUOTATION_MARK);
        String result = str;
        for (String punctuation : punctuations) {
            result = cleanQuotation(str, punctuation);
        }
        return result;
    }

    /**
     * 去除sql引用标识
     *
     * @param str
     *
     * @return
     */
    public static String cleanSingleQuotationMark(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        if (str.startsWith("'")) {
            str = str.substring(1);
        }
        if (str.endsWith("'")) {
            str = str.substring(0, str.length() - 1);
        }
        return str;
    }

    /**
     * 切割出字段的index
     *
     * @param fieldName
     *
     * @return
     */
    public static Integer subFieldIndex(String fieldName) {
        int left = fieldName.indexOf("(");
        int right = fieldName.indexOf(")");
        if (left == -1 || right == -1) {
            return null;
        }
        String index = fieldName.substring(left + 1, right);
        return Integer.parseInt(index);
    }

    /**
     * 将类似 #{XXX} 的字符串提取出XXX
     *
     * @param source
     *
     * @return
     */
    public static String repeatStr(String source) {
        if (source == null || source.isEmpty()) {
            return source;
        }
        if (!(source.startsWith(DEFAULT_PLACEHOLDER_PREFIX) && source.endsWith(DEFAULT_PLACEHOLDER_SUFFIX))) {
            return source;
        }
        return source.substring(DEFAULT_PLACEHOLDER_PREFIX.length(), source.length() - DEFAULT_PLACEHOLDER_SUFFIX.length());

    }

    public static String cleanQuotation(String str, String punctuation) {
        /*1.确认是否存在点(.) 在符号(`)外面,我们需要根据点进行分割*/
        List<Integer> quIndexList = findAllIndex(str, punctuation);
        if (quIndexList == null || quIndexList.isEmpty()) {
            return str;
        }
        List<Integer> dotIndexList = findAllIndex(str, ".");
        List<Integer> needSplitDot = new ArrayList<>();
        out:
        for (Integer dotIndex : dotIndexList) {
            boolean init = false;
            for (Integer quIndex : quIndexList) {
                if (dotIndex < quIndex && !init) {
                    needSplitDot.add(dotIndex);
                    continue out;
                }
                init = !init;
            }
        }
        List<String> targetStrList = new ArrayList<>();
        if (needSplitDot != null && !needSplitDot.isEmpty()) {
            int index = 0;
            for (Integer i : needSplitDot) {
                String substring = str.substring(index, i);
                targetStrList.add(substring);
                index = i + 1;
            }
        } else {
            targetStrList.add(str);
        }
        StringBuilder sb = new StringBuilder();
        for (String s : targetStrList) {
            if (s.startsWith(punctuation)) {
                s = s.substring(1);
            }
            if (s.endsWith(punctuation)) {
                s = s.substring(0, s.length() - 1);
            }
            sb.append(s);
            sb.append(".");
        }
        sb.delete(sb.length() - 1, sb.length());
        return sb.toString();
    }

    private static List<Integer> findAllIndex(String str, String prefix) {
        List<Integer> quIndexList = new ArrayList<>();
        int index = 0;
        while (true) {
            int quIndex = str.indexOf(prefix, index);
            if (quIndex == -1) {
                break;
            }
            quIndexList.add(quIndex);
            index = quIndex + 1;
        }
        return quIndexList;
    }
}

package top.uhyils.usher.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年07月31日 21时33分
 */
public final class StringUtil {

    private static final Pattern PATTERN = Pattern.compile("^[-\\+]?[\\d]*$");

    /**
     * 单引号前缀
     */
    private static final String QUOTES_PREFIX = "`";

    /**
     * 匹配大写字符的正则表达式模式
     */
    private static Pattern HUMP_PATTERN = Pattern.compile("[A-Z]");

    private StringUtil() {
        throw new IllegalStateException("Utility class");
    }


    /**
     * 判断指定字符串是不是json格式
     *
     * @param value
     *
     * @return
     */
    public static Boolean isJson(String value) {
        if (isEmpty(value)) {
            return false;
        }
        if (value.startsWith("{") && value.endsWith("}")) {
            return true;
        }
        if (value.startsWith("[") && value.endsWith("]")) {
            return true;
        }
        return false;
    }

    /**
     * 去除表名中的单引号
     *
     * @param table
     *
     * @return
     */
    public static String removeQuotes(String table) {
        if (table.startsWith(QUOTES_PREFIX) && table.endsWith(QUOTES_PREFIX)) {
            return table.substring(1, table.length() - 1);
        }
        return table;
    }

    /**
     * 忽略单引号以及大小写匹配表名
     *
     * @param table
     * @param targetTable
     *
     * @return
     */
    public static boolean equalsIgnoreCaseAndQuotes(String table, String targetTable) {
        String rqTable = removeQuotes(table);
        String rqTargetTable = removeQuotes(targetTable);
        return StringUtil.equalsIgnoreCase(rqTable, rqTargetTable);
    }

    /**
     * 判断指定字符串是不是jsonObject格式
     *
     * @param value
     *
     * @return
     */
    public static Boolean isJsonObject(String value) {
        Boolean json = isJson(value);
        if (!json) {
            return false;
        }
        return value.startsWith("{") && value.endsWith("}");
    }

    /**
     * 判断指定字符串是不是jsonArray格式
     *
     * @param value
     *
     * @return
     */
    public static Boolean isJsonArray(String value) {
        Boolean json = isJson(value);
        if (!json) {
            return false;
        }
        return value.startsWith("[") && value.endsWith("]");
    }

    /**
     * <p>
     * 首字母转换小写
     * </p>
     *
     * @param param 需要转换的字符串
     *
     * @return 转换好的字符串
     */
    public static String firstToLowerCase(String param) {
        if (isEmpty(param)) {
            return "";
        }
        return param.substring(0, 1).toLowerCase() + param.substring(1);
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
     * 大写字母转下划线+小写字母
     *
     * @param fieldName
     *
     * @return
     */
    public static String toUnderline(String fieldName) {
        /** 驼峰转下划线,效率比上面高 */
        Matcher matcher = HUMP_PATTERN.matcher(fieldName);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, "_" + matcher.group(0).toLowerCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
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
     * 根据indexList将 srcStr切分成多块,其中切分字符为replaceStr
     *
     * @param srcStr
     * @param replaceStr
     * @param indexList
     *
     * @return
     */
    public static List<String> splitByIndexList(String srcStr, String replaceStr, List<Integer> indexList) {
        int lastIndex = srcStr.length() - 1;
        List<String> result = new ArrayList<>(indexList.size() + 1);
        for (int i = indexList.size() - 1; i >= 0; i--) {
            String substring = srcStr.substring(indexList.get(i), lastIndex);
            result.add(substring);
        }
        result.add(srcStr.substring(0, indexList.get(0)));

        Collections.reverse(result);
        return result.stream().filter(t -> t.startsWith(replaceStr)).map(t -> t.replaceFirst(replaceStr, "")).collect(Collectors.toList());
    }

    /**
     * 匹配并替换第一个
     *
     * @param str
     * @param replaceStr
     * @param targetStr
     *
     * @return
     */
    public static String replaceFirst(String str, String replaceStr, String targetStr) {
        int i = str.indexOf(replaceStr);
        if (i == -1) {
            return str;
        }
        int last = i + replaceStr.length();
        return str.substring(0, i) + targetStr + str.substring(last);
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
     * 判断是否可以转化为数字
     *
     * @param str
     *
     * @return
     */
    public static boolean isDigit(String str) {
        return PATTERN.matcher(str).matches();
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

    public static boolean equalsObject(Object left, Object right) {
        if (left == null || right == null) {
            return false;
        }
        if (left instanceof String || right instanceof String) {
            return Objects.equals(left.toString(), right.toString());
        }
        return Objects.equals(left, right);
    }
}

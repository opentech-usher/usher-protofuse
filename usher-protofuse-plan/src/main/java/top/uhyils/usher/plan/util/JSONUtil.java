package top.uhyils.usher.plan.util;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import top.uhyils.usher.plan.exception.SqlParseException;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2023年08月24日 17时35分
 */
public final class JSONUtil {

    private JSONUtil() {
        throw new RuntimeException("JSONUtil不允许新建");
    }

    /**
     * 递归匹配
     *
     * @param jsonObject json
     * @param fieldName  需要获取的字符串名称
     *
     * @return
     */
    public static Object recursiveMatch(JSONObject jsonObject, String fieldName) {
        return recursiveMatch(jsonObject, fieldName.split("\\."));
    }

    /**
     * 递归匹配
     *
     * @param jsonObject json
     * @param split      需要获取的字符串以"."分割
     *
     * @return
     */
    public static Object recursiveMatch(JSONObject jsonObject, String[] split) {
        Object item = jsonObject;
        for (int i = 0; i < split.length; i++) {
            String s = split[i];
            s = SqlStringUtil.toCamelCase(s);
            if (item == null) {
                return null;
            }
            if (item instanceof JSONObject) {
                item = ((JSONObject) item).get(s);
            } else if (item instanceof JSONArray) {
                if (!UsherSqlPlanUtil.isDigit(s)) {
                    throw new SqlParseException("match error");
                }
                int index = Integer.parseInt(s);
                item = ((JSONArray) item).get(index);
            } else {
                throw new SqlParseException("未知的json格式");
            }
        }
        return item;

    }

}

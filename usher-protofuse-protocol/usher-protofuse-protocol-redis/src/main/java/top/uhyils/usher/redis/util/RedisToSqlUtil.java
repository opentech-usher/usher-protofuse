package top.uhyils.usher.redis.util;


import top.uhyils.usher.redis.pojo.cqe.RedisKeyInfo;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月29日 10时48分
 */
public class RedisToSqlUtil {


    /**
     * append
     *
     * @param redisKeyInfo       redis key
     * @param updateNameAndValue 键值对
     *
     * @return
     */
    public static String redisToAppendSql(RedisKeyInfo redisKeyInfo, String... updateNameAndValue) {
        StringBuilder sql = new StringBuilder("update ").append(redisKeyInfo.getTableName()).append(" set ");
        for (int i = 0; i < updateNameAndValue.length; i += 2) {
            sql.append(updateNameAndValue[i]).append(" = ").append(updateNameAndValue[i]).append("+'").append(updateNameAndValue[i + 1]).append("',");
        }
        sql.deleteCharAt(sql.length() - 1);
        sql.append(" where ");
        sql.append(redisKeyInfo.getUniqueName()).append(" = '").append(redisKeyInfo.getUniqueValue()).append("'");
        return sql.toString();
    }

}

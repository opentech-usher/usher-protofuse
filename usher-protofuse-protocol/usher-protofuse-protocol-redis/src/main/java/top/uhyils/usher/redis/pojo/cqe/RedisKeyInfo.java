package top.uhyils.usher.redis.pojo.cqe;


import java.io.Serializable;
import top.uhyils.usher.util.Asserts;

/**
 * redis key 在当前框架中映射的sql规则
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月29日 10时28分
 */
public class RedisKeyInfo implements Serializable {

    /**
     * 表名
     */
    private String tableName;

    /**
     * 唯一键
     */
    private String uniqueName;

    /**
     * 唯一值
     */
    private String uniqueValue;

    /**
     * 要修改的值
     */
    private String[] key;

    public RedisKeyInfo(String tableName, String uniqueName, String uniqueValue, String[] key) {
        this.tableName = tableName;
        this.uniqueName = uniqueName;
        this.uniqueValue = uniqueValue;
        Asserts.assertTrue(key.length % 2 == 0, "命令错误,无法解析:{}", key);
        this.key = key;
    }

    public RedisKeyInfo(String key) {
        String[] split = key.split(":");
        Asserts.assertTrue(split.length > 2, "命令错误,无法解析:{}", key);
        String[] dest = new String[split.length - 2];
        System.arraycopy(split, 2, dest, 0, split.length - 2);
        this.tableName = split[0];
        this.uniqueName = split[1];
        this.key = dest;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getUniqueName() {
        return uniqueName;
    }

    public void setUniqueName(String uniqueName) {
        this.uniqueName = uniqueName;
    }

    public String[] getKey() {
        return key;
    }

    public void setKey(String[] key) {
        this.key = key;
    }

    public String getUniqueValue() {
        return uniqueValue;
    }
}

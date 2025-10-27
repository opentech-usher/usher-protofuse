package top.uhyils.usher.common.content;

import com.alibaba.ttl.TransmittableThreadLocal;
import top.uhyils.usher.common.user.ProtofuseSession;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年01月09日 19时39分
 */
public class ProtofuseContent {


    /**
     * 默认字符集
     * 用于数据库连接和数据传输的默认字符编码
     */
    public static final String DEFAULT_CHARACTER_SET_NAME = "utf8mb4";

    /**
     * 数据库排序规则
     * 用于字符串比较和排序的默认规则
     */
    public static final String DEFAULT_COLLATION_NAME = "utf8mb4_general_ci";

    /**
     * sql版本
     */
    public static final String VERSION = "5.7.36";

    /**
     * 默认库名称
     */
    public static final String CATALOG_NAME = "def";

    /**
     * sql的true值
     */
    public static final String SQL_YES = "Y";

    /**
     * sql的false值
     */
    public static final String SQL_NO = "N";

    /**
     * 默认的table名称
     */
    public static final String DEFAULT_NULL_TABLE = "null_table";

    /**
     * 入参构造的表的表名默认值
     */
    public static final String DEFAULT_PARAM_TABLE = "param_table";

    /**
     * 方法结果的表的表名默认值
     */
    public static final String DEFAULT_METHOD_CALL_TABLE = "method_call_table";

    /**
     * dual表对应的db
     */
    public static final String DUAL_NAMESPACE = "mysql";

    /**
     * 通用中间字段名称
     */
    public static final String DEFAULT_RESULT_NAME = "result";

    /**
     * 当前发起请求的用户的用户信息
     * 使用TransmittableThreadLocal确保在父子线程间正确传递用户会话信息
     */
    private static final ThreadLocal<ProtofuseSession> CALLER_INFO = new TransmittableThreadLocal<>();

    public static ProtofuseSession getCallerInfo() {
        return CALLER_INFO.get();
    }

    public static void setCallerInfo(ProtofuseSession callerInfo) {
        CALLER_INFO.set(callerInfo);
    }

    public static void clearCallerInfo() {
        CALLER_INFO.remove();
    }

    public static ProtofuseSession initCallerInfo() {
        return initCallerInfo(ProtofuseContent.DUAL_NAMESPACE);
    }

    public static ProtofuseSession initCallerInfo(String namespace) {
        ProtofuseSession value = new ProtofuseSession();
        value.setNamespace(namespace);
        ProtofuseContent.CALLER_INFO.set(value);
        return value;
    }


}

package top.uhyils.usher.common.exception;


import java.security.PrivilegedActionException;
import top.uhyils.usher.exception.BaseRuntimeException;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月13日 13时50分
 */
public class ProtofuseException extends BaseRuntimeException {

    /**
     * 构造一个没有详细信息的新异常实例。
     * 原因未初始化，后续可通过调用 {@link #initCause} 初始化。
     */
    public ProtofuseException() {
        super();
    }

    /**
     * 使用指定的详细信息构造一个新的异常实例。
     * 原因未初始化，后续可通过调用 {@link #initCause} 初始化。
     *
     * @param message 异常的详细信息。该信息将被保存，并可通过 {@link #getMessage()} 方法获取。
     * @param args    消息中的占位符参数，使用 SLF4J 的 {@link MessageFormatter} 进行格式化处理。
     */
    public ProtofuseException(String message, String... args) {
        super(message, args);
    }

    /**
     * 使用指定的详细信息和原因构造一个新的异常实例。
     * 注意：与 {@code cause} 关联的详细信息不会自动包含在此异常的详细信息中。
     *
     * @param cause   异常的原因（会被保存并可通过 {@link #getCause()} 获取）。允许为 {@code null}，
     *                表示原因不存在或未知。
     * @param message 异常的详细信息（会被保存并可通过 {@link #getMessage()} 获取）。
     * @param args    消息中的占位符参数，使用 SLF4J 的 {@link MessageFormatter} 进行格式化处理。
     *
     * @since 1.4
     */
    public ProtofuseException(Throwable cause, String message, String... args) {
        super(cause, message, args);
    }

    /**
     * 使用指定的原因构造一个新的异常实例。
     * 其详细信息为 <tt>(cause == null ? null : cause.toString())</tt>，
     * 通常包括原因类名及详细描述。
     * 此构造器适用于仅作为其他异常包装器的情况（如 {@link PrivilegedActionException}）。
     *
     * @param cause 异常的原因（会被保存并可通过 {@link #getCause()} 获取）。允许为 {@code null}，
     *              表示原因不存在或未知。
     *
     * @since 1.4
     */
    public ProtofuseException(Throwable cause) {
        super(cause);
    }

    /**
     * 使用指定的详细信息、原因、抑制状态以及是否可写堆栈跟踪来构造一个新的异常实例。
     *
     * @param cause              异常的原因。允许为 {@code null}，表示原因不存在或未知。
     * @param enableSuppression  是否启用抑制机制。
     * @param writableStackTrace 是否允许写入堆栈跟踪信息。
     * @param message            异常的详细信息。
     * @param args               消息中的占位符参数，使用 SLF4J 的 {@link MessageFormatter} 进行格式化处理。
     *
     * @since 1.7
     */
    public ProtofuseException(Throwable cause, boolean enableSuppression, boolean writableStackTrace, String message, String... args) {
        super(cause, enableSuppression, writableStackTrace, message, args);
    }
}

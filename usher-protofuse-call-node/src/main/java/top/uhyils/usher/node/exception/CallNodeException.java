package top.uhyils.usher.node.exception;


import top.uhyils.usher.common.exception.ProtofuseException;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月16日 15时48分
 */
public class CallNodeException extends ProtofuseException {

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public CallNodeException(String message) {
        super(message);
    }
}

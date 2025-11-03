package top.uhyils.usher.node.exception;


import top.uhyils.usher.common.exception.ProtofuseException;

/**
 * 调用节点异常类
 * <p>
 * 该异常类用于处理调用节点过程中发生的异常情况，继承自ProtofuseException
 *
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月16日 15时48分
 */
public class CallNodeException extends ProtofuseException {

    /**
     * 使用指定的详细信息构造一个新的异常实例。
     * 原因未初始化，后续可通过调用 {@link #initCause} 初始化。
     *
     * @param message 异常的详细信息。该信息将被保存，并可通过 {@link #getMessage()} 方法获取。
     * @param args    消息中的占位符参数，使用 SLF4J 的 {@link MessageFormatter} 进行格式化处理。
     */
    public CallNodeException(String message, String... args) {
        super(message, args);
    }
}

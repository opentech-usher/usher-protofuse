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
     * 构造一个带有指定详细消息的新运行时异常
     * 原因未初始化，后续可以通过调用{@link #initCause}方法进行初始化
     *
     * @param message 详细消息，该消息会被保存起来，后续可以通过{@link #getMessage()}方法获取
     */
    public CallNodeException(String message) {
        super(message);
    }
}

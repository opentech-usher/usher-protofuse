package top.uhyils.usher.common.pojo;

import java.io.Serializable;

/**
 * 调用表信息
 *
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2023年08月30日 17时17分
 */
public class ModuleDTO implements Serializable {

    private static final long serialVersionUID = -1L;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 转换节点id
     */
    private Long nodeId;

    /**
     * 数据库名称
     */
    private String namespace;

    /**
     * 表
     */
    private String module;

    @Override
    public String toString() {
        return new StringBuilder("{")
            .append("\"userId\":\"")
            .append(userId).append('\"')
            .append(",\"nodeId\":\"")
            .append(nodeId).append('\"')
            .append(",\"namespace\":\"")
            .append(namespace).append('\"')
            .append(",\"module\":\"")
            .append(module).append('\"')
            .append('}')
            .toString();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getNodeId() {
        return nodeId;
    }

    public void setNodeId(Long nodeId) {
        this.nodeId = nodeId;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }
}

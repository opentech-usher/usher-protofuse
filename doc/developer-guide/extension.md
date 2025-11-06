# 扩展开发

Protofuse 框架设计为可扩展的架构，开发者可以根据需要扩展功能。

## 扩展点

### 1. 执行节点扩展

实现自定义执行节点：

```java
public class CustomCallNode extends AbstractLeafCallNode {
    // 实现业务逻辑
}
```

### 2. 协议扩展

创建新的协议支持：

1. 扩展 `usher-protofuse-protocol-core`
2. 实现协议解析器
3. 集成到框架中

### 3. 工具类扩展

在 `common` 模块中添加自定义工具类。

## 最佳实践

### 异常处理

使用框架提供的异常类：

- [ProtofuseException](../../usher-protofuse-common/src/main/java/top/uhyils/usher/common/exception/ProtofuseException.java)
- [CallNodeException](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/exception/CallNodeException.java)
- [SqlParseException](../../usher-protofuse-plan/src/main/java/top/uhyils/usher/plan/exception/SqlParseException.java)

### 工具类使用

利用框架提供的工具类：

- [HttpUtil](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/util/HttpUtil.java)：HTTP 请求工具
- [JSONUtil](../../usher-protofuse-plan/src/main/java/top/uhyils/usher/plan/util/JSONUtil.java)：JSON 处理工具
- [PlanUtil](../../usher-protofuse-plan/src/main/java/top/uhyils/usher/plan/util/PlanUtil.java)：执行计划工具

[协议支持](protocols.md) | [配置说明](../configuration/config-guide.md)

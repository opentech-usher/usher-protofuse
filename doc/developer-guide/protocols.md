# 协议支持

Protofuse 框架支持多种协议，开发者可以根据需要选择或扩展协议支持。

## 内置协议支持

### MySQL 协议

MySQL 协议模块 (`usher-protofuse-protocol-mysql`) 提供对标准 MySQL 客户端的兼容支持。

#### 使用方式

1. 引入依赖：

```xml

<dependency>
    <groupId>top.uhyils.usher</groupId>
    <artifactId>usher-protofuse-mysql-spring-boot-starter</artifactId>
    <version>2.1.0.11.usher-SNAPSHOT</version>
</dependency>
```

2. 实现处理器：

```java

@Component
public class MyMysqlHandler extends AbstractMysqlProtofuseHandler {
    // 实现必要的抽象方法
}
```

3. 配置端口：

```yaml
usher:
  protofuse:
    mysql-port: 3306
```

### HTTP 协议

HTTP 协议模块 (`usher-protofuse-protocol-http`) 提供基于 HTTP 的接口支持。

#### 使用方式

1. 引入依赖：

```xml

<dependency>
    <groupId>top.uhyils.usher</groupId>
    <artifactId>usher-protofuse-http-spring-boot-starter</artifactId>
    <version>2.1.0.11.usher-SNAPSHOT</version>
</dependency>
```

2. 实现处理器：

```java

@Component
public class MyHttpHandler extends AbstractHttpProtofuseHandler {
    // 实现必要的抽象方法
}
```

3. 配置端口：

```yaml
usher:
  protofuse:
    http-port: 7950
```

## 自定义协议扩展

开发者可以扩展框架以支持新的协议：

1. 继承 `usher-protofuse-protocol-core` 模块
2. 实现协议解析逻辑
3. 集成到执行节点系统中

[模块详解](modules.md) | [扩展开发](extension.md)

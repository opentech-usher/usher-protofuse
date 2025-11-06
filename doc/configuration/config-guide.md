# 配置说明

Protofuse 框架需要根据具体实现进行配置。

## 基础配置

### Maven 配置

在 `pom.xml` 中添加相应依赖：

```xml

<dependency>
    <groupId>top.uhyils.usher</groupId>
    <artifactId>{module-name}</artifactId>
    <version>2.1.0.11.usher-SNAPSHOT</version>
</dependency>
```

### Spring Boot 配置

在 `application.yml` 中配置相关参数：

```yaml
usher:
  protofuse:
    # 根据使用的协议配置相应参数
    mysql-port: 3306
    http-port: 7950
```

## 模块特定配置

### MySQL 协议配置

```yaml
usher:
  protofuse:
    mysql-port: 3306  # MySQL 协议监听端口
```

### HTTP 协议配置

```yaml
usher:
  protofuse:
    http-port: 7950   # HTTP 协议监听端口
```

## 自定义配置

开发者可以根据业务需求添加自定义配置项。

[扩展开发](../developer-guide/extension.md)

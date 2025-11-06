# 开发指南

Protofuse 是一个框架，需要开发者根据具体业务需求进行二次开发。

## 开发流程

### 1. 选择协议支持

根据需要选择合适的协议模块：

- MySQL 协议：使用 `usher-protofuse-protocol-mysql`
- HTTP 协议：使用 `usher-protofuse-protocol-http`
- 自定义协议：扩展 `usher-protofuse-protocol-core`

### 2. 实现执行节点

创建自定义执行节点，继承 [AbstractLeafCallNode](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/call/AbstractLeafCallNode.java) 接口：

```java
public class BeanMethodCallNode extends AbstractLeafCallNode {


    public BeanMethodCallNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo) {
        super(myInvokeCommand, nodeModuleInfo);
    }

    /**
     * 节点执行
     *
     * @param header 请求头,按需使用
     * @param params 请求体
     */
    @Override
    public Pair<List<FieldInfo>, List<JSONObject>> call(Map<String, String> header, JSONObject params) {
        // 获取bean
        Object bean = SpringUtil.findSpringBean(header, params);
        // 获取方法
        Method method = findInvokeMethod(bean, header, params);
        try {
            String jsonString = JSON.toJSONString(method.invoke(bean));
            return dealStrResult(jsonString);
        } catch (IllegalAccessException e) {
            LogUtil.error(e);
            // 报错问题解决
        } catch (InvocationTargetException e) {
            LogUtil.error(this, e);
            // 报错问题解决
        }
        return null;
    }

}

```

### 3. 协议处理器实现

根据不同协议实现相应的处理器：

#### MySQL 协议处理器

```java

@Component
public class MyMysqlProtofuseHandler extends AbstractMysqlProtofuseHandler {
    // 实现抽象方法
}
```

#### HTTP 协议处理器

```java

@Component
public class MyHttpProtofuseHandler extends AbstractHttpProtofuseHandler {
    // 实现抽象方法
}
```

### 4. 配置和部署

根据实际需求配置应用参数，构建并部署您的应用。

## 项目结构说明

```

protofuse-framework/
├── usher-protofuse-call-node        # 执行节点模块（需实现）
├── usher-protofuse-common           # 公共模块
├── usher-protofuse-plan             # SQL解析执行计划模块
├── usher-protofuse-protocol         # 协议实现模块
│   ├── usher-protofuse-protocol-core   # 协议核心
│   ├── usher-protofuse-protocol-mysql  # MySQL协议实现
│   └── usher-protofuse-protocol-http   # HTTP协议实现
└── usher-protofuse-spring           # Spring集成模块
├── usher-protofuse-mysql-spring-boot-starter  # MySQL Spring Boot Starter
└── usher-protofuse-http-spring-boot-starter   # HTTP Spring Boot Starter
```

## 开发示例

### 创建基于 MySQL 协议的应用

1. 创建 Spring Boot 项目
2. 添加依赖：

```xml

<dependency>
    <groupId>top.uhyils.usher</groupId>
    <artifactId>usher-protofuse-mysql-spring-boot-starter</artifactId>
    <version>2.1.0.11.usher-SNAPSHOT</version>
</dependency>
```

3. 实现处理器：

```java

@Component
public class MyMysqlHandler extends AbstractMysqlProtofuseHandler {

    @Override
    protected NodeModuleInfo findByDatabaseAndTable(String database, String table) {
        // 实现逻辑
        return null;
    }

    // 实现其他抽象方法...
}
```

4. 配置 application.yml：

```yaml
usher:
  protofuse:
    mysql-port: 3306
```

5. 启动应用并测试连接

[模块详解](modules.md) | [协议支持](protocols.md)

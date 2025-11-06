# 模块详解

Protofuse 框架由多个模块组成，每个模块承担特定的功能。

## 核心模块

### usher-protofuse-common

公共模块，提供基础工具类和通用实体。

主要包含：

- 常量定义 ([ProtofuseContent](../../usher-protofuse-common/src/main/java/top/uhyils/usher/common/content/ProtofuseContent.java))
- 异常定义 ([ProtofuseException](../../usher-protofuse-common/src/main/java/top/uhyils/usher/common/exception/ProtofuseException.java), [CallNodeException](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/exception/CallNodeException.java))
- 通用实体类 ([ModuleDTO](../../usher-protofuse-common/src/main/java/top/uhyils/usher/common/pojo/ModuleDTO.java), [FieldInfo](../../usher-protofuse-common/src/main/java/top/uhyils/usher/common/pojo/FieldInfo.java) 等)
- 工具类 ([HttpUtil](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/util/HttpUtil.java) 等)

### usher-protofuse-protocol

协议处理模块，负责接收和解析各种协议请求。

#### usher-protofuse-protocol-core

协议核心模块，定义协议处理的基础接口和抽象类。

#### usher-protofuse-protocol-http

HTTP 协议实现模块，基于 Netty 实现。

主要类：

- [HttpProtofuseHandler](../../usher-protofuse-spring/usher-protofuse-http-spring-boot-starter/src/main/java/top/uhyils/usher/http/HttpProtofuseHandler.java): HTTP 协议处理器接口
- [AbstractHttpProtofuseHandler](../../usher-protofuse-spring/usher-protofuse-http-spring-boot-starter/src/main/java/top/uhyils/usher/http/AbstractHttpProtofuseHandler.java): HTTP 协议处理器抽象实现

依赖：

- `io.netty:netty-all`
- `commons-io:commons-io`
- `org.apache.commons:commons-lang3`

#### usher-protofuse-protocol-mysql

MySQL 协议实现模块，基于 Netty 实现。

### usher-protofuse-call-node

执行节点模块，定义执行节点接口和相关实现。

核心接口和类：

- [CallNode](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/call/CallNode.java): 执行节点接口
- [AbstractLeafCallNode](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/call/AbstractLeafCallNode.java): 叶子节点抽象实现
- [CallInfo](../../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/CallInfo.java): 调用信息封装

### usher-protofuse-plan

SQL 解析和执行计划模块。

功能：

- SQL 解析 ([PlanUtil](../../usher-protofuse-plan/src/main/java/top/uhyils/usher/plan/util/PlanUtil.java))
- 执行计划生成和优化
- JSON 工具 ([JSONUtil](../../usher-protofuse-plan/src/main/java/top/uhyils/usher/plan/util/JSONUtil.java))
- 异常处理 ([SqlParseException](../../usher-protofuse-plan/src/main/java/top/uhyils/usher/plan/exception/SqlParseException.java))

### usher-protofuse-spring

Spring 集成模块，提供与 Spring 生态系统的整合。

#### usher-protofuse-mysql-spring-boot-starter

MySQL 协议的 Spring Boot Starter，简化在 Spring Boot 中的使用。

#### usher-protofuse-http-spring-boot-starter

HTTP 协议的 Spring Boot Starter。

配置类：

- [ProtofuseHttpConfiguration](../../usher-protofuse-spring/usher-protofuse-http-spring-boot-starter/src/main/java/top/uhyils/usher/http/ProtofuseHttpConfiguration.java): HTTP 协议配置

[开发指南](development.md) | [协议支持](protocols.md)

# Protofuse 框架文档

欢迎使用 Protofuse 框架文档。Protofuse 是一个多协议融合的数据库中间件框架，需要开发者根据具体业务需求进行二次开发才能使用。

## 目录结构

- [框架介绍](#框架介绍)
- [核心概念](#核心概念)
- [开发指南](developer-guide/development.md)
- [模块详解](developer-guide/modules.md)
- [协议支持](developer-guide/protocols.md)
- [扩展开发](developer-guide/extension.md)
- [配置说明](configuration/config-guide.md)

## 框架介绍

### 简单介绍

Protofuse 是一个智能化协议转换与适配框架，致力于简化多协议服务的开发与集成。该框架通过统一的抽象层，将业务逻辑、接口调用或数据操作无缝转换为标准协议（如 MySQL、HTTP 等），使开发者能够以最小的成本在现有项目中集成多协议服务能力。

### 详细介绍

Protofuse 是一个高度灵活的协议适配框架，专为解决现代应用系统中多协议集成复杂性而设计。与传统的独立中间件不同，Protofuse 以内嵌框架的形式深度集成到应用系统中，为应用提供强大的协议转换和适配能力。

#### 核心设计理念

Protofuse 的核心理念是"一次实现，多协议访问"。框架通过抽象化的 [CallNode](../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/call/CallNode.java) 接口，让开发者只需关注业务逻辑的实现，而无需关心具体的协议细节。无论是数据库查询、业务接口调用还是其他数据操作，都可以通过实现 [CallNode](../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/call/CallNode.java) 接口来定义，并由框架自动转换为多种标准协议供外部访问。

#### 协议转换能力

框架最核心的价值在于其强大的协议转换能力。开发者可以通过简单的配置，将任意业务逻辑发布为：

- MySQL 协议接口：通过标准 MySQL 客户端访问业务逻辑
- HTTP 协议接口：通过 RESTful API 访问服务
- 未来还将支持更多协议（如 Dubbo、gRPC 等）

这种能力使得原本只能通过特定方式访问的内部逻辑，可以轻松地通过多种标准协议进行访问，大大提高了系统的可集成性和可访问性。

#### 类低代码特性

Protofuse 具备类低代码平台的易用性特征。通过实现预定义的接口和配置元数据，开发者可以快速将业务逻辑发布为标准化服务，而无需编写复杂的协议处理代码。这种模式既保持了低代码平台的快速开发优势，又避免了完全依赖配置的局限性，提供了代码级的灵活性和控制能力。

#### 统一监控与管理

所有通过 Protofuse 框架发布的服务都具备统一的监控和管理能力。框架内置了完整的调用链追踪、性能监控和异常处理机制，使得服务的运行状态可以被统一监控和管理，便于系统的运维和问题排查。

#### 分布式处理能力

框架内置了分布式查询执行计划模块，能够处理复杂的分布式查询场景。通过 `Plan` 模块，框架可以解析和优化 SQL 查询，并生成高效的分布式执行计划，支持跨多个数据源的联合查询。

#### 高性能网络通信

基于 Netty 构建的高性能网络通信层，确保了框架在处理高并发请求时的稳定性和性能表现。无论是 MySQL 协议还是 HTTP 协议，都能提供优异的网络通信性能。

#### 模块化架构设计

框架采用模块化设计，各个功能模块（协议处理、执行计划、调用节点等）相互解耦，开发者可以根据实际需求选择性地使用和扩展相关模块，避免不必要的依赖和复杂性。

#### Spring Boot 深度集成

通过 Spring Boot Starter 机制，框架与 Spring 生态系统实现了深度集成。开发者可以通过简单的依赖引入和配置，快速在 Spring Boot 应用中集成 Protofuse 框架，享受 Spring 生态的便利性。

Protofuse 框架不仅是一个协议适配工具，更是现代应用系统构建多协议服务能力的理想选择。它将复杂的协议处理细节封装在框架内部，让开发者能够专注于业务逻辑的实现，同时获得多协议访问、统一监控和高性能通信等强大能力。

## 核心概念

### 执行节点 (CallNode)

执行节点是业务逻辑的载体，开发者需要实现 、[CallNode](../usher-protofuse-call-node/src/main/java/top/uhyils/usher/node/pojo/call/CallNode.java) 接口来处理具体业务逻辑。

### 协议处理 (Protocol)

协议模块负责接收和解析不同协议的请求，框架已内置 MySQL 和 HTTP 协议支持。

### 执行计划 (Plan)

执行计划模块负责 SQL 解析和执行计划生成。

### Spring 集成

提供 Spring Boot Starter，简化与 Spring 生态的集成。

## Protofuse 框架调用流程图

```mermaid
graph TD
    A[客户端请求] --> B[协议解析模块]
    B --> C{协议解析}
    C -->|MySQL协议| D[MySQL协议解析]
    C -->|HTTP协议| E[Http协议解析]
    C -->|其他协议| F[其他自定义协议解析]
    D --> G[SQL生成]
    E --> G
    F --> G
    G --> H[执行计划模块]
    H --> J{SQL解析与计划生成}
    J --> K[业务执行（CallNode）模块]
    K --> L{业务逻辑执行}
    L --> M[具体业务实现]
    M --> N[结果处理]
    N --> O[Protocol模块]
    O --> P{协议封装}
    P --> Q[客户端响应]

    style D fill:#e1f5fe
    style E fill:#e1f5fe
    style F fill:#e1f5fe
    style G fill:#fff3e0
    style H fill:#f3e5f5
    style J fill:#f3e5f5
    style M fill:#e8f5e8
    style K fill:#e8f5e8

    classDef protocolModule fill:#e1f5fe,stroke:#333;
    classDef sqlModule fill:#fff3e0,stroke:#333;
    classDef planModule fill:#f3e5f5,stroke:#333;
    classDef callNodeModule fill:#e8f5e8,stroke:#333;

```

### 流程详细说明

#### 1. 协议接收与解析

- 客户端通过不同协议（MySQL、HTTP等）发送请求
- `Protocol` 模块中的 `MySQLProtocol`、`HttpProtocol` 等具体实现类接收并解析请求
- **核心目标**：将各种协议请求统一转换为标准SQL语句

#### 2. SQL标准化处理

- 所有协议解析器都将协议特定格式转换为统一的SQL格式
- 生成的标准SQL作为后续处理的统一输入
- 确保不同协议间处理的一致性和统一性

#### 3. 执行计划生成

- `Plan` 模块接收标准化SQL语句
- 进行SQL语法解析和语义分析
- 生成 `ExecutionPlan` 执行计划，确定执行路径和需要调用的 [CallNode](file://D:\share\usher-protofuse\usher-protofuse-call-node\src\main\java\top\uhyils\usher\node\pojo\call\CallNode.java#L17-L51)

#### 4. 业务逻辑执行

- 根据执行计划调用相应的 [CallNode](file://D:\share\usher-protofuse\usher-protofuse-call-node\src\main\java\top\uhyils\usher\node\pojo\call\CallNode.java#L17-L51) 实现
- [CallNode](file://D:\share\usher-protofuse\usher-protofuse-call-node\src\main\java\top\uhyils\usher\node\pojo\call\CallNode.java#L17-L51) 处理具体业务逻辑，访问数据存储
- 执行结果按执行计划要求进行处理和组装

#### 5. 响应返回

- 将处理结果按原始协议格式封装
- 通过对应协议处理器返回给客户端

### 核心设计思想

Protofuse框架采用**协议无关性**设计：

- 所有协议最终都转换为标准SQL进行统一处理
- 业务逻辑基于统一SQL接口开发，无需关心具体协议细节
- 实现了良好的扩展性和维护性
-

## 开发准备

1. 克隆项目源码
2. 根据业务需求选择合适的模块进行开发
3. 实现必要的接口和抽象类
4. 配置相关参数
5. 构建和部署您的应用

[下一步: 开发指南](developer-guide/development.md)



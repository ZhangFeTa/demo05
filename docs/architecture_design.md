# 企业级 Java 基础设施架构设计文档

## 1. 项目概览
本项目旨在构建一个基于 Spring Boot 3.x + Spring Cloud 2023.x 的高可用、可扩展的企业级 Java 基础设施。项目采用微服务架构，涵盖权限管理、文件存储、网关路由、配置中心等核心模块，并严格遵循生产级架构规范。

## 2. 技术栈
- **语言与框架**: Java 17+, Spring Boot 3.3.x, Spring Cloud 2023.x
- **持久层**: MyBatis-Plus 3.5.x, MySQL 8.0 (主从复制, 读写分离)
- **缓存与中间件**: Redis 7.0 (哨兵模式), Redisson, Redisson
- **文件存储**: MinIO / Aliyun OSS (双维度分离: 存储路径与访问域名)
- **安全与权限**: Spring Security, JWT, RBAC, Data Permission Interceptor
- **微服务治理**: Nacos (注册与配置中心), Sentinel (限流熔断), Seata (分布式事务)
- **观测性**: Micrometer-Prometheus, Zipkin (链路追踪), ELK (日志收集)
- **测试与质量**: JUnit 5, Testcontainers (MinIO), Spotless (代码风格), SpotBugs, PMD, CheckStyle
- **交付与部署**: Docker, Kubernetes, Makefile, Docker Compose

## 3. 核心架构设计

### 3.1 演进式架构 (Modular Monolith First)
为了追求 AI 时代极速的开发效率与启动速度，本项目采用**模块化单体 (Modular Monolith)** 架构。
- **物理隔离**：所有的业务逻辑（Auth, File 等）统一在 `application` 模块中，按 `Package` 进行领域隔离（`com.example.app.auth`, `com.example.app.file`）。
- **Spring Modulith**：引入 Modulith 依赖，在测试期强校验模块间的边界，严禁循环依赖。
- **本地通信**：模块间通过接口定义、DTO 传输以及 Spring `ApplicationEvent` 实现解耦，不使用 HTTP/Feign。
- **Cloud-Ready**：当业务规模扩大需要微服务化时，可以轻松将某个 Package 抽出为独立的 Spring Boot 服务并接入 Nacos。
- **启动优化**：单模块化设计让启动时间优化至 2-5 秒。

### 3.2 领域驱动与数据隔离 (Repository 模式)
- **屏蔽 MyBatis-Plus**：引入 `Repository` 层。`Service` 层只允许调用 `UserRepository` 的方法，**严禁**直接操作 `Mapper` 或拼装 `QueryWrapper`。
- **DTO 强制转换**：Controller 仅接受和返回 `DTO/VO`，严禁将 `Entity` 外泄到表现层。

### 3.3 文件上传系统 (File-Service)
- **上传流程**:
  1. 前端请求 `file-service` 获取预签名 URL (TTL=300s)。
  2. 前端直传 OSS/MinIO。
  3. 上传成功后，前端回调 `file-service` 写入元数据。
- **物理分离与逻辑隔离**:
  - **存储路径**: `bucket + yyyy/MM/dd/fileKey`。
  - **访问域名**: CDN 域名与内网上传域名完全分离。
- **性能与可靠性**:
  - **秒传**: 通过 MD5 校验文件是否已存在。
  - **重试机制**: `RetryTemplate` 自动重试 3 次。
  - **限流**: Sentinel (QPS=500/节点)。

### 3.4 网关设计 (Gateway)
- **统一鉴权**: 解析 JWT 为 `LoginUser` 存入请求头。
- **熔断与限流**: 基于 Sentinel 的网关限流与熔断规则。
- **文档聚合**: Knife4j 聚合各微服务 Swagger 文档。
- **跨域配置**: 全局 CORS 处理。

### 3.5 观测性与异常规范
- **日志规范**: SLF4J + Logback + MDC (注入 traceId)。
- **链路追踪**: Micrometer + Zipkin，抽样率 10%。
- **异常处理**: `@RestControllerAdvice` 捕获自定义异常 (`BizException`, `SysException`)。
- **响应对象**: 标准 `R<T>` (code, msg, data, traceId)。

## 4. 交付清单
- **源码**: 包含完整的 Java 代码、配置文件。
- **SQL**: 初始化脚本 (数据库、表、索引、超级管理员账号)。
- **自动化脚本**: `make up`, `make test`, `make down`。
- **压测报告**: 包含登录、文件上传接口的单机 TPS 与延迟。
- **部署文档**: Docker Compose 与 K8s Manifests。

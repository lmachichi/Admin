[🇬🇧 English](../README.md) |
[🇫🇷 Français](../README_FR.md) |
[🇧🇷 Português](README_PT.md) |
[🇪🇸 Español](README_ES.md) |
[🇨🇳 中文](README_ZH.md) |
[🇷🇺 Русский](README_RU.md) |
[🇸🇦 العربية](README_AR.md)

# FINTECH SaaS

**金融管理 SaaS 平台**

FINTECH SaaS 是一个多租户金融管理平台，旨在帮助个人和企业通过安全、可扩展的应用程序管理财务业务。

本项目使用 Java 和 Spring Boot 开发，采用模块化架构，重点关注安全性、可维护性和可扩展性。

---

## 1. 项目概述

FINTECH SaaS 旨在提供一个集中式平台，用于管理各类金融活动。

该平台支持多个企业（租户）使用同一个系统，同时保持各自用户账户和数据的逻辑隔离。

### 主要目标

- 管理用户和身份验证。
- 管理金融账户。
- 跟踪收入和支出。
- 管理金融交易。
- 监控财务状况。
- 提供财务仪表板和报表。
- 支持 SaaS 订阅商业模式。

---

## 2. 技术栈

| 技术 | 用途 |
|---|---|
| Java 25 | 后端编程语言 |
| Spring Boot 4.1.1 | 后端框架 |
| Spring Data JPA | 数据持久化 |
| Hibernate | 对象关系映射（ORM） |
| MySQL | 关系型数据库 |
| Maven | 依赖管理 |
| Spring Security | 应用程序安全 |
| JWT | 身份验证 |
| BCrypt | 密码哈希 |
| JUnit 5 | 单元测试 |
| Mockito | 模拟对象测试 |
| Postman | API 测试 |
| Git | 版本控制 |

### 前端（计划中）

- HTML5
- CSS3
- 原生 JavaScript
- Bootstrap

### 移动应用程序（计划中）

- Java
- Android XML

---

## 3. 系统架构

本应用采用模块化单体架构，并遵循职责分离原则。

### 主要层次

```text
FINTECH
│
├── API
│   └── 控制器、DTO 和 REST 接口
│
├── Application
│   └── 服务和应用程序逻辑
│
├── Domain
│   └── 实体和业务规则
│
└── Infrastructure
    └── Repository 和数据库访问
```

### 主要模块

| 模块 | 职责 |
|---|---|
| Auth | 用户身份验证 |
| Users | 用户管理 |
| Tenants | 企业管理 |
| Security | 身份验证和授权 |
| Accounts | 金融账户管理 |
| Transactions | 金融交易 |
| Categories | 收入和支出类别 |
| Budgets | 预算管理 |
| Dashboard | 财务总览 |

---

## 4. 项目结构

```text
FINTECH/
│
├── docs/
│   ├── architecture.md
│   ├── authentication.md
│   ├── users.md
│   ├── security.md
│   └── database.md
│
├── src/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
├── README_FR.md
├── README_PT.md
├── README_ES.md
├── README_ZH.md
├── README_RU.md
└── README_AR.md
```

---

## 5. 功能

### 已开发功能

- [x] 用户管理基础结构。
- [x] 用户身份验证（登录）。
- [x] JWT 令牌生成。
- [x] 用户 DTO。
- [x] User Service。
- [x] User Repository。
- [x] User Controller。
- [x] 初步自动化测试。
- [x] 使用 Postman 测试 API。

### 开发中 / 计划中的功能

- [ ] 完整的安全配置。
- [ ] 完整的租户数据隔离。
- [ ] 角色和权限管理。
- [ ] 密码找回。
- [ ] 邮箱验证。
- [ ] 金融账户。
- [ ] 收入管理。
- [ ] 支出管理。
- [ ] 金融交易。
- [ ] 分类管理。
- [ ] 预算管理。
- [ ] 财务仪表板。
- [ ] 财务报表。
- [ ] SaaS 订阅管理。
- [ ] Web 应用程序。
- [ ] Android 应用程序。

---

## 6. 多租户架构

FINTECH SaaS 使用共享数据库架构。

每个企业都有一个唯一标识符，称为 `tenant_id`。

业务数据与对应的租户关联。

这种架构允许多个企业使用同一个应用程序，同时保持各自数据的逻辑隔离。

### 主要原则

- 每个租户拥有自己的用户。
- 每个租户只能访问获得授权的数据。
- 数据库查询必须遵守租户边界。
- 后端负责执行租户隔离。

---

## 7. 身份验证与安全

身份验证系统使用 JSON Web Token（JWT）。

### 身份验证流程

```text
客户端
  |
  v
POST /api/auth/login
  |
  v
验证登录凭据
  |
  v
生成 JWT
  |
  v
返回访问令牌
  |
  v
访问受保护资源
```

### 安全原则

- 使用 BCrypt 对密码进行哈希处理。
- 基于 JWT 的身份验证。
- 保护 REST 接口。
- 按租户隔离数据。
- 使用环境变量管理敏感配置。
- 在生产环境中使用 HTTPS。

---

## 8. 数据库

本项目使用 MySQL 作为关系型数据库管理系统。

MySQL HeatWave 是计划使用的云数据库环境。

### 主要实体

- Tenant
- User
- Account
- Category
- Transaction

随着新金融模块的开发，数据库架构将逐步扩展。

---

## 9. 安装与运行

### 环境要求

- Java JDK 25。
- Maven Wrapper。
- MySQL。
- IntelliJ IDEA（推荐）。
- Postman（用于 API 测试）。

### 克隆仓库

```bash
git clone YOUR_REPOSITORY_URL
cd FINTECH
```

### 配置环境变量

```properties
DB_URL=jdbc:mysql://localhost:3306/fintech
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your_secret_key
```

这些值必须在环境中配置，不得作为敏感信息提交到 Git。

### 编译并运行测试

在 Windows 中：

```powershell
.\mvnw.cmd clean verify
```

### 启动应用程序

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

也可以运行生成的 JAR 文件：

```powershell
java -jar target/fintech.jar --spring.profiles.active=local
```

实际 JAR 文件名必须与 `pom.xml` 中的配置一致。

---

## 10. API 测试

使用 Postman 测试 REST API 接口。

身份验证接口示例：

```http
POST /api/auth/login
```

用户接口示例：

```http
GET /api/users
```

访问受保护接口时，需要提供以下请求头：

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

请参考 API 控制器，了解目前已经实现的接口。

---

## 11. 技术文档

技术文档位于 `docs/` 目录中。

| 文件 | 描述 |
|---|---|
| architecture.md | 应用程序架构 |
| authentication.md | 身份验证和 JWT |
| users.md | 用户管理 |
| security.md | 安全原则 |
| database.md | 数据库架构 |

---

## 12. 项目开发路线图

### 阶段 1 — 基础建设

- 项目配置。
- 模块化架构。
- 多租户基础结构。
- 用户管理。
- 身份验证。
- 安全配置。

### 阶段 2 — 财务管理

- 金融账户。
- 收入管理。
- 支出管理。
- 金融交易。
- 分类管理。

### 阶段 3 — 财务分析

- 财务仪表板。
- 财务统计。
- 图表。
- 财务报表。
- 预算管理。

### 阶段 4 — SaaS 平台

- 订阅管理。
- 免费和高级套餐。
- 支付集成。
- 租户管理。

### 阶段 5 — 应用程序

- Web 应用程序。
- Android 应用程序。
- 云端部署。
- CI/CD 自动化流水线。

---

## 13. 开发理念

本项目采用渐进式开发方式，优先完成经过测试的完整功能。

每项功能应根据需要包含：

1. Domain
2. Repository
3. Service
4. Controller
5. DTO 和数据验证
6. 单元测试和集成测试
7. API 测试
8. 技术文档

目标是保持代码整洁、易于理解、易于维护且安全可靠。

---

## 14. 项目状态

**状态：** 正在积极开发

**版本：** 0.1.0

**后端：** Java 25 + Spring Boot

**数据库：** MySQL

**架构：** 模块化单体架构

---

## 15. 许可证

本项目目前处于私人开发阶段。

许可证和分发条款将在以后确定。
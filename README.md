# Tlias 教学管理辅助系统

基于 Spring Boot + MyBatis + MySQL 的教学管理后台，采用 Maven 多模块结构，后端提供 RESTful 接口，实现部门、员工、班级、学员的管理功能与登录鉴权。仓库同时提供配套前端页面资源，可直接下载使用。

<p>
<img src="https://img.shields.io/badge/Java-17-blue" alt="Java 17">
<img src="https://img.shields.io/badge/SpringBoot-3.x-brightgreen" alt="Spring Boot">
<img src="https://img.shields.io/badge/MyBatis-3.x-red" alt="MyBatis">
<img src="https://img.shields.io/badge/MySQL-8.0-orange" alt="MySQL">
<img src="https://img.shields.io/badge/Maven-3.6+-yellow" alt="Maven">
</p>

## 功能一览

| 模块 | 功能说明 |
| --- | --- |
| 登录鉴权 | 账号密码登录，签发 JWT 令牌；拦截器统一校验，未登录请求返回 401 |
| 部门管理 | 部门列表查询、新增、修改、删除，含名称重复与关联员工的校验 |
| 员工管理 | 员工分页条件查询、新增、编辑、删除，头像上传，工作经历维护 |
| 班级管理 | 班级增删改查、分页查询 |
| 学员管理 | 学员信息增删改查、分页条件查询 |
| 数据统计 | 员工职位人数、员工性别分布等报表数据接口 |

## 技术栈

| 分类 | 技术 |
| --- | --- |
| 基础框架 | Spring Boot、Spring MVC |
| 持久层 | MyBatis、PageHelper 分页插件 |
| 数据库 | MySQL 8.0 |
| 认证鉴权 | JWT（jjwt）、HandlerInterceptor 拦截器、ThreadLocal 上下文传递 |
| 接口文档 | Knife4j（Swagger / OpenAPI） |
| 构建工具 | Maven 多模块，父工程统一管理依赖版本 |
| 其他 | Lombok、全局异常处理器、统一响应封装 `Result` |

## 项目结构

```text
tlias-project
├── tlias-parent                 # 父工程：统一依赖版本、聚合子模块
├── tlias-pojo                   # 实体模块：Entity / DTO / VO
├── tlias-utils                  # 工具模块：JWT 工具、当前用户上下文、统一返回结果、异常类
├── tlias-web-management         # 主服务模块：Controller / Service / Mapper / 配置 / 拦截器
├── tlias-web-front              # 前端页面资源（课程提供，可直接打开或部署使用）
├── deploy                       # 部署相关：Nginx 配置、启动与部署说明
│   └── nginx.conf               # 前端静态资源托管与接口反向代理配置
├── doc                          # 项目文档：接口说明、数据库设计
├── sql
│   └── tlias.sql                # 建库建表与初始化数据脚本
├── .gitignore
└── README.md
```

Nginx 用于托管前端页面并把 `/api` 请求转发到后端服务，配置文件位于 `deploy/nginx.conf`；Nginx 程序本体体积较大，未纳入版本管理，需要时按部署说明自行下载对应版本。

模块职责划分：pojo 只放数据结构，utils 只放通用工具能力，web 模块承载全部业务逻辑，避免循环依赖。

## 环境要求

| 依赖 | 版本要求 | 说明 |
| --- | --- | --- |
| JDK | 17 及以上 | 编译与运行后端 |
| Maven | 3.6 及以上 | 依赖管理与打包 |
| MySQL | 8.0 | 存储业务数据 |
| IntelliJ IDEA | 2022 及以上 | 推荐开发工具 |
| 浏览器 | Chrome / Edge | 访问前端页面与接口文档 |

> 前端为课程提供的静态页面资源，无需 Node.js 环境，直接用浏览器打开或放到服务器上访问即可。

## 数据库设计

数据库名 `tlias`，主要数据表如下：

| 表名 | 说明 | 关键字段 |
| --- | --- | --- |
| `dept` | 部门 | `id`、`name`、`create_time`、`update_time` |
| `emp` | 员工 | `id`、`username`、`password`、`name`、`gender`、`dept_id`、`job`、`entry_date`、`image` |
| `emp_expr` | 员工工作经历 | `id`、`emp_id`、`begin`、`end`、`company`、`job` |
| `clazz` | 班级 | `id`、`name`、`room`、`begin_date`、`end_date`、`master_id`、`subject` |
| `student` | 学员 | `id`、`name`、`no`、`gender`、`phone`、`degree`、`clazz_id`、`id_card` |

表关系：`emp` 与 `emp_expr` 一对多，`dept` 与 `emp` 一对多，`clazz` 与 `student` 一对多。

## 核心实现要点

### 1. JWT + 拦截器实现登录鉴权

登录成功后由后端签发 JWT，前端后续请求在请求头 `token` 中携带令牌。自定义拦截器统一拦截业务接口，解析并校验令牌，校验失败直接返回未登录状态，避免在每个 Controller 中重复判断。

```java
String token = request.getHeader("token");
if (!StringUtils.hasLength(token)) {
    response.setStatus(401);
    return false;
}
try {
    jwtUtils.parseJwt(token);
} catch (Exception e) {
    response.setStatus(401);
    return false;
}
return true;
```

### 2. ThreadLocal 传递当前登录用户

拦截器解析令牌后，将当前登录员工信息存入 `ThreadLocal`，Service 层可直接获取操作人，无需层层传参；请求结束时在 `afterCompletion` 中调用 `remove()`，避免线程复用造成数据串号与内存泄漏。

### 3. 全局异常处理与统一返回格式

使用 `@RestControllerAdvice` 集中捕获业务异常、数据库异常与参数校验异常，统一封装为 `Result{code, msg, data}` 返回。前端只需判断 `code`，接口结构保持一致；业务校验失败通过自定义 `BusinessException` 抛出，由异常处理器统一转换。

### 4. 分页查询统一封装

使用 PageHelper 在 Mapper 层完成物理分页，Service 层转换为 `PageResult{total, rows}` 返回，前端分页组件直接对接，各查询接口的分页逻辑保持一致。

## 说明

本项目为跟随黑马程序员 Tlias 教学管理系统课程完成的学习项目，业务需求与前端页面资源由课程提供，后端代码在课程内容基础上自行编写、调试与整理，仓库中的资源仅用于学习交流。

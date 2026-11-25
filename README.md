# Tlias 教学管理系统

基于 SpringBoot 的多模块后端管理项目，实现员工、部门管理等功能。

## 技术栈
- Java
- Spring Boot
- Maven 多模块
- MySQL
- MyBatis
- 阿里云 OSS（文件上传，需自行配置密钥）

## 模块说明
- tlias-parent：父工程，统一管理依赖版本
- tlias-pojo：实体类
- tlias-utils：工具类
- tlias-web-management：web 主模块，接口、业务逻辑

## 运行步骤
1. 在 MySQL 中创建 tlias 数据库，执行 tlias.sql 初始化表与基础数据
2. 修改 application.yml 中数据库账号密码
3. 刷新 Maven 依赖，启动 TliasWebManagementApplication
4. 测试接口

## 备注
OSS 相关配置需要自行申请阿里云替换，密钥配置到本机环境变量。
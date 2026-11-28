# 校园二手交易平台 (Campus-Second-Hand-Platform)

## 项目简介
本项目是基于 JavaEE8 (javax.*) 开发的一个简易校园二手交易平台。

## 技术栈
- 后端：JavaEE8, Servlet, JSP, JSTL, JDBC
- 服务器：Apache Tomcat 9.0.124
- 数据库：MySQL 8.0
- 开发工具：IntelliJ IDEA, Maven

## 核心功能
1. 用户登录与注销（基于 Session 与 Filter 拦截）
2. 商品列表展示
3. 发布二手商品

## 运行指南
1. 在 MySQL 中新建数据库 `javaee_exp2` 或 `javaee_exp7_new`。
2. 导入项目根目录下的 SQL 脚本。
3. 修改 `DBUtil.java` 中的数据库密码。
4. 使用 Maven 打包为 WAR 文件，放入 Tomcat 的 `webapps` 目录下启动。

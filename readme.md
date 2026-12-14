# 学生信息管理系统

使用 Servlet + JSP 搭建的一个简单的学生信息管理系统，覆盖学院与班级、科目、考试、成绩等信息的维护。

## 基本信息

开发语言： Java 11

开发环境： IntelliJ IDEA 2022.1.4 (Community Edition)

服务器： Apache Tomcat 9.0.45

数据库： SQLite 3.46.0

## 功能

系统按用户类型划分权限：

- 系统管理员（`type = 0`）
  - 用户信息管理：新增、改名、删除普通用户
  - 考试科目管理
- 普通用户 / 教师（`type = 1`）
  - 班级信息管理：学院、年级、班级
  - 学生信息管理
  - 考试信息管理
  - 考试成绩录入与查询

数据模型：班级（学院 / 年级 / 班级）、科目、学生、考试、成绩、用户。

## 运行步骤

1. 准备好 Java + IDEA + Tomcat + SQLite 环境。
2. 在 IDEA 中安装 SmartTomcat 插件。
3. 配置，运行。

## 演示数据

`resources/data.db` 与 `resources/back.sql` 内容一致，可直接用于演示；账户初始密码均为 `123456`，以 PBKDF2-HMAC-SHA256 加盐哈希存储。

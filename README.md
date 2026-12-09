# 🔐 LoginDemo — Java Servlet + JSP + MySQL 用户登录系统

[![Java](https://img.shields.io/badge/Java-8+-ED8B00.svg?logo=openjdk&logoColor=white)](./pom.xml)
[![Servlet](https://img.shields.io/badge/Servlet-4.0-007396.svg)](./src/main/java/org/example/login/LoginServlet.java)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1.svg?logo=mysql&logoColor=white)](./sql/init.sql)
[![Tomcat](https://img.shields.io/badge/Tomcat-9.0-F8DC75.svg?logo=apachetomcat&logoColor=black)](./pom.xml)
[![License: MIT](https://img.shields.io/badge/License-MIT-10b981.svg)](./LICENSE)

> **作者**：Mr.Rong ｜ **开源协议**：[MIT License](./LICENSE)

基于 **Java Servlet 4.0 + JSP + JDBC (MySQL 8) + Maven** 构建的轻量级 Web 用户登录认证示例项目，包含完整的数据库初始化脚本、预编译防 SQL 注入查询（`PreparedStatement`）以及 Linux Tomcat 9 服务器部署指南。

---

## ✨ 功能特性

- **标准 MVC 分层入门实践**：采用 `JSP 视图层` + `Servlet 控制器` + `JDBC 数据访问工具类` 清晰解耦。
- **防 SQL 注入验证**：使用 `PreparedStatement` 参数化查询验证账号密码，杜绝拼接 SQL 注入风险。
- **全链路 UTF-8 中文支持**：请求、响应与数据库连接统一采用 `UTF-8` 编码。
- **环境变量友好配置**：数据库连接支持通过系统环境变量（`DB_URL`、`DB_USER`、`DB_PASSWORD`）注入，无需硬编码敏感密码。

---

## 📂 项目目录结构

```text
Servlet/
├── pom.xml                                        # Maven 依赖与 WAR 打包配置
├── sql/
│   └── init.sql                                   # MySQL 数据库与测试账号初始化脚本
├── src/main/
│   ├── java/org/example/login/
│   │   ├── DBUtil.java                            # JDBC 数据库连接工具类
│   │   └── LoginServlet.java                      # /login 登录认证 Servlet
│   └── webapp/
│       ├── login.jsp                              # 用户登录表单页（含错误回显）
│       ├── success.jsp                            # 登录成功跳转页
│       └── WEB-INF/web.xml                        # Web 应用部署描述符 (Servlet 4.0)
├── LICENSE                                        # MIT 开源许可证
└── README.md                                      # 项目说明与部署手册
```

---

## 🚀 快速开始

### 1. 环境要求

- **JDK**：1.8 及以上
- **Maven**：3.6+
- **MySQL**：8.0+
- **Servlet 容器**：Apache Tomcat 9.x（注意：本项目使用 `javax.servlet`，请使用 Tomcat 9 而非 Tomcat 10+）

### 2. 初始化数据库

登录本地或服务器 MySQL，执行仓库内的 [`sql/init.sql`](./sql/init.sql) 脚本：

```bash
mysql -u root -p < sql/init.sql
```

脚本会自动创建 `logindb` 数据库、`user` 表，并插入默认测试账号：
- **用户名**：`admin`
- **密　码**：`123456`

### 3. 配置数据库连接

`DBUtil.java` 默认读取以下环境变量（未设置时回退至本地默认参数）：

| 环境变量 | 默认值 | 说明 |
| :--- | :--- | :--- |
| `DB_URL` | `jdbc:mysql://localhost:3306/logindb?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8` | MySQL JDBC 连接串 |
| `DB_USER` | `root` | 数据库用户名 |
| `DB_PASSWORD` | `your_password` | 数据库密码（本地运行前请设置环境变量或按需修改） |

### 4. Maven 打包 WAR

```bash
mvn clean package
```

编译完成后会在 `target/` 目录生成 `LoginDemo-1.0-SNAPSHOT.war`。

---

## 🐧 Linux 服务器 Tomcat 9 部署指南

### 1. 上传 WAR 包至服务器

使用 `scp`（或 WinSCP / Xftp 等 SFTP 工具）将打包好的 WAR 文件上传至 Linux 服务器：

```bash
scp target/LoginDemo-1.0-SNAPSHOT.war root@<your-server-ip>:/root/
```

### 2. 部署到 Tomcat `webapps` 目录

```bash
mv /root/LoginDemo-1.0-SNAPSHOT.war /usr/local/tomcat9/webapps/
ls -lh /usr/local/tomcat9/webapps/
```

### 3. 重启 Tomcat 服务

```bash
# 方式一：使用 Tomcat 自带启停脚本（可在启动前 export DB_PASSWORD=xxx）
/usr/local/tomcat9/bin/shutdown.sh
sleep 3
/usr/local/tomcat9/bin/startup.sh

# 方式二：若已配置 systemd 服务
systemctl restart tomcat
```

### 4. 验证访问

等待 Tomcat 自动将 WAR 包解压为 `LoginDemo-1.0-SNAPSHOT/` 目录后，浏览器访问：

```text
http://<your-server-ip>:8080/LoginDemo-1.0-SNAPSHOT/login.jsp
```
*(若服务器自定义了 Tomcat 端口如 `8888`，请替换为实际端口)*

---

## 📄 开源协议

本项目基于 [MIT License](./LICENSE) 开源，Copyright (c) 2026 Mr.Rong。

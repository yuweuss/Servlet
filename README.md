# LoginDemo 部署与上传指南

本指南介绍如何将 `LoginDemo-1.0-SNAPSHOT.war` 上传到 Linux 并部署到 Tomcat，以及如何将项目推送到 GitHub。

---

## 一、采用 SSH 推送项目到 GitHub

在 Windows 上执行以下命令（PowerShell 或 CMD 均可）：

```bash
cd C:\Os_Program\LoginWeb
git init
git remote remove origin 2>$null
git remote add origin git@github.com:yuweuss/Servlet.git
git add .
git commit -m "首次上传Servlet项目"
git branch -M main
git push -u origin main
 ``` 
## 二、上传 WAR 包到 Linux

### ✅ 方法 1（最常用）：使用 WinSCP / Xftp

在 Windows 上配置：

- **主机**：192.168.52.129  
- **用户**：root（或普通用户）  
- **协议**：SFTP  
- **上传目录**：任意目录，例如 `/root/`

### ✅ 方法 2：命令行上传（适合熟悉命令行的用户）

```bash
scp LoginDemo-1.0-SNAPSHOT.war root@192.168.52.129:/root/
 ``` 

## 三、将 WAR 包移动到 Tomcat 的 webapps

在 Linux 服务器执行：
```bash
mv /root/LoginDemo-1.0-SNAPSHOT.war /usr/local/tomcat9/webapps/
```

确认是否上传成功：
```bash
ls /usr/local/tomcat9/webapps
```

输出应包含：
```bash
LoginDemo-1.0-SNAPSHOT.war
```
四、重启 Tomcat（很重要）

方法一：使用 Tomcat 自带脚本
```bash
/usr/local/tomcat9/bin/shutdown.sh
sleep 3
/usr/local/tomcat9/bin/startup.sh
```

方法二：如果已使用 systemd 服务
```bash
systemctl restart tomcat
```
五、确认 WAR 是否自动解压成功

过一会儿执行：
```bash
ls /usr/local/tomcat9/webapps
```

如果看到：
```bash
LoginDemo-1.0-SNAPSHOT/
```

说明部署成功 🎉

访问地址：
```bash
http://192.168.52.129:8888/LoginDemo-1.0-SNAPSHOT/login.jsp
```



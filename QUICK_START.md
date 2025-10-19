# 🚀 快速启动指南

## 一键启动（推荐）

### Windows 系统

1. **启动后端**
   ```cmd
   双击运行: start-backend.bat
   ```

2. **启动前端**（新开一个命令行窗口）
   ```cmd
   双击运行: start-frontend.bat
   ```

### Linux / MacOS 系统

1. **赋予执行权限**
   ```bash
   chmod +x start-backend.sh start-frontend.sh
   ```

2. **启动后端**
   ```bash
   ./start-backend.sh
   ```

3. **启动前端**（新开一个终端）
   ```bash
   ./start-frontend.sh
   ```

## 手动启动

### 步骤 1: 配置数据库

```bash
# 登录MySQL
mysql -u root -p

# 执行SQL脚本
source backend/database/schema.sql

# 或者手动创建
CREATE DATABASE realtime_data CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 步骤 2: 配置后端

编辑 `backend/src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/realtime_data
    username: root
    password: 你的密码
```

### 步骤 3: 启动后端

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### 步骤 4: 安装前端依赖

```bash
# 在项目根目录
npm install
```

### 步骤 5: 启动前端

```bash
npm run dev
```

## 访问应用

打开浏览器访问以下地址：

- **实时监控页面**: http://localhost:5173/#/realtime
- **后端API**: http://localhost:8080/api/sensor/health
- **WebSocket端点**: ws://localhost:8080/ws

## 验证安装

### 1. 检查后端服务

```bash
curl http://localhost:8080/api/sensor/health
```

应该返回: `Real-time data service is running`

### 2. 检查前端服务

浏览器访问: http://localhost:5173/#/realtime

应该看到实时数据监控界面

### 3. 检查WebSocket连接

在实时监控页面右上角应该显示：
- ✅ 已连接（绿色标签）

## 常见问题

### Q1: 端口被占用

**后端端口 8080 被占用**
```bash
# Windows 查找占用端口的进程
netstat -ano | findstr :8080

# Linux/Mac 查找占用端口的进程
lsof -i :8080

# 杀死进程
kill -9 <PID>
```

**前端端口 5173 被占用**

修改 `vite.config.js`：
```javascript
export default defineConfig({
  server: {
    port: 3000  // 改为其他端口
  }
})
```

### Q2: 数据库连接失败

1. 确认MySQL服务已启动
2. 检查用户名和密码是否正确
3. 确认数据库 `realtime_data` 已创建
4. 检查MySQL是否允许localhost连接

```sql
-- 创建用户并授权
CREATE USER 'root'@'localhost' IDENTIFIED BY '密码';
GRANT ALL PRIVILEGES ON realtime_data.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### Q3: Maven 下载依赖慢

配置Maven镜像，编辑 `~/.m2/settings.xml`：

```xml
<mirrors>
  <mirror>
    <id>aliyun</id>
    <mirrorOf>central</mirrorOf>
    <name>Aliyun Maven</name>
    <url>https://maven.aliyun.com/repository/public</url>
  </mirror>
</mirrors>
```

### Q4: npm 安装依赖慢

使用国内镜像：

```bash
# 使用淘宝镜像
npm config set registry https://registry.npmmirror.com

# 或使用 cnpm
npm install -g cnpm --registry=https://registry.npmmirror.com
cnpm install
```

### Q5: WebSocket 连接失败

1. 检查后端是否正常启动
2. 确认防火墙未阻止8080端口
3. 检查浏览器控制台错误信息
4. 尝试清除浏览器缓存

## 默认配置

| 配置项 | 默认值 |
|--------|--------|
| 后端端口 | 8080 |
| 前端端口 | 5173 |
| 数据库 | realtime_data |
| 数据库用户 | root |
| WebSocket端点 | /ws |
| 数据推送频率 | 5秒 |

## 下一步

- 📖 查看完整文档: [README-REALTIME.md](./README-REALTIME.md)
- 🔧 自定义配置: 修改传感器类型和阈值
- 📊 添加图表: 集成ECharts进行数据可视化
- 🔔 告警通知: 添加邮件或短信通知功能

## 技术支持

遇到问题？

1. 查看完整文档
2. 检查日志文件
3. 提交Issue

---

**祝您使用愉快！** 🎉

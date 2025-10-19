# 📊 实时数据显示系统 - 项目总览

## 🎯 项目简介

这是一个完整的**实时数据监控系统**，采用前后端分离架构，实现了基于WebSocket的实时数据推送和可视化展示。

### 核心特性

- ✅ **实时通信**: 基于WebSocket的双向实时数据传输
- ✅ **自动推送**: 后端每5秒自动生成并推送传感器数据
- ✅ **数据持久化**: MySQL数据库存储所有历史数据
- ✅ **响应式界面**: 支持PC和移动端的现代化UI
- ✅ **状态预警**: 自动识别异常数据并触发警告
- ✅ **易于扩展**: 模块化设计，方便添加新功能

## 🏗️ 技术架构

```
┌─────────────────────────────────────────────────────────────┐
│                        前端层 (Vue3)                         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  实时监控    │  │  历史数据    │  │  数据录入    │      │
│  │  (WebSocket) │  │  (REST API)  │  │  (REST API)  │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                            ↕ (HTTP/WebSocket)
┌─────────────────────────────────────────────────────────────┐
│                    后端层 (Spring Boot)                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Controller  │  │   Service    │  │ WebSocket    │      │
│  │  (REST API)  │  │  (业务逻辑)   │  │ (STOMP)      │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
│                            ↕                                 │
│  ┌──────────────┐  ┌──────────────┐                        │
│  │  Repository  │  │  Scheduler   │                        │
│  │  (JPA)       │  │  (定时任务)   │                        │
│  └──────────────┘  └──────────────┘                        │
└─────────────────────────────────────────────────────────────┘
                            ↕ (JDBC)
┌─────────────────────────────────────────────────────────────┐
│                     数据层 (MySQL)                           │
│  ┌────────────────────────────────────────────────┐        │
│  │          sensor_data (传感器数据表)              │        │
│  │  - id (主键)                                     │        │
│  │  - sensor_name (传感器名称)                      │        │
│  │  - value (数值)                                  │        │
│  │  - unit (单位)                                   │        │
│  │  - status (状态)                                 │        │
│  │  - create_time (创建时间)                        │        │
│  └────────────────────────────────────────────────┘        │
└─────────────────────────────────────────────────────────────┘
```

## 📁 项目结构

```
realtime-data-display/
│
├── backend/                              # 后端项目目录
│   ├── src/main/
│   │   ├── java/com/realtime/data/
│   │   │   ├── RealTimeDataApplication.java      # 启动类
│   │   │   ├── config/                           # 配置包
│   │   │   │   ├── WebSocketConfig.java         # WebSocket配置
│   │   │   │   └── CorsConfig.java              # 跨域配置
│   │   │   ├── controller/                       # 控制器包
│   │   │   │   └── SensorDataController.java    # REST API
│   │   │   ├── entity/                           # 实体包
│   │   │   │   └── SensorData.java              # 传感器实体
│   │   │   ├── repository/                       # 数据访问包
│   │   │   │   └── SensorDataRepository.java    # JPA仓库
│   │   │   └── service/                          # 业务逻辑包
│   │   │       └── SensorDataService.java       # 业务服务
│   │   └── resources/
│   │       ├── application.yml                   # 配置文件
│   │       └── application.properties
│   ├── database/
│   │   └── schema.sql                            # 数据库脚本
│   ├── pom.xml                                   # Maven配置
│   └── README.md                                 # 后端文档
│
├── src/                                  # 前端项目目录
│   ├── views/
│   │   └── RealTimeDataView.vue                  # 实时监控页面
│   ├── components/                               # 组件目录
│   ├── router/
│   │   └── index.js                              # 路由配置
│   ├── stores/                                   # 状态管理
│   ├── net/                                      # 网络请求
│   ├── assets/                                   # 静态资源
│   └── main.js                                   # 入口文件
│
├── public/                               # 公共资源
├── node_modules/                         # Node依赖
│
├── start-backend.sh                      # Linux/Mac后端启动脚本
├── start-backend.bat                     # Windows后端启动脚本
├── start-frontend.sh                     # Linux/Mac前端启动脚本
├── start-frontend.bat                    # Windows前端启动脚本
│
├── package.json                          # 前端依赖配置
├── vite.config.js                        # Vite配置
├── .env.example                          # 环境变量示例
│
├── README-REALTIME.md                    # 完整项目文档
├── QUICK_START.md                        # 快速启动指南
└── PROJECT_OVERVIEW.md                   # 项目总览（本文件）
```

## 🚀 快速开始

### 方式一：一键启动（推荐）

**Windows:**
```cmd
1. 双击 start-backend.bat   启动后端
2. 双击 start-frontend.bat  启动前端
```

**Linux/MacOS:**
```bash
1. ./start-backend.sh    启动后端
2. ./start-frontend.sh   启动前端
```

### 方式二：手动启动

详见 [QUICK_START.md](./QUICK_START.md)

## 📚 文档导航

| 文档 | 说明 |
|------|------|
| [README-REALTIME.md](./README-REALTIME.md) | 完整的系统文档，包含详细的API说明和配置指南 |
| [QUICK_START.md](./QUICK_START.md) | 快速启动指南，解决常见问题 |
| [backend/README.md](./backend/README.md) | 后端专项文档 |
| [PROJECT_OVERVIEW.md](./PROJECT_OVERVIEW.md) | 项目总览（本文件） |

## 🎨 功能展示

### 1. 实时监控面板

- **传感器卡片**: 实时显示4种传感器数据
- **状态指示**: 自动识别正常/警告状态
- **动态图表**: 可视化进度条展示
- **连接状态**: 实时显示WebSocket连接状态

### 2. 监控指标

| 传感器 | 范围 | 单位 | 警告条件 |
|--------|------|------|----------|
| 温度传感器 | 20-35 | ℃ | >30℃ |
| 湿度传感器 | 40-80 | % | <30% 或 >70% |
| 气压传感器 | 1000-1050 | hPa | 无 |
| 光照传感器 | 0-1000 | Lux | 无 |

### 3. 历史数据查询

- **数据表格**: 展示最近的历史记录
- **时间排序**: 按创建时间倒序
- **状态标签**: 彩色标签区分状态
- **一键刷新**: 手动更新历史数据

### 4. 手动数据录入

- **自定义传感器**: 支持任意传感器类型
- **实时验证**: 表单数据验证
- **即时推送**: 数据提交后立即推送到所有客户端

## 🔧 技术选型

### 前端技术栈

| 技术 | 版本 | 用途 |
|------|------|------|
| Vue 3 | 3.3.7 | 前端框架 |
| Element Plus | 2.3.14 | UI组件库 |
| Vue Router | 4.2.5 | 路由管理 |
| Pinia | 2.1.7 | 状态管理 |
| Axios | 1.5.1 | HTTP客户端 |
| SockJS Client | 1.6.1 | WebSocket客户端 |
| STOMP.js | 2.3.3 | STOMP协议 |
| Vite | 4.4.9 | 构建工具 |

### 后端技术栈

| 技术 | 版本 | 用途 |
|------|------|------|
| Spring Boot | 3.1.5 | 应用框架 |
| Spring WebSocket | - | WebSocket支持 |
| Spring Data JPA | - | 数据访问 |
| MySQL Connector | - | 数据库驱动 |
| Lombok | - | 代码简化 |
| Maven | - | 构建工具 |

### 数据库

| 技术 | 版本 | 用途 |
|------|------|------|
| MySQL | 8.0+ | 关系型数据库 |

## 🔌 接口说明

### REST API

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/sensor/latest | GET | 获取最新数据 |
| /api/sensor/latest-all | GET | 获取所有传感器最新数据 |
| /api/sensor/add | POST | 添加传感器数据 |
| /api/sensor/health | GET | 健康检查 |

### WebSocket

- **连接端点**: `ws://localhost:8080/ws`
- **订阅主题**: `/topic/data`
- **推送频率**: 每5秒
- **消息格式**: JSON数组

## 📊 数据流程

### 实时数据推送流程

```
1. 后端定时任务触发 (每5秒)
   ↓
2. 生成模拟传感器数据
   ↓
3. 保存到MySQL数据库
   ↓
4. 通过WebSocket推送到所有连接的客户端
   ↓
5. 前端接收数据并更新UI
   ↓
6. 显示在实时监控面板
```

### 手动数据录入流程

```
1. 用户在前端表单填写数据
   ↓
2. 前端调用REST API提交
   ↓
3. 后端验证并保存数据
   ↓
4. 通过WebSocket推送到所有客户端
   ↓
5. 所有用户界面实时更新
```

## 🎯 核心功能实现

### 1. WebSocket实时通信

**后端配置**:
```java
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    // 配置消息代理和端点
}
```

**前端连接**:
```javascript
const socket = new SockJS('http://localhost:8080/ws')
const stompClient = Stomp.over(socket)
stompClient.subscribe('/topic/data', callback)
```

### 2. 定时数据生成

```java
@Scheduled(fixedRate = 5000)
public void generateAndBroadcastData() {
    // 生成并推送数据
}
```

### 3. 数据持久化

```java
@Repository
public interface SensorDataRepository extends JpaRepository<SensorData, Long> {
    // JPA数据访问方法
}
```

## 🔐 安全建议

1. **生产环境配置**
   - 修改数据库默认密码
   - 启用HTTPS
   - 配置防火墙规则

2. **身份认证**
   - 添加JWT令牌验证
   - 实现用户登录系统
   - WebSocket连接认证

3. **数据保护**
   - SQL注入防护
   - XSS攻击防护
   - CSRF防护

## 📈 性能优化

### 后端优化

- ✅ 数据库索引优化
- ✅ HikariCP连接池
- ✅ JPA延迟加载
- ✅ 定时任务异步执行

### 前端优化

- ✅ 组件懒加载
- ✅ 虚拟滚动（大数据量）
- ✅ 防抖节流
- ✅ CSS动画优化

## 🚧 扩展功能建议

### 短期规划

- [ ] 数据图表可视化（ECharts）
- [ ] 数据导出功能（Excel/CSV）
- [ ] 告警规则配置
- [ ] 邮件/短信通知

### 长期规划

- [ ] 用户权限管理
- [ ] 多租户支持
- [ ] 数据分析面板
- [ ] 移动端App
- [ ] 大屏展示模式

## 🐛 故障排查

### 常见问题

1. **WebSocket连接失败**
   - 检查后端服务是否启动
   - 验证端口是否被占用
   - 查看浏览器控制台错误

2. **数据库连接失败**
   - 确认MySQL服务状态
   - 检查连接配置
   - 验证用户权限

3. **前端白屏**
   - 清除浏览器缓存
   - 检查控制台错误
   - 验证路由配置

详细的故障排查指南请参见 [QUICK_START.md](./QUICK_START.md)

## 📝 更新日志

### Version 1.0.0 (2025-10-19)

- ✅ 完整的前后端实时数据系统
- ✅ WebSocket实时通信
- ✅ MySQL数据持久化
- ✅ 响应式UI界面
- ✅ 自动数据生成
- ✅ 完整的文档

## 👥 贡献指南

欢迎提交Issue和Pull Request！

## 📄 许可证

MIT License

## 📧 联系方式

如有问题，请提交Issue。

---

**开发时间**: 2025-10-19  
**最后更新**: 2025-10-19  
**版本**: v1.0.0

🎉 **祝您使用愉快！**

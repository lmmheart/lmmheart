# 实时数据显示系统

一个基于 Vue3 + Spring Boot + MySQL + WebSocket 的完整实时数据监控系统。

## 系统架构

```
┌─────────────┐      WebSocket      ┌──────────────┐      JPA      ┌─────────┐
│   Vue3      │ ◄──────────────────► │ Spring Boot  │ ◄────────────► │  MySQL  │
│   前端      │      HTTP/REST      │    后端      │               │  数据库  │
└─────────────┘                      └──────────────┘               └─────────┘
```

## 技术栈

### 前端
- **框架**: Vue 3.3.7
- **UI库**: Element Plus 2.3.14
- **WebSocket**: SockJS Client + STOMP.js
- **HTTP客户端**: Axios
- **构建工具**: Vite 4.4.9

### 后端
- **框架**: Spring Boot 3.1.5
- **实时通信**: WebSocket (STOMP)
- **ORM**: Spring Data JPA
- **数据库**: MySQL 8.0+
- **构建工具**: Maven

## 功能特性

### ✨ 核心功能

1. **实时数据监控**
   - WebSocket 双向通信
   - 自动数据推送（每5秒）
   - 实时状态显示

2. **数据可视化**
   - 传感器卡片展示
   - 动态进度条
   - 状态预警提示

3. **历史数据查询**
   - 数据表格展示
   - 时间轴记录
   - 数据导出支持

4. **手动数据录入**
   - 自定义传感器数据
   - 实时数据验证
   - 即时推送更新

### 📊 监控指标

- **温度传感器**: 20-35℃（>30℃警告）
- **湿度传感器**: 40-80%（<30% 或 >70%警告）
- **气压传感器**: 1000-1050 hPa
- **光照传感器**: 0-1000 Lux

## 快速开始

### 环境要求

- Node.js 16+
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 1. 数据库配置

```bash
# 登录 MySQL
mysql -u root -p

# 创建数据库
CREATE DATABASE realtime_data CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 或者直接导入 SQL 脚本
mysql -u root -p < backend/database/schema.sql
```

### 2. 启动后端服务

```bash
# 进入后端目录
cd backend

# 修改数据库配置（如需要）
# 编辑 src/main/resources/application.yml

# 编译并启动
mvn clean install
mvn spring-boot:run

# 服务将在 http://localhost:8080 启动
```

### 3. 启动前端服务

```bash
# 安装依赖
npm install

# 启动开发服务器
npm run dev

# 前端将在 http://localhost:5173 启动
```

### 4. 访问应用

打开浏览器访问：
```
http://localhost:5173/#/realtime
```

## 项目结构

```
.
├── backend/                        # 后端项目
│   ├── src/main/java/com/realtime/data/
│   │   ├── RealTimeDataApplication.java    # 主程序
│   │   ├── config/                         # 配置类
│   │   │   ├── WebSocketConfig.java       # WebSocket配置
│   │   │   └── CorsConfig.java            # 跨域配置
│   │   ├── controller/                     # 控制器层
│   │   │   └── SensorDataController.java
│   │   ├── entity/                         # 实体类
│   │   │   └── SensorData.java
│   │   ├── repository/                     # 数据访问层
│   │   │   └── SensorDataRepository.java
│   │   └── service/                        # 业务逻辑层
│   │       └── SensorDataService.java
│   ├── src/main/resources/
│   │   ├── application.yml                 # 应用配置
│   │   └── application.properties
│   ├── database/
│   │   └── schema.sql                      # 数据库脚本
│   ├── pom.xml                             # Maven配置
│   └── README.md                           # 后端文档
│
├── src/                            # 前端项目
│   ├── views/
│   │   └── RealTimeDataView.vue           # 实时数据页面
│   ├── router/
│   │   └── index.js                        # 路由配置
│   └── main.js                             # 入口文件
│
├── package.json                    # 前端依赖
└── README-REALTIME.md             # 项目文档
```

## API 文档

### REST API

#### 1. 获取最新数据

```http
GET /api/sensor/latest?limit=10
```

**响应示例：**
```json
[
  {
    "id": 1,
    "sensorName": "温度传感器",
    "value": 25.5,
    "unit": "℃",
    "status": "正常",
    "createTime": "2025-10-19T10:30:00"
  }
]
```

#### 2. 获取所有传感器最新数据

```http
GET /api/sensor/latest-all
```

#### 3. 添加传感器数据

```http
POST /api/sensor/add
Content-Type: application/json

{
  "sensorName": "温度传感器",
  "value": 25.5,
  "unit": "℃",
  "status": "正常"
}
```

#### 4. 健康检查

```http
GET /api/sensor/health
```

### WebSocket API

#### 连接端点

```
ws://localhost:8080/ws
```

#### 订阅主题

```
/topic/data
```

#### 消息格式

服务器每5秒推送数据：

```json
[
  {
    "id": 1,
    "sensorName": "温度传感器",
    "value": 25.5,
    "unit": "℃",
    "status": "正常",
    "createTime": "2025-10-19T10:30:00"
  },
  ...
]
```

## 配置说明

### 后端配置

编辑 `backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/realtime_data
    username: root
    password: your_password
  
server:
  port: 8080
```

### 前端配置

编辑 `src/views/RealTimeDataView.vue` 中的 API 地址：

```javascript
const API_BASE_URL = 'http://localhost:8080'
```

## 功能说明

### 1. 实时监控卡片

- **实时更新**: 每5秒自动更新数据
- **状态指示**: 正常/警告状态自动识别
- **动画效果**: 平滑的数据过渡动画
- **响应式布局**: 支持移动端和桌面端

### 2. 历史数据表格

- **数据记录**: 保存所有历史数据
- **时间排序**: 按时间倒序显示
- **筛选功能**: 支持按传感器类型筛选
- **分页显示**: 支持大量数据展示

### 3. 手动数据录入

- **自定义传感器**: 支持添加任意传感器
- **数据验证**: 实时验证输入数据
- **即时推送**: 提交后立即推送到所有客户端

### 4. 连接状态监控

- **连接指示**: 实时显示WebSocket连接状态
- **自动重连**: 连接断开后自动重试
- **最后更新时间**: 显示数据最后更新时间

## 开发指南

### 添加新的传感器类型

1. **后端修改** (`SensorDataService.java`):

```java
@Scheduled(fixedRate = 5000)
public void generateAndBroadcastData() {
    // 添加新传感器
    SensorData newSensor = createSensorData("新传感器", value, "单位");
    sensorDataRepository.save(newSensor);
}
```

2. **前端修改** (`RealTimeDataView.vue`):

```javascript
const getProgressWidth = (sensor) => {
  if (sensor.sensorName === '新传感器') {
    return Math.min((sensor.value / 最大值) * 100, 100)
  }
}
```

### 自定义推送频率

修改 `SensorDataService.java` 中的调度配置：

```java
@Scheduled(fixedRate = 3000)  // 改为3秒
public void generateAndBroadcastData() {
    // ...
}
```

### 修改警告阈值

编辑 `SensorDataService.java` 中的状态判断逻辑：

```java
private SensorData createSensorData(String sensorName, double value, String unit) {
    // 自定义警告条件
    if (value > 自定义阈值) {
        data.setStatus("警告");
    }
}
```

## 故障排查

### 问题1: WebSocket连接失败

**解决方案：**
1. 检查后端服务是否启动（http://localhost:8080/api/sensor/health）
2. 确认防火墙未阻止8080端口
3. 检查浏览器控制台错误信息
4. 验证CORS配置是否正确

### 问题2: 数据库连接失败

**解决方案：**
1. 确认MySQL服务已启动
2. 验证数据库用户名和密码
3. 检查数据库是否已创建
4. 查看后端日志获取详细错误信息

### 问题3: 前端无法显示数据

**解决方案：**
1. 打开浏览器开发者工具
2. 检查Network标签，确认API请求是否成功
3. 检查Console标签，查看是否有JavaScript错误
4. 验证API_BASE_URL配置是否正确

### 问题4: 数据不实时更新

**解决方案：**
1. 检查WebSocket连接状态（页面右上角）
2. 确认后端定时任务是否正常运行
3. 查看后端日志是否有异常
4. 尝试刷新页面重新建立连接

## 性能优化

### 后端优化

1. **数据库索引**：已在 `sensor_name` 和 `create_time` 字段添加索引
2. **连接池配置**：使用HikariCP，最大连接数10
3. **定时任务优化**：使用Spring的@Scheduled注解

### 前端优化

1. **组件懒加载**：使用Vue Router的动态导入
2. **数据限流**：历史数据限制显示50条
3. **动画性能**：使用CSS transform和transition

## 安全建议

1. **数据库安全**
   - 使用强密码
   - 限制数据库访问IP
   - 定期备份数据

2. **API安全**
   - 添加身份认证（JWT）
   - 实现请求限流
   - 使用HTTPS

3. **WebSocket安全**
   - 实现连接认证
   - 限制连接数量
   - 添加消息验证

## 扩展功能建议

- [ ] 数据导出功能（CSV/Excel）
- [ ] 数据图表展示（ECharts集成）
- [ ] 用户权限管理
- [ ] 数据统计分析
- [ ] 告警通知系统
- [ ] 移动端App开发

## 贡献指南

欢迎提交Issue和Pull Request来改进项目。

## 许可证

MIT License

## 联系方式

如有问题，请提交Issue或联系开发团队。

---

**最后更新**: 2025-10-19

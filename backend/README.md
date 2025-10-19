# 实时数据显示系统 - 后端

基于 Spring Boot 3.x + MySQL + WebSocket 的实时数据显示系统后端服务。

## 技术栈

- **框架**: Spring Boot 3.1.5
- **数据库**: MySQL 8.0+
- **实时通信**: WebSocket (STOMP)
- **ORM**: Spring Data JPA
- **构建工具**: Maven

## 功能特性

- ✅ RESTful API 接口
- ✅ WebSocket 实时数据推送
- ✅ 自动生成模拟传感器数据
- ✅ MySQL 数据持久化
- ✅ 跨域支持

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库配置

创建数据库并导入初始数据：

```bash
mysql -u root -p < database/schema.sql
```

或者手动执行：

```sql
CREATE DATABASE realtime_data CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 修改配置

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/realtime_data
    username: root
    password: your_password
```

### 4. 启动应用

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

服务将在 `http://localhost:8080` 启动。

## API 文档

### REST API

#### 获取最新数据

```
GET /api/sensor/latest?limit=10
```

#### 获取所有传感器最新数据

```
GET /api/sensor/latest-all
```

#### 添加传感器数据

```
POST /api/sensor/add
Content-Type: application/json

{
  "sensorName": "温度传感器",
  "value": 25.5,
  "unit": "℃",
  "status": "正常"
}
```

#### 健康检查

```
GET /api/sensor/health
```

### WebSocket

#### 连接端点

```
ws://localhost:8080/ws
```

#### 订阅主题

```
/topic/data
```

#### 消息格式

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

## 项目结构

```
backend/
├── src/
│   └── main/
│       ├── java/com/realtime/data/
│       │   ├── RealTimeDataApplication.java    # 主程序
│       │   ├── config/                          # 配置类
│       │   │   ├── WebSocketConfig.java        # WebSocket配置
│       │   │   └── CorsConfig.java             # 跨域配置
│       │   ├── controller/                      # 控制器
│       │   │   └── SensorDataController.java
│       │   ├── entity/                          # 实体类
│       │   │   └── SensorData.java
│       │   ├── repository/                      # 数据访问层
│       │   │   └── SensorDataRepository.java
│       │   └── service/                         # 业务逻辑层
│       │       └── SensorDataService.java
│       └── resources/
│           ├── application.yml                  # 配置文件
│           └── application.properties
├── database/
│   └── schema.sql                               # 数据库脚本
└── pom.xml                                      # Maven配置
```

## 数据模型

### SensorData (传感器数据)

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键，自增 |
| sensor_name | VARCHAR(100) | 传感器名称 |
| value | DOUBLE | 传感器数值 |
| unit | VARCHAR(20) | 单位 |
| status | VARCHAR(20) | 状态（正常/警告） |
| create_time | DATETIME | 创建时间 |

## 自动数据生成

系统每 5 秒自动生成以下传感器的模拟数据：

- **温度传感器**: 20-35℃ (>30℃ 触发警告)
- **湿度传感器**: 40-80% (<30% 或 >70% 触发警告)
- **气压传感器**: 1000-1050 hPa
- **光照传感器**: 0-1000 Lux

## 开发说明

### 添加新的传感器类型

1. 修改 `SensorDataService.generateAndBroadcastData()` 方法
2. 添加新的传感器数据生成逻辑
3. 配置状态判断规则

### 自定义推送频率

修改 `@Scheduled(fixedRate = 5000)` 注解的 `fixedRate` 参数（单位：毫秒）

## 故障排查

### 数据库连接失败

1. 检查 MySQL 服务是否启动
2. 验证数据库连接信息是否正确
3. 确认数据库已创建

### WebSocket 连接失败

1. 检查防火墙设置
2. 验证跨域配置
3. 确认前端连接地址正确

## License

MIT

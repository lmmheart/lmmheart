-- 创建数据库
CREATE DATABASE IF NOT EXISTS realtime_data CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE realtime_data;

-- 创建传感器数据表
CREATE TABLE IF NOT EXISTS sensor_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sensor_name VARCHAR(100) NOT NULL COMMENT '传感器名称',
    value DOUBLE NOT NULL COMMENT '传感器数值',
    unit VARCHAR(20) COMMENT '单位',
    status VARCHAR(20) COMMENT '状态：正常/警告',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_sensor_name (sensor_name),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='传感器数据表';

-- 插入初始示例数据
INSERT INTO sensor_data (sensor_name, value, unit, status, create_time) VALUES
('温度传感器', 25.5, '℃', '正常', NOW()),
('湿度传感器', 65.0, '%', '正常', NOW()),
('气压传感器', 1013.25, 'hPa', '正常', NOW()),
('光照传感器', 450.0, 'Lux', '正常', NOW());

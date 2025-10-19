package com.realtime.data.service;

import com.realtime.data.entity.SensorData;
import com.realtime.data.repository.SensorDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class SensorDataService {
    
    @Autowired
    private SensorDataRepository sensorDataRepository;
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    private final Random random = new Random();
    
    // 每5秒生成并推送新数据
    @Scheduled(fixedRate = 5000)
    public void generateAndBroadcastData() {
        // 生成模拟传感器数据
        SensorData temperature = createSensorData("温度传感器", 20 + random.nextDouble() * 15, "℃");
        SensorData humidity = createSensorData("湿度传感器", 40 + random.nextDouble() * 40, "%");
        SensorData pressure = createSensorData("气压传感器", 1000 + random.nextDouble() * 50, "hPa");
        SensorData light = createSensorData("光照传感器", random.nextDouble() * 1000, "Lux");
        
        // 保存到数据库
        sensorDataRepository.save(temperature);
        sensorDataRepository.save(humidity);
        sensorDataRepository.save(pressure);
        sensorDataRepository.save(light);
        
        // 通过 WebSocket 广播数据
        List<SensorData> latestData = List.of(temperature, humidity, pressure, light);
        messagingTemplate.convertAndSend("/topic/data", latestData);
    }
    
    private SensorData createSensorData(String sensorName, double value, String unit) {
        SensorData data = new SensorData();
        data.setSensorName(sensorName);
        data.setValue(Math.round(value * 100.0) / 100.0); // 保留两位小数
        data.setUnit(unit);
        
        // 根据值设置状态
        if (sensorName.equals("温度传感器")) {
            data.setStatus(value > 30 ? "警告" : "正常");
        } else if (sensorName.equals("湿度传感器")) {
            data.setStatus(value > 70 || value < 30 ? "警告" : "正常");
        } else {
            data.setStatus("正常");
        }
        
        return data;
    }
    
    public List<SensorData> getLatestData(int limit) {
        return sensorDataRepository.findLatestData(PageRequest.of(0, limit));
    }
    
    public List<SensorData> getAllLatestData() {
        return sensorDataRepository.findLatestDataForAllSensors();
    }
    
    public SensorData saveSensorData(SensorData sensorData) {
        SensorData saved = sensorDataRepository.save(sensorData);
        // 推送到所有连接的客户端
        messagingTemplate.convertAndSend("/topic/data", List.of(saved));
        return saved;
    }
}

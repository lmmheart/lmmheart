package com.realtime.data.controller;

import com.realtime.data.entity.SensorData;
import com.realtime.data.service.SensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensor")
@CrossOrigin(origins = "*")
public class SensorDataController {
    
    @Autowired
    private SensorDataService sensorDataService;
    
    /**
     * 获取最新的传感器数据
     */
    @GetMapping("/latest")
    public ResponseEntity<List<SensorData>> getLatestData(@RequestParam(defaultValue = "10") int limit) {
        List<SensorData> data = sensorDataService.getLatestData(limit);
        return ResponseEntity.ok(data);
    }
    
    /**
     * 获取所有传感器的最新数据
     */
    @GetMapping("/latest-all")
    public ResponseEntity<List<SensorData>> getAllLatestData() {
        List<SensorData> data = sensorDataService.getAllLatestData();
        return ResponseEntity.ok(data);
    }
    
    /**
     * 手动添加传感器数据
     */
    @PostMapping("/add")
    public ResponseEntity<SensorData> addSensorData(@RequestBody SensorData sensorData) {
        SensorData saved = sensorDataService.saveSensorData(sensorData);
        return ResponseEntity.ok(saved);
    }
    
    /**
     * 健康检查
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Real-time data service is running");
    }
}

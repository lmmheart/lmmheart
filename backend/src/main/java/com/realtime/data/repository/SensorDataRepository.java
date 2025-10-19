package com.realtime.data.repository;

import com.realtime.data.entity.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SensorDataRepository extends JpaRepository<SensorData, Long> {
    
    // 查询最新的N条数据
    @Query("SELECT s FROM SensorData s ORDER BY s.createTime DESC")
    List<SensorData> findLatestData(org.springframework.data.domain.Pageable pageable);
    
    // 根据传感器名称查询最新数据
    SensorData findFirstBySensorNameOrderByCreateTimeDesc(String sensorName);
    
    // 查询所有传感器的最新数据
    @Query("SELECT s FROM SensorData s WHERE s.createTime IN " +
           "(SELECT MAX(s2.createTime) FROM SensorData s2 GROUP BY s2.sensorName)")
    List<SensorData> findLatestDataForAllSensors();
}

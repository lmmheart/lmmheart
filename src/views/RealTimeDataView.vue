<template>
  <div class="realtime-data-container">
    <div class="header">
      <h1>实时数据监控系统</h1>
      <div class="connection-status">
        <el-tag :type="isConnected ? 'success' : 'danger'">
          {{ isConnected ? '已连接' : '未连接' }}
        </el-tag>
        <span class="update-time">最后更新: {{ lastUpdateTime }}</span>
      </div>
    </div>

    <div class="data-cards">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="6" v-for="sensor in sensorData" :key="sensor.sensorName">
          <el-card class="sensor-card" :class="{ 'warning': sensor.status === '警告' }">
            <template #header>
              <div class="card-header">
                <span class="sensor-name">{{ sensor.sensorName }}</span>
                <el-tag :type="sensor.status === '正常' ? 'success' : 'warning'" size="small">
                  {{ sensor.status }}
                </el-tag>
              </div>
            </template>
            <div class="sensor-content">
              <div class="sensor-value">
                {{ sensor.value }}
                <span class="unit">{{ sensor.unit }}</span>
              </div>
              <div class="sensor-time">{{ formatTime(sensor.createTime) }}</div>
            </div>
            <div class="sensor-chart">
              <div class="chart-line" :style="{ width: getProgressWidth(sensor) + '%' }"></div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <div class="data-history">
      <el-card>
        <template #header>
          <div class="history-header">
            <span>历史数据</span>
            <el-button type="primary" size="small" @click="refreshHistory">刷新</el-button>
          </div>
        </template>
        <el-table :data="historyData" stripe style="width: 100%" max-height="400">
          <el-table-column prop="sensorName" label="传感器" width="150" />
          <el-table-column prop="value" label="数值" width="120" />
          <el-table-column prop="unit" label="单位" width="80" />
          <el-table-column prop="status" label="状态" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.status === '正常' ? 'success' : 'warning'" size="small">
                {{ scope.row.status }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="时间">
            <template #default="scope">
              {{ formatDateTime(scope.row.createTime) }}
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>

    <div class="manual-add">
      <el-card>
        <template #header>
          <span>手动添加数据</span>
        </template>
        <el-form :model="newData" label-width="100px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="传感器名称">
                <el-input v-model="newData.sensorName" placeholder="例如：温度传感器" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="数值">
                <el-input-number v-model="newData.value" :precision="2" :step="0.1" />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="单位">
                <el-input v-model="newData.unit" placeholder="例如：℃" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="状态">
                <el-select v-model="newData.status" placeholder="请选择状态">
                  <el-option label="正常" value="正常" />
                  <el-option label="警告" value="警告" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-form-item>
            <el-button type="primary" @click="submitData">提交数据</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import SockJS from 'sockjs-client'
import Stomp from 'stompjs'
import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080'

// 状态管理
const isConnected = ref(false)
const sensorData = ref([])
const historyData = ref([])
const lastUpdateTime = ref('--:--:--')
let stompClient = null

// 新增数据表单
const newData = ref({
  sensorName: '',
  value: 0,
  unit: '',
  status: '正常'
})

// WebSocket连接
const connectWebSocket = () => {
  const socket = new SockJS(`${API_BASE_URL}/ws`)
  stompClient = Stomp.over(socket)
  
  stompClient.connect({}, 
    (frame) => {
      console.log('WebSocket 连接成功:', frame)
      isConnected.value = true
      ElMessage.success('WebSocket 连接成功')
      
      // 订阅数据推送
      stompClient.subscribe('/topic/data', (message) => {
        const data = JSON.parse(message.body)
        updateSensorData(data)
        lastUpdateTime.value = new Date().toLocaleTimeString()
      })
    },
    (error) => {
      console.error('WebSocket 连接失败:', error)
      isConnected.value = false
      ElMessage.error('WebSocket 连接失败，5秒后重试')
      setTimeout(connectWebSocket, 5000)
    }
  )
}

// 更新传感器数据
const updateSensorData = (data) => {
  data.forEach(newSensor => {
    const index = sensorData.value.findIndex(s => s.sensorName === newSensor.sensorName)
    if (index !== -1) {
      sensorData.value[index] = newSensor
    } else {
      sensorData.value.push(newSensor)
    }
  })
  
  // 添加到历史记录
  historyData.value = [...data, ...historyData.value].slice(0, 50)
}

// 获取初始数据
const fetchInitialData = async () => {
  try {
    const response = await axios.get(`${API_BASE_URL}/api/sensor/latest-all`)
    updateSensorData(response.data)
    lastUpdateTime.value = new Date().toLocaleTimeString()
  } catch (error) {
    console.error('获取初始数据失败:', error)
    ElMessage.warning('获取初始数据失败')
  }
}

// 刷新历史数据
const refreshHistory = async () => {
  try {
    const response = await axios.get(`${API_BASE_URL}/api/sensor/latest?limit=20`)
    historyData.value = response.data
    ElMessage.success('历史数据刷新成功')
  } catch (error) {
    console.error('刷新历史数据失败:', error)
    ElMessage.error('刷新历史数据失败')
  }
}

// 提交手动数据
const submitData = async () => {
  if (!newData.value.sensorName || !newData.value.unit) {
    ElMessage.warning('请填写完整信息')
    return
  }
  
  try {
    await axios.post(`${API_BASE_URL}/api/sensor/add`, newData.value)
    ElMessage.success('数据添加成功')
    resetForm()
  } catch (error) {
    console.error('添加数据失败:', error)
    ElMessage.error('添加数据失败')
  }
}

// 重置表单
const resetForm = () => {
  newData.value = {
    sensorName: '',
    value: 0,
    unit: '',
    status: '正常'
  }
}

// 格式化时间
const formatTime = (time) => {
  if (!time) return '--:--:--'
  const date = new Date(time)
  return date.toLocaleTimeString()
}

const formatDateTime = (time) => {
  if (!time) return '--'
  const date = new Date(time)
  return date.toLocaleString()
}

// 计算进度条宽度
const getProgressWidth = (sensor) => {
  const name = sensor.sensorName
  const value = sensor.value
  
  if (name === '温度传感器') {
    return Math.min((value / 35) * 100, 100)
  } else if (name === '湿度传感器') {
    return Math.min((value / 100) * 100, 100)
  } else if (name === '气压传感器') {
    return Math.min(((value - 950) / 100) * 100, 100)
  } else if (name === '光照传感器') {
    return Math.min((value / 1000) * 100, 100)
  }
  return 50
}

// 生命周期
onMounted(() => {
  fetchInitialData()
  connectWebSocket()
  refreshHistory()
})

onUnmounted(() => {
  if (stompClient) {
    stompClient.disconnect()
  }
})
</script>

<style scoped>
.realtime-data-container {
  padding: 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  min-height: 100vh;
}

.header {
  background: white;
  border-radius: 10px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.header h1 {
  margin: 0 0 15px 0;
  color: #333;
  font-size: 28px;
}

.connection-status {
  display: flex;
  align-items: center;
  gap: 15px;
}

.update-time {
  color: #666;
  font-size: 14px;
}

.data-cards {
  margin-bottom: 20px;
}

.sensor-card {
  height: 100%;
  transition: transform 0.3s, box-shadow 0.3s;
  animation: fadeIn 0.5s;
}

.sensor-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.sensor-card.warning {
  border: 2px solid #f56c6c;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.sensor-name {
  font-weight: bold;
  font-size: 16px;
}

.sensor-content {
  text-align: center;
  padding: 20px 0;
}

.sensor-value {
  font-size: 48px;
  font-weight: bold;
  color: #409eff;
}

.unit {
  font-size: 24px;
  margin-left: 5px;
  color: #909399;
}

.sensor-time {
  margin-top: 10px;
  color: #909399;
  font-size: 12px;
}

.sensor-chart {
  height: 4px;
  background: #f0f0f0;
  border-radius: 2px;
  overflow: hidden;
  margin-top: 15px;
}

.chart-line {
  height: 100%;
  background: linear-gradient(90deg, #409eff, #67c23a);
  transition: width 0.3s;
  animation: progressAnimation 1s;
}

.data-history {
  margin-bottom: 20px;
}

.history-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.manual-add {
  margin-bottom: 20px;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes progressAnimation {
  from {
    width: 0;
  }
}

:deep(.el-card) {
  border-radius: 10px;
}

:deep(.el-card__header) {
  background: #f5f7fa;
}
</style>

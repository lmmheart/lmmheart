<script setup>
import { onMounted, onUnmounted, ref } from 'vue'
import { Chart, LineController, LineElement, PointElement, LinearScale, TimeSeriesScale, Title, Tooltip, Legend, Filler, CategoryScale } from 'chart.js'
import { fetchLatestMetrics, openMetricStream } from '../services/api'

Chart.register(LineController, LineElement, PointElement, LinearScale, Title, Tooltip, Legend, Filler, CategoryScale)

const canvasRef = ref(null)
let chart

const dataPoints = ref([])

function ensureChart() {
  if (chart) return
  const ctx = canvasRef.value.getContext('2d')
  chart = new Chart(ctx, {
    type: 'line',
    data: {
      labels: dataPoints.value.map(p => new Date(p.timestampMs).toLocaleTimeString()),
      datasets: [{
        label: 'Metric',
        data: dataPoints.value.map(p => p.value),
        borderColor: '#42b883',
        backgroundColor: 'rgba(66, 184, 131, 0.15)',
        fill: true,
        tension: 0.25,
        pointRadius: 0
      }]
    },
    options: {
      responsive: true,
      animation: false,
      scales: {
        x: { display: true },
        y: { display: true }
      }
    }
  })
}

function updateChart() {
  if (!chart) return
  chart.data.labels = dataPoints.value.map(p => new Date(p.timestampMs).toLocaleTimeString())
  chart.data.datasets[0].data = dataPoints.value.map(p => p.value)
  chart.update('none')
}

let closeStream

onMounted(async () => {
  const latest = await fetchLatestMetrics()
  dataPoints.value = latest.reverse()
  ensureChart()
  updateChart()

  closeStream = openMetricStream((metric) => {
    dataPoints.value.push(metric)
    if (dataPoints.value.length > 100) dataPoints.value.shift()
    updateChart()
  })
})

onUnmounted(() => {
  if (closeStream) closeStream()
  if (chart) chart.destroy()
})
</script>

<template>
  <div class="card">
    <canvas ref="canvasRef" height="200"></canvas>
  </div>
</template>

<style scoped>
.card { padding: 1rem; }
</style>

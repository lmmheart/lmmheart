import axios from 'axios';

const api = axios.create({
  baseURL: '/api',
});

export async function fetchLatestMetrics() {
  const { data } = await api.get('/metrics');
  return data;
}

export function openMetricStream(onMetric, onHeartbeat) {
  const source = new EventSource('/api/metrics/stream');
  source.addEventListener('metric', (event) => {
    try {
      const payload = JSON.parse(event.data);
      onMetric && onMetric(payload);
    } catch (e) {
      // ignore parse error
    }
  });
  source.addEventListener('heartbeat', (event) => {
    onHeartbeat && onHeartbeat(Number(event.data));
  });
  source.onerror = () => {
    // Let browser auto-reconnect
  };
  return () => source.close();
}

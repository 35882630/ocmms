<template>
  <DashboardChartTopic
    class="container-solar"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="SUSTAINABILITY"
    data-key="sustainability"
    default-title="ACTIVE POWER OF SOLAR"
    title-id="chart-sustainability-title"
    chart-id="chart-sustainability"
    :create-option="createSolarOption"
  >
    <template #content="{ option }">
      <div class="solar-grid" :class="`solar-grid--${variant}`">
        <VChart id="chart-sustainability" class="echarts-box" :option="option" :update-options="{ notMerge: true }" autoresize />
        <div class="solar-label-grid">
          <div class="solar-title" id="solar-title">{{ solarTitle }}</div>
          <div class="solar-card">
            <div class="solar-card-top">
              <div class="solar-card-icon">🔆</div>
              <span class="solar-card-label">Capacity</span>
            </div>
            <div class="solar-card-value">956 <span class="solar-unit">kWp</span></div>
          </div>
          <div class="solar-card">
            <div class="solar-card-top">
              <div class="solar-card-icon">⚡</div>
              <span class="solar-card-label">Total Yield</span>
            </div>
            <div class="solar-card-value">
              <span id="solarTotal">{{ total }}</span> <span class="solar-unit">GWh</span>
            </div>
          </div>
          <div class="solar-card">
            <div class="solar-card-top">
              <div class="solar-card-icon">🌿</div>
              <span class="solar-card-label">CO₂ Avoided</span>
            </div>
            <div class="solar-card-value">
              <span id="solarCo2">{{ co2 }}</span> <span class="solar-unit">t</span>
            </div>
          </div>
          <div class="solar-card">
            <div class="solar-card-top">
              <div class="solar-card-icon">🔥</div>
              <span class="solar-card-label">Coal Saved</span>
            </div>
            <div class="solar-card-value">
              <span id="solarCoal">{{ coal }}</span> <span class="solar-unit">t</span>
            </div>
          </div>
        </div>
        <div v-if="solarError" class="solar-error" role="status">PLANT SOLAR: {{ solarError }}</div>
      </div>
    </template>
  </DashboardChartTopic>
</template>

<script setup>
import { ref } from 'vue';
import VChart from 'vue-echarts';
import DashboardChartTopic from './dashboard-chart-topic.vue';
import { createSolarOption } from './solar-options';
import { useDashboardTopic } from './use-dashboard-topic';

const props = defineProps({
  variant: { type: String, default: 'plant', validator: value => ['plant', 'home'].includes(value) },
  refreshInterval: { type: Number, default: 300000 },
  solarRefreshInterval: { type: Number, default: 5000 },
});

const solarTitle = ref('SOLAR POWER PERFORMANCE');
const total = ref('--');
const co2 = ref('--');
const coal = ref('--');
const { error: solarError } = useDashboardTopic(
  () => 'PLANT_SOLAR',
  () => props.solarRefreshInterval,
  data => {
    const topic = data.plant_solar;
    const values = Object.values(topic.subTopicMap).map(item => Number(item.values[0]));
    if (values.some(value => !Number.isFinite(value))) throw new Error('Invalid solar data');
    const yieldValue = (values.reduce((sum, value) => sum + value, 0) + 2906) / 1000000;
    solarTitle.value = topic.title;
    total.value = yieldValue.toFixed(3);
    co2.value = (yieldValue * 473.771).toFixed(3);
    coal.value = (yieldValue * 398.964).toFixed(3);
  },
);
</script>

<style scoped>
.solar-grid {
  height: 100%;
  display: grid;
  grid-template-columns: 6fr 3fr;
  gap: 12px;
  align-items: center;
}
.solar-label-grid {
  display: grid;
  grid-template-columns: 2fr 2fr;
  gap: 15px;
  align-items: center;
}
.solar-title,
.solar-card {
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(4px);
  border-radius: 12px;
  padding: 5px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 10px;
  transition: all 0.25s ease;
}
.solar-title {
  grid-column: span 2;
  padding: 10px 5px 5px 10px;
  text-align: center;
  font-weight: bold;
}
.solar-card:hover {
  transform: translateY(-4px);
  border-color: rgba(0, 200, 255, 0.08);
  box-shadow: 0 16px 48px rgba(0, 0, 0, 0.3);
}
.solar-title,
.solar-card-label,
.solar-card-value {
  font-size: 12px;
  color: #a5c9ff;
  letter-spacing: 1px;
}
.solar-title,
.solar-card-label {
  text-transform: uppercase;
}
.solar-card-top {
  display: flex;
  align-items: center;
  gap: 14px;
  margin-bottom: 12px;
}
.solar-card-icon {
  width: 30px;
  height: 30px;
  border-radius: 5px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  flex-shrink: 0;
  background: rgba(0, 200, 255, 0.04);
  border: 1px solid rgba(0, 200, 255, 0.04);
}
.solar-card-value {
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;
  margin-bottom: 4px;
  line-height: 1.2;
}
.solar-unit {
  font-size: 10px;
  font-weight: 400;
  margin-left: 6px;
}
.solar-grid--home .solar-title,
.solar-grid--home .solar-card {
  border-radius: 24px;
  padding: 10px;
  margin: 0 20px;
}
.solar-grid--home .solar-title {
  padding: 20px 10px 10px 20px;
}
.solar-grid--home .solar-card {
  backdrop-filter: blur(8px);
  border-width: 2px;
}
.solar-grid--home .solar-title,
.solar-grid--home .solar-card-label,
.solar-grid--home .solar-card-value {
  font-size: 26px;
  color: #d8d9df;
  letter-spacing: 2px;
}
.solar-grid--home .solar-card-top {
  gap: 28px;
  margin-bottom: 24px;
}
.solar-grid--home .solar-card-icon {
  width: 60px;
  height: 60px;
  border-radius: 10px;
  font-size: 26px;
}
.solar-grid--home .solar-card-value {
  margin-bottom: 8px;
}
.solar-grid--home .solar-unit {
  font-size: 24px;
  margin-left: 12px;
}
.solar-error {
  position: absolute;
  right: 0.5em;
  bottom: 0;
  color: #ffd879;
  font-size: 0.75em;
}
</style>

<template>
  <div class="card production-line-topic" :class="`production-line-topic--${variant}`">
    <div :id="`chart-line${line}-title`" class="card-title">{{ topic?.title ?? `LINE ${line}` }}</div>
    <div class="gauge-wrapper">
      <VChart :id="`chart-gauge-line${line}`" class="gauge-chart" :option="option" :update-options="{ notMerge: true }" autoresize />
    </div>
    <div class="info-grid">
      <div class="info-item" style="grid-column: span 2">
        <span class="info-label">CUSTOMER: </span
        ><span class="info-value"
          ><span :id="`chart-line${line}-customer`">{{ customer }}</span></span
        >
      </div>
      <div class="info-item">
        <span class="info-label">P: </span
        ><span class="info-value"
          ><span :id="`chart-line${line}-plan`">{{ plan }}</span> <small>kg</small></span
        >
      </div>
      <div class="info-item">
        <span class="info-label">A: </span
        ><span class="info-value"
          ><span :id="`chart-line${line}-actual`">{{ actual }}</span> <small>kg</small></span
        >
      </div>
      <div class="info-item" style="grid-column: span 2">
        <span class="info-label">COMPLETION RATE : </span
        ><span class="info-value"
          ><span :id="`chart-line${line}-completionrate`">{{ completion }}</span></span
        >
      </div>
      <div class="progress-track">
        <div :id="`actual-line${line}-bar`" class="bar-container" :style="{ width: `${progress}%` }"></div>
      </div>
    </div>
    <div v-if="error" class="production-line-topic__error" role="status">LINE {{ line }}: {{ error }}</div>
  </div>
</template>

<script setup>
import { computed, shallowRef, watch } from 'vue';
import VChart from 'vue-echarts';
import 'echarts';
import { useDashboardTopic } from './use-dashboard-topic';

const props = defineProps({
  line: { type: Number, required: true, validator: value => [11, 12, 13, 14, 15].includes(value) },
  variant: { type: String, default: 'plant', validator: value => ['plant', 'home'].includes(value) },
  refreshInterval: { type: Number, default: 5000 },
});

const topic = shallowRef(null);
const { error } = useDashboardTopic(
  () => `LINE${props.line}_STATUS`,
  () => props.refreshInterval,
  data => {
    const next = data[`line${props.line}_status`];
    const fields = next.subTopicMap;
    for (const key of ['pocustomer', 'product', 'poplan', 'throughput', 'totaloutput']) {
      if (!Array.isArray(fields[key]?.values) || fields[key].values.length === 0) throw new Error(`Missing ${key}`);
    }
    if (
      typeof fields.product.values[0] !== 'string' ||
      !Number.isFinite(Number(fields.poplan.values[0])) ||
      !Number.isFinite(Number(fields.throughput.values[0]))
    ) {
      throw new Error('Invalid production line data');
    }
    topic.value = next;
  },
);
watch(
  () => props.line,
  () => {
    topic.value = null;
  },
);

const customer = computed(() => topic.value?.subTopicMap.pocustomer.values[0] ?? '--');
const plan = computed(() => (topic.value ? Number(topic.value.subTopicMap.poplan.values[0]).toFixed(0) : '--'));
const actual = computed(() => (topic.value ? Number(topic.value.subTopicMap.throughput.values[0]).toFixed(0) : '--'));
const progress = computed(() => {
  const total = Number(plan.value);
  return total > 0 ? Math.max(0, Math.min(100, (Number(actual.value) / total) * 100)) : 0;
});
const completion = computed(() => (topic.value ? `${Math.round(progress.value)}%` : '--'));
const option = computed(() => {
  if (!topic.value) return {};
  const plant = props.variant === 'plant';
  const color = plant ? '#a5c9ff' : '#D8D9DF';
  const pointerColor = plant ? '#00d4ff' : '#00BFFF';
  const axisColor = plant ? '#fff' : '#D8D9DF';
  const gaugeMax = props.line === 14 ? 1000 : props.line === 15 ? 250 : 1500;
  const middle = props.line === 14 ? 0.6 : props.line === 15 ? 0.8 : 0.7;
  return {
    series: [
      {
        type: 'gauge',
        startAngle: 210,
        endAngle: -30,
        min: 0,
        max: gaugeMax,
        splitNumber: 10,
        progress: {
          roundCap: true,
          show: true,
          width: plant ? 1 : 2,
          itemStyle: {
            color: {
              type: 'linear',
              x: 0,
              y: 0,
              x2: 1,
              y2: 0,
              colorStops: plant
                ? [
                    { offset: 0, color: '#ff5566' },
                    { offset: 1, color: '#ff5566' },
                  ]
                : [
                    { offset: 0, color: '#FFCD00' },
                    { offset: 1, color: '#13EB49' },
                  ],
            },
          },
        },
        axisLine: {
          lineStyle: {
            width: plant ? 10 : 20,
            color: [
              [0.4, plant ? '#ffb84d' : '#FFCD00'],
              [middle, pointerColor],
              [1, '#00e5a0'],
            ],
          },
        },
        axisTick: { distance: plant ? -6 : 0, length: plant ? 6 : 10, lineStyle: { color: axisColor } },
        splitLine: { distance: plant ? -6 : 5, length: plant ? 10 : 5, lineStyle: { width: 1, color: axisColor } },
        axisLabel: { color: 'inherit', fontSize: plant ? 8 : 20, distance: plant ? 16 : 25 },
        pointer: { width: 4, length: '50%', itemStyle: { color: pointerColor } },
        title: {
          show: true,
          offsetCenter: [0, '90%'],
          textStyle: { color, fontSize: plant ? 12 : 26, fontWeight: 600, lineHeight: 26 },
        },
        detail: {
          valueAnimation: true,
          color,
          fontSize: plant ? 12 : 26,
          fontWeight: 600,
          offsetCenter: [0, '65%'],
          formatter: value => value.toFixed(0) + ' kg/h',
          rich: {
            value: { fontSize: 50, fontWeight: 'bolder', color: !plant && props.line === 11 ? '#00BFFF' : color },
            unit: {
              fontSize: !plant && props.line === 11 ? 26 : 20,
              color: !plant && props.line !== 11 ? color : '#999',
              padding: [0, 0, -20, 10],
            },
          },
        },
        data: [
          { value: topic.value.subTopicMap.totaloutput.values[0], name: topic.value.subTopicMap.product.values[0].toLocaleUpperCase() },
        ],
      },
    ],
  };
});
</script>

<style scoped>
:where(.production-line-topic) {
  position: relative;
  display: flex;
  flex-direction: column;
  border: 1px solid rgba(0, 150, 255, 0.25);
  border-radius: 4px;
  background: transparent;
  box-shadow: inset 0 0 30px rgba(0, 100, 200, 0.1);
}
:where(.production-line-topic) .card-title {
  margin: 0;
  height: 30px;
  line-height: 30px;
  text-align: center;
  font-size: 14px;
  font-weight: bold;
  color: #a5c9ff;
  background: linear-gradient(90deg, transparent, rgba(0, 150, 255, 0.2), transparent);
  border-bottom: 1px solid rgba(0, 150, 255, 0.15);
  letter-spacing: 1px;
}
:where(.production-line-topic--home) .card-title {
  height: 70px;
  line-height: 70px;
  font-size: 30px;
  color: #d8d9df;
}
.gauge-wrapper {
  width: 100%;
  aspect-ratio: 1 / 1;
  box-shadow:
    inset 0 8px 18px rgba(0, 0, 0, 0.8),
    0 0 0 1px rgba(0, 150, 255, 0.1);
}
:deep(.gauge-chart) {
  width: 100%;
  height: 100%;
  border-radius: 50%;
}
.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 5px;
  padding: 2px 1px 1px;
  border-radius: 10px;
  backdrop-filter: blur(2px);
  border: 1px solid rgba(64, 164, 255, 0.08);
}
.info-item {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: left;
  padding: 4px 0;
  border-radius: 14px;
  background: rgba(10, 30, 50, 0.3);
  transition: background 0.2s;
}
.info-item:hover {
  background: rgba(30, 80, 130, 0.25);
}
.info-label,
.info-value {
  font-size: 12px;
  text-transform: uppercase;
  letter-spacing: 1px;
  color: #a5c9ff;
}
.info-label {
  font-weight: 400;
  opacity: 0.7;
  padding: 0 5px;
}
.info-value {
  font-weight: 600;
  text-shadow: 0 0 8px rgba(0, 140, 255, 0.2);
  line-height: 1.4;
}
.info-value small {
  font-size: 10px;
  font-weight: 300;
  color: #a5c9ff;
  margin-left: 4px;
}
.progress-track {
  width: 100%;
  height: 16px;
  background: rgba(30, 80, 130, 0.25);
  border-radius: 40px;
  box-shadow: inset 0 4px 10px rgba(0, 0, 0, 0.5);
  position: relative;
  overflow: hidden;
  padding: 2px;
  grid-column: 1 / -1;
}
.bar-container {
  height: 100%;
  background: linear-gradient(90deg, #b8edff, #8ce2ff, #0084f7);
  border-radius: 40px;
  transition: width 0.8s cubic-bezier(0.25, 0.8, 0.25, 1);
  box-shadow: 0 0 16px rgba(50, 150, 255, 0.25);
}
:where(.production-line-topic--home) .info-grid {
  gap: 5px 10px;
  padding: 4px 2px 2px;
  border-radius: 20px;
}
:where(.production-line-topic--home) .info-item {
  padding: 8px 0;
  border-radius: 12px;
}
:where(.production-line-topic--home) .info-label,
:where(.production-line-topic--home) .info-value {
  font-size: 26px;
  letter-spacing: 2px;
  color: #d8d9df;
}
:where(.production-line-topic--home) .info-value small {
  font-size: 26px;
  color: #d8d9df;
  margin-left: 8px;
}
:where(.production-line-topic--home) .progress-track {
  height: 32px;
  border-radius: 60px;
  padding: 4px;
}
.production-line-topic__error {
  position: absolute;
  right: 0.5em;
  bottom: 0;
  color: #ffd879;
  font-size: 0.75em;
}
</style>

<template>
  <div class="card dashboard-topic" :class="`dashboard-topic--${variant}`">
    <div :id="titleId" class="card-title">{{ title }}</div>
    <div class="card-content" :style="flexChart ? { display: 'flex', flexDirection: 'column' } : undefined">
      <slot name="content" :option="option">
        <div v-if="flexChart" style="flex: 1">
          <VChart :id="chartId" class="echarts-box" :option="option" :update-options="{ notMerge: true }" autoresize />
        </div>
        <VChart v-else :id="chartId" class="echarts-box" :option="option" :update-options="{ notMerge: true }" autoresize />
      </slot>
    </div>
    <div v-if="error" class="dashboard-topic__error" role="status">{{ defaultTitle }}: {{ error }}</div>
  </div>
</template>

<script setup>
import { ref, shallowRef, watch } from 'vue';
import VChart from 'vue-echarts';
import 'echarts';
import { useDashboardTopic } from './use-dashboard-topic';

const props = defineProps({
  variant: { type: String, default: 'plant', validator: value => ['plant', 'home', 'ehss'].includes(value) },
  refreshInterval: { type: Number, default: 300000 },
  endpoint: { type: String, required: true },
  dataKey: { type: String, required: true },
  defaultTitle: { type: String, required: true },
  titleId: { type: String, required: true },
  chartId: { type: String, required: true },
  createOption: { type: Function, required: true },
  flexChart: { type: Boolean, default: false },
});

const title = ref(props.defaultTitle);
const option = shallowRef({});
let latestTopic;
const { error } = useDashboardTopic(
  () => props.endpoint,
  () => props.refreshInterval,
  data => {
    const topic = data[props.dataKey];
    const nextOption = props.createOption(topic, props.variant);
    latestTopic = topic;
    title.value = topic.title;
    option.value = nextOption;
  },
);
watch(
  () => props.variant,
  variant => {
    if (latestTopic) option.value = props.createOption(latestTopic, variant);
  },
);
watch(
  () => props.endpoint,
  () => {
    latestTopic = undefined;
    title.value = props.defaultTitle;
    option.value = {};
  },
);
</script>

<style scoped>
:where(.dashboard-topic) {
  position: relative;
  display: flex;
  flex-direction: column;
  border: 1px solid rgba(0, 150, 255, 0.25);
  border-radius: 4px;
  background: transparent;
  box-shadow: inset 0 0 30px rgba(0, 100, 200, 0.1);
}

:where(.dashboard-topic) .card-title {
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

:where(.dashboard-topic--home, .dashboard-topic--ehss) .card-title {
  height: 70px;
  line-height: 70px;
  font-size: 30px;
  color: #d8d9df;
}

:where(.dashboard-topic--ehss) .card-title {
  color: #fff;
}

:where(.dashboard-topic) .card-content {
  flex: 1;
  position: relative;
  width: 100%;
  height: 100%;
}

:where(.dashboard-topic--ehss) .card-content {
  padding-bottom: 20px;
}

:where(.dashboard-topic) :deep(.echarts-box) {
  width: 100%;
  height: 100%;
}

.dashboard-topic__error {
  position: absolute;
  right: 0.5em;
  bottom: 0;
  color: #ffd879;
  font-size: 0.75em;
}
</style>

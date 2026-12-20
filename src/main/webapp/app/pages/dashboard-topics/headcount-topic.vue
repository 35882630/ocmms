<template>
  <DashboardChartTopic
    class="container-headcount"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="REAL_TIME_ATTENDANCE"
    data-key="real_time_attendance"
    default-title="ON-SITE HEADCOUNT"
    title-id="chart-headcount-title"
    chart-id="chart-headcount"
    :create-option="createOption"
  />
</template>

<script setup>
import DashboardChartTopic from './dashboard-chart-topic.vue';

defineProps({
  variant: { type: String, default: 'plant', validator: value => ['plant', 'home'].includes(value) },
  refreshInterval: { type: Number, default: 300000 },
});

function createOption(topic, variant) {
  const { values, category } = topic.subTopicMap.headcount;
  if (!Array.isArray(values) || !Array.isArray(category) || values.length < 4 || category.length < 4) {
    throw new Error('Invalid headcount data');
  }
  const plant = variant === 'plant';
  const color = plant ? '#a5c9ff' : '#D8D9DF';
  const colors = plant ? ['#00d4ff', '#00e5a0', '#ffb84d', '#ff5566'] : ['#00BFFF', '#00e5a0', '#FFCD00', '#E652FF'];
  return {
    tooltip: {
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: plant ? '#e8f0f8' : color, fontSize: plant ? 12 : 28 },
      trigger: 'axis',
      axisPointer: { type: 'cross' },
    },
    legend: {
      show: false,
      textStyle: { color, fontSize: plant ? 12 : 28 },
      itemWidth: plant ? 10 : 40,
      itemHeight: plant ? 6 : 20,
      bottom: 0,
      icon: 'roundRect',
    },
    grid: { left: '4%', right: '4%', top: plant ? '10%' : '4%', bottom: plant ? '30%' : '4%', containLabel: false },
    series: [
      {
        type: 'pie',
        radius: ['42%', '66%'],
        center: ['45%', '50%'],
        avoidLabelOverlap: false,
        itemStyle: { borderRadius: 3, borderColor: 'rgba(6,11,24,0.6)', borderWidth: 2 },
        label: { show: true, position: 'outside', color, fontSize: plant ? 12 : 26, formatter: '{b}: {c}' },
        labelLine: { length: 4, length2: 5, lineStyle: { color: plant ? color : '#00BFFF' } },
        emphasis: { scale: false },
        data: [0, 2, 1, 3].map((index, i) => ({ value: values[index], name: category[index], itemStyle: { color: colors[i] } })),
      },
    ],
    graphic: [
      {
        type: 'text',
        left: plant ? '40%' : '29%',
        top: plant ? '40%' : '37%',
        style: {
          text: values.reduce((total, value) => total + value, 0) + '\nTOTAL',
          fill: plant ? '#a8c8e0' : color,
          fontSize: plant ? 12 : 26,
          textAlign: 'center',
          lineHeight: plant ? 12 : 28,
        },
        z: 100,
      },
    ],
  };
}
</script>

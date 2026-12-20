<template>
  <DashboardChartTopic
    class="container-safety"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="CONSECUTIVE_SAFETY_DAYS"
    data-key="consecutive_safety_days"
    default-title="SAFETY WORKING DAYS"
    title-id="chart-safety-title"
    chart-id="chart-safety"
    :create-option="createOption"
  />
</template>

<script setup>
import DashboardChartTopic from './dashboard-chart-topic.vue';

defineProps({
  variant: { type: String, default: 'plant', validator: value => ['plant', 'home', 'ehss'].includes(value) },
  refreshInterval: { type: Number, default: 300000 },
});

function createOption(topic, variant) {
  const names = Object.keys(topic.subTopicMap);
  if (names.length < 2) throw new Error('Invalid safety days data');
  const plant = variant === 'plant';
  const home = variant === 'home';
  const color = plant ? '#a5c9ff' : home ? '#D8D9DF' : '#FFFFFF';
  const size = plant ? 12 : 26;
  const topics = topic.subTopicMap;
  return {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: plant ? '#e8f0f8' : color, fontSize: size },
      formatter(params) {
        let text = '';
        params.forEach(item => {
          if (item.seriesName) text += `${item.marker} ${item.seriesName}：${item.value}<br/>`;
        });
        return text;
      },
    },
    legend: {
      data: Object.values(topics).map(item => item.legend),
      textStyle: { color, fontSize: home ? 28 : size },
      bottom: 0,
      itemWidth: plant ? 10 : 40,
      itemHeight: plant ? 6 : 20,
      icon: 'roundRect',
    },
    grid: { left: '4%', right: variant === 'ehss' ? '4%' : '8%', top: '10%', bottom: '20%', containLabel: false },
    yAxis: {
      ...(home ? { show: true } : {}),
      type: 'category',
      data: [''],
      axisLine: { lineStyle: { color: plant ? '#1a3a5a' : home ? '#A2A3AB' : '#FFFFFF' } },
      axisLabel: { show: false, color: plant ? '#5a8aaa' : color, fontSize: plant ? 7 : 26 },
    },
    xAxis: home
      ? {
          show: true,
          type: 'value',
          axisLine: { show: false, lineStyle: { color: '#A2A3AB' } },
          splitLine: { show: false, lineStyle: { color: '#A2A3AB' } },
          axisLabel: { show: false, color: '#3a6a8a', fontSize: 6 },
        }
      : { show: false, type: 'value', splitLine: { lineStyle: { color: 'rgba(0,180,255,0.03)' } } },
    series: names.slice(0, 2).map((name, index) => ({
      name: topics[name].legend,
      type: 'bar',
      data: topics[name].values,
      barWidth: '25%',
      barGap: '50%',
      itemStyle: { color: plant ? ['#00ff87', '#ffb84d'][index] : ['#00BFFF', '#FFCD00'][index] },
      label: { show: true, position: 'outside', color, fontSize: size },
    })),
  };
}
</script>

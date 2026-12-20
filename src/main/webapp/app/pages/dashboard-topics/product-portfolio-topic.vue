<template>
  <DashboardChartTopic
    class="container-npi"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="PRODUCT_PORTFOLIO"
    data-key="product_portfolio"
    default-title="NEW PRODUCT INTRODUCTION"
    title-id="chart-npi-title"
    chart-id="chart-npi"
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
  const names = Object.keys(topic.subTopicMap);
  if (names.length < 2) throw new Error('Invalid product portfolio data');
  const plant = variant === 'plant';
  const color = plant ? '#a5c9ff' : '#D8D9DF';
  const fontSize = plant ? 12 : 26;
  const axisColor = plant ? '#a5c9ff' : '#00BFFF';
  const gridLine = plant ? 'rgba(0,180,255,0.03)' : '#A2A3AB';
  const colors = plant ? ['#00d4ff', '#ffb84d'] : ['#00BFFF', '#FFCD00'];
  const topics = topic.subTopicMap;
  return {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: plant ? '#e8f0f8' : color, fontSize },
    },
    legend: {
      data: ['GRADE', 'ITEM'],
      textStyle: { color, fontSize: plant ? 12 : 28 },
      bottom: 0,
      itemWidth: plant ? 10 : 40,
      itemHeight: plant ? 6 : 20,
      icon: 'roundRect',
    },
    grid: { left: '4%', right: '4%', top: '20%', bottom: '30%' },
    xAxis: {
      type: 'category',
      data: topics[names[0]].category,
      axisLine: { lineStyle: { color: plant ? '#1a3a5a' : '#A2A3AB' } },
      ...(!plant ? { splitLine: { show: false, lineStyle: { color: '#A2A3AB' } }, axisTick: { show: true } } : {}),
      axisLabel: { ...(!plant ? { interval: 0 } : {}), color, fontSize },
    },
    yAxis: [
      { show: false, name: 'ITEM', max: 600, min: 0, type: 'value', position: 'right' },
      { show: false, name: 'GRADE', max: 120, min: 0, type: 'value', position: 'left' },
    ].map(axis => ({ ...axis, splitLine: { lineStyle: { color: gridLine } }, axisLabel: { color: axisColor, fontSize } })),
    series: [1, 0].map((index, i) => ({
      name: topics[names[index]].legend,
      type: 'line',
      data: topics[names[index]].values,
      barWidth: '20%',
      symbol: 'circle',
      symbolSize: plant ? 8 : 16,
      lineStyle: { color: colors[i], width: plant ? 2 : 4 },
      itemStyle: { color: colors[i], borderRadius: [2, 2, 0, 0] },
      label: { show: true, position: i === 0 ? 'bottom' : 'top', color, fontSize },
      yAxisIndex: i === 0 ? 1 : 0,
      smooth: true,
    })),
  };
}
</script>

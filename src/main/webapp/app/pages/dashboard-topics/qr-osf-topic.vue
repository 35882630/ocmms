<template>
  <DashboardChartTopic
    class="container-qrosf"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="QR_OSF"
    data-key="qr_osf"
    default-title="QR AND OSF"
    title-id="chart-qrosf-title"
    chart-id="chart-qrosf"
    :create-option="createOption"
    flex-chart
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
  if (names.length < 2) throw new Error('Invalid QR and OSF data');
  const plant = variant === 'plant';
  const color = plant ? '#a5c9ff' : '#D8D9DF';
  const fontSize = plant ? 12 : 26;
  const colors = plant ? ['#ffb84d', '#00d4ff'] : ['#FFCD00', '#00BFFF'];
  const topics = topic.subTopicMap;
  return {
    backgroundColor: 'transparent',
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: plant ? '#e8f0f8' : color, fontSize },
      formatter(params) {
        let text = `<strong>${params[0].axisValue}</strong><br/>`;
        params.forEach(item => {
          if (item.seriesName) text += `${item.marker} ${item.seriesName}：${item.value.toFixed(2)}%<br/>`;
        });
        return text;
      },
    },
    legend: {
      data: Object.values(topics).map(item => item.legend),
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
      axisLabel: { color, fontSize },
      axisTick: { show: true },
      splitLine: { show: false },
    },
    yAxis: {
      type: 'value',
      name: '',
      max: 100,
      min: 95,
      show: false,
      nameTextStyle: { color: 'rgba(180,220,255,0.3)', fontSize },
      axisLine: { show: false },
      axisLabel: { ...(!plant ? { show: false } : {}), color: 'rgba(180,220,255,0.3)', fontSize: 7 },
      splitLine: {
        ...(!plant ? { show: false } : {}),
        lineStyle: { color: plant ? 'rgba(0,180,255,0.04)' : '#A2A3AB', type: 'dashed' },
      },
    },
    series: names.slice(0, 2).map((name, index) => ({
      name: topics[name].legend,
      type: 'line',
      data: topics[name].values,
      smooth: true,
      symbol: 'circle',
      symbolSize: plant ? 8 : 16,
      lineStyle: { color: colors[index], width: plant ? 2 : 4 },
      itemStyle: { color: colors[index] },
      label: {
        show: true,
        position: index === 0 ? 'top' : 'bottom',
        formatter: params => params.value.toFixed(2) + '%',
        textStyle: { fontSize, color },
      },
    })),
  };
}
</script>

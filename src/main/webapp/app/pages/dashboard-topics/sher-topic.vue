<template>
  <DashboardChartTopic
    class="container-sher"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="SHER"
    data-key="sher"
    default-title="SHER"
    title-id="chart-sher-title"
    chart-id="chart-sher"
    :create-option="createOption"
  />
</template>

<script setup>
import DashboardChartTopic from './dashboard-chart-topic.vue';

defineProps({
  variant: { type: String, default: 'plant', validator: value => ['plant', 'home', 'ehss'].includes(value) },
  refreshInterval: { type: Number, default: 300000 },
});

function createOption(sher, variant) {
  const names = Object.keys(sher.subTopicMap).reverse();
  if (names.length < 3) throw new Error('Invalid SHER data');
  const plant = variant === 'plant';
  const home = variant === 'home';
  const color = plant ? '#a5c9ff' : home ? '#D8D9DF' : '#FFFFFF';
  const fontSize = plant ? 12 : 26;
  const seriesIndices = plant ? [0, 1, 2] : [1, 0, 2];
  const seriesColors = plant ? ['#ffb84d', '#00d4ff', '#00ff87'] : ['#00BFFF', '#FFCD00', '#13EB48'];
  const topics = sher.subTopicMap;
  const series = seriesIndices.map((index, i) => {
    const label = {
      show: true,
      formatter: params => params.value.toFixed(2),
      position: i === 2 ? 'bottom' : 'top',
      textStyle: { fontSize, color },
    };
    const layout = { hideOverlap: i !== (plant ? 1 : 0), moveOverlap: 'shiftY' };
    if (i === (plant ? 0 : 1)) label.labelLayout = layout;
    return {
      name: topics[names[index]].legend,
      type: 'line',
      data: topics[names[index]].values,
      smooth: true,
      symbol: 'circle',
      symbolSize: plant ? 8 : 16,
      lineStyle: { color: seriesColors[i], width: plant ? 2 : 4 },
      itemStyle: { color: seriesColors[i] },
      yAxisIndex: index === 1 ? 0 : 1,
      label,
      ...(i === (plant ? 0 : 1) ? {} : { labelLayout: layout }),
    };
  });
  const splitLine = plant
    ? { lineStyle: { color: 'rgba(0,180,255,0.04)', type: 'dashed' } }
    : { lineStyle: { color: home ? '#A2A3AB' : 'rgba(0,180,255,0.04)', type: 'dashed' } };
  return {
    backgroundColor: 'transparent',
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: plant ? '#e8f0f8' : home ? '#D8D9DF' : '#e8f0f8', fontSize: plant ? 12 : 28 },
      formatter(params) {
        let text = `<strong>${params[0].axisValue}</strong><br/>`;
        params.forEach(item => {
          if (item.seriesName) text += `${item.marker} ${item.seriesName}：${item.value}<br/>`;
        });
        return text;
      },
    },
    legend: {
      data: (plant ? names : seriesIndices.map(index => names[index])).map(name => topics[name].legend),
      textStyle: { color, fontSize: plant ? 12 : 28 },
      itemWidth: plant ? 10 : 40,
      itemHeight: plant ? 6 : 20,
      bottom: 0,
      icon: 'roundRect',
    },
    grid: { left: plant ? '4%' : '2%', right: plant ? '4%' : '2%', top: '20%', bottom: plant ? '30%' : '20%', containLabel: false },
    xAxis: {
      type: 'category',
      data: topics[names[0]].category,
      ...(!home ? { interval: 0 } : {}),
      axisLine: home ? { show: false, lineStyle: { color: '#A2A3AB' } } : { lineStyle: { color: 'rgba(0,180,255,0.08)' } },
      axisLabel: { ...(home ? { interval: 0 } : {}), color, fontSize },
      axisTick: { show: false },
      splitLine: { show: false },
    },
    yAxis: [0, 1].map(index => ({
      type: 'value',
      name: '',
      show: false,
      nameTextStyle: { color: 'rgba(180,220,255,0.3)', fontSize },
      axisLine: { show: false },
      ...(!home || index === 1 ? { splitLine } : {}),
      position: index === 0 ? 'left' : 'right',
      min: index === 0 ? -0.4 : -0.1,
      max: index === 0 ? 0.5 : 0.6,
    })),
    series,
    color: plant
      ? ['#00d4ff', '#ffb800', '#2dd4bf', '#ff0040', '#00ff87', '#ff6b8a', '#a78bfa']
      : home
        ? ['#00BFFF', '#FFCD00', '#13EB48', '#E652FF', '#0A21CC', '#F4781F', '#960BE0']
        : ['#00BFFF', '#FFCD00', '#13EB48', '#ff0040', '#00ff87', '#ff6b8a', '#a78bfa'],
  };
}
</script>

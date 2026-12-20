<template>
  <DashboardChartTopic
    class="container-customer-voice-iqc"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="CUSTOMER_VOICE_IQC_ISSUE"
    data-key="customer_voice_iqc_issue"
    default-title="CUSTOMER VOICE &amp; IQC"
    title-id="chart-customervoice-iqc-title"
    chart-id="chart-customervoice-iqc"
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
  if (names.length < 2) throw new Error('Invalid customer quality data');
  const plant = variant === 'plant';
  const color = plant ? '#a5c9ff' : '#D8D9DF';
  const fontSize = plant ? 12 : 26;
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
      data: Object.values(topics).map(item => item.legend),
      backgroundColor: 'rgba(8,20,40,0.85)',
      textStyle: { color, fontSize: plant ? 12 : 28 },
      bottom: 0,
      itemWidth: plant ? 10 : 40,
      itemHeight: plant ? 6 : 20,
    },
    grid: { left: '4%', right: '4%', top: '20%', bottom: '30%' },
    xAxis: {
      show: true,
      type: 'category',
      data: topics[names[0]].category,
      axisLine: { lineStyle: { color: plant ? '#1a3a5a' : '#A2A3AB' } },
      axisLabel: { ...(!plant ? { interval: 0 } : {}), color, fontSize },
      ...(!plant ? { axisTick: { show: true } } : {}),
    },
    yAxis: [
      {
        show: false,
        type: 'value',
        splitLine: { lineStyle: { color: plant ? 'rgba(0,180,255,0.03)' : '#A2A3AB' } },
        axisLabel: { color: '#3a6a8a', fontSize },
      },
    ],
    series: names.slice(0, 2).map((name, index) => ({
      name: topics[name].legend,
      type: 'bar',
      data: topics[name].values,
      barWidth: plant ? '20%' : '28%',
      itemStyle: { color: colors[index], borderRadius: [2, 2, 0, 0] },
      label: { show: true, position: 'top', color, fontSize },
      smooth: true,
    })),
  };
}
</script>

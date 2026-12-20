<template>
  <DashboardChartTopic
    class="container-intensity"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="ENERGY_INTENSITY"
    data-key="energy_intensity"
    default-title="ENERGY INTENSITY"
    title-id="chart-intensity-title"
    chart-id="chart-intensity"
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
  return variant === 'plant' ? createPlantOption(topic) : createHomeOption(topic);
}

function createPlantOption(topic) {
  const data = { energy_intensity: topic };
  const subTopicNames = Object.keys(data.energy_intensity.subTopicMap);
  const barSeries = [
    {
      name: data.energy_intensity.subTopicMap[subTopicNames[0]].legend + ' (kW·h/t)',
      type: 'line',
      data: data.energy_intensity.subTopicMap[subTopicNames[0]].values,
      smooth: true,
      //barWidth: '24%',
      symbol: 'circle',
      symbolSize: 8,
      lineStyle: { color: '#00d4ff', width: 2 },
      itemStyle: {
        color: '#00d4ff',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        position: 'top',
        //rotate: 90,
        textStyle: {
          fontSize: 12,
          color: '#a5c9ff',
        },
      },
    },
  ];
  const lineSeries = [
    {
      name: data.energy_intensity.subTopicMap[subTopicNames[1]].legend + ' (m³/t)',
      type: 'line',
      data: data.energy_intensity.subTopicMap[subTopicNames[1]].values,
      smooth: true,
      symbol: 'circle',
      symbolSize: 8,
      lineStyle: { color: '#ffb800', width: 2 },
      itemStyle: { color: '#ffb800' },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(2);
        },
        position: 'bottom',
        //offset: [0, -10],
        textStyle: {
          fontSize: 12,
          color: '#a5c9ff',
        },
      },
    },
  ];
  const option = {
    backgroundColor: 'transparent',
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: '#e8f0f8', fontSize: 12 },
      formatter: function (params) {
        let s = `<strong>${params[0].axisValue}</strong><br/>`;
        params.forEach(p => {
          if (p.seriesName) {
            s += `${p.marker} ${p.seriesName}：${p.value}<br/>`;
          }
        });
        return s;
      },
    },
    legend: {
      data: [...barSeries.map(s => s.name), ...lineSeries.map(s => s.name)],
      textStyle: { color: '#a5c9ff', fontSize: 12 },
      itemWidth: 10,
      itemHeight: 6,
      //top: -4,
      bottom: 0,
      icon: 'roundRect',
    },
    grid: {
      left: '5%',
      right: '5%',
      top: '20%',
      bottom: '30%',
      containLabel: false,
    },
    xAxis: {
      type: 'category',
      data: data.energy_intensity.subTopicMap[subTopicNames[1]].category,
      axisLine: { lineStyle: { color: '#1a3a5a' } },
      axisLabel: { color: '#a5c9ff', fontSize: 12 },
      axisTick: { show: true },
      splitLine: { show: false },
    },
    yAxis: [
      {
        type: 'value',
        name: '',
        max: 360,
        min: 250,
        nameLocation: 'center',
        nameTextStyle: { color: '#00d4ff', fontSize: 12 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#a5c9ff', fontSize: 12 },
        splitLine: { lineStyle: { color: 'rgba(0,180,255,0.04)', type: 'dashed' } },
      },
      {
        type: 'value',
        name: '',
        max: 1,
        min: 0.5,
        nameLocation: 'center',
        nameTextStyle: { color: '#00ff87', fontSize: 12 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#a5c9ff', fontSize: 12 },
        splitLine: { show: false },
        //min: 0,
        //max: 100,
      },
    ],
    series: [...barSeries, ...lineSeries.map(s => ({ ...s, yAxisIndex: 1 }))],
    color: ['#00d4ff', '#ffb800', '#2dd4bf', '#ff0040', '#00ff87', '#ff6b8a', '#a78bfa'],
  };
  return option;
}

function createHomeOption(topic) {
  const data = { energy_intensity: topic };
  const subTopicNames = Object.keys(data.energy_intensity.subTopicMap);
  const barSeries = [
    {
      name: data.energy_intensity.subTopicMap[subTopicNames[0]].legend + ' (kW·h/t)',
      type: 'line',
      data: data.energy_intensity.subTopicMap[subTopicNames[0]].values,
      smooth: true,
      //barWidth: '24%',
      symbol: 'circle',
      symbolSize: 16,
      lineStyle: { color: '#00BFFF', width: 4 },
      itemStyle: {
        color: '#00BFFF',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        position: 'top',
        //rotate: 90,
        textStyle: {
          fontSize: 26,
          color: '#D8D9DF',
        },
      },
    },
  ];
  const lineSeries = [
    {
      name: data.energy_intensity.subTopicMap[subTopicNames[1]].legend + ' (m³/t)',
      type: 'line',
      data: data.energy_intensity.subTopicMap[subTopicNames[1]].values,
      smooth: true,
      symbol: 'circle',
      symbolSize: 16,
      lineStyle: { color: '#FFCD00', width: 4 },
      itemStyle: { color: '#FFCD00' },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(2);
        },
        position: 'bottom',
        //offset: [0, -10],
        textStyle: {
          fontSize: 26,
          color: '#D8D9DF',
        },
      },
    },
  ];
  const option = {
    backgroundColor: 'transparent',
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: '#D8D9DF', fontSize: 26 },
      formatter: function (params) {
        let s = `<strong>${params[0].axisValue}</strong><br/>`;
        params.forEach(p => {
          if (p.seriesName) {
            s += `${p.marker} ${p.seriesName}：${p.value}<br/>`;
          }
        });
        return s;
      },
    },
    legend: {
      data: [...barSeries.map(s => s.name), ...lineSeries.map(s => s.name)],
      textStyle: { color: '#D8D9DF', fontSize: 28 },
      itemWidth: 40,
      itemHeight: 20,
      //top: -4,
      bottom: 0,
      icon: 'roundRect',
    },
    grid: { left: '5%', right: '5%', top: '20%', bottom: '30%', containLabel: false },
    xAxis: {
      type: 'category',
      data: data.energy_intensity.subTopicMap[subTopicNames[1]].category,
      axisLine: { lineStyle: { color: '#A2A3AB' } },
      axisLabel: { color: '#D8D9DF', fontSize: 26 },
      axisTick: { show: true },
      splitLine: { show: false },
    },
    yAxis: [
      {
        type: 'value',
        name: '',
        max: 360,
        min: 250,
        nameLocation: 'center',
        nameTextStyle: { color: '#00BFFF', fontSize: 26 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#00BFFF', fontSize: 26 },
        splitLine: { show: false, lineStyle: { color: '#A2A3AB', type: 'dashed' } },
      },
      {
        type: 'value',
        name: '',
        max: 1,
        min: 0.5,
        nameLocation: 'center',
        nameTextStyle: { color: '#0A21CC', fontSize: 26 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#00BFFF', fontSize: 26 },
        splitLine: { show: false },
        //min: 0,
        //max: 100,
      },
    ],
    series: [...barSeries, ...lineSeries.map(s => ({ ...s, yAxisIndex: 1 }))],
    color: ['#00BFFF', '#FFCD00', '#13EB49', '#E652FF', '#0A21CC', '#F4781F', '#960BE0'],
  };
  return option;
}
</script>

<template>
  <DashboardChartTopic
    class="container-ttfg"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="TTFG_OPMH"
    data-key="ttfg_opmh"
    default-title="TTFG AND AVERAGE"
    title-id="chart-ttfg-title"
    chart-id="chart-ttfg"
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
  const data = { ttfg_opmh: topic };
  const barSeries = [
    {
      name: data.ttfg_opmh.subTopicMap.effectivecapacity.legend + ' (t)',
      type: 'bar',
      data: data.ttfg_opmh.subTopicMap.effectivecapacity.values,
      barWidth: '21%',
      itemStyle: {
        color: '#00d4ff',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'inside',
        rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        textStyle: {
          fontSize: 12,
          color: '#0a1a2b',
        },
      },
    },
    {
      name: data.ttfg_opmh.subTopicMap.ttfg.legend + ' (t)',
      type: 'bar',
      data: data.ttfg_opmh.subTopicMap.ttfg.values,
      barWidth: '21%',
      itemStyle: {
        color: '#ffb800',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'inside',
        rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        textStyle: {
          fontSize: 12,
          color: '#0a1a2b',
        },
      },
    },
  ];
  const lineSeries = [
    {
      name: data.ttfg_opmh.subTopicMap.opmh.legend + ' (kg)',
      type: 'line',
      data: data.ttfg_opmh.subTopicMap.opmh.values,
      smooth: true,
      symbol: 'circle',
      symbolSize: 8,
      lineStyle: { color: '#00ff87', width: 2 },
      itemStyle: { color: '#00ff87' },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        position: 'top',
        offset: [0, -10],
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
            s += `${p.marker} ${p.seriesName}：${p.value.toFixed(0).toLocaleString()}<br/>`;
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
      data: data.ttfg_opmh.subTopicMap.ttfg.category,
      axisLine: { lineStyle: { color: '#1a3a5a' } },
      axisLabel: { color: '#a5c9ff', fontSize: 12 },
      axisTick: { show: true },
      splitLine: { show: false },
    },
    yAxis: [
      {
        type: 'value',
        name: '',
        max: 25000,
        min: 0,
        nameLocation: 'center',
        nameTextStyle: { color: '#a5c9ff', fontSize: 12 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#a5c9ff', fontSize: 12 },
        splitLine: { lineStyle: { color: 'rgba(0,180,255,0.04)', type: 'dashed' } },
      },
      {
        type: 'value',
        name: '',
        max: 330,
        min: -100,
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
  const data = { ttfg_opmh: topic };
  const barSeries = [
    {
      name: data.ttfg_opmh.subTopicMap.effectivecapacity.legend + ' (t)',
      type: 'bar',
      data: data.ttfg_opmh.subTopicMap.effectivecapacity.values,
      barWidth: '21%',
      itemStyle: {
        color: '#00BFFF',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'inside',
        rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        textStyle: {
          fontSize: 26,
          color: '#D8D9DF',
        },
      },
    },
    {
      name: data.ttfg_opmh.subTopicMap.ttfg.legend + ' (t)',
      type: 'bar',
      data: data.ttfg_opmh.subTopicMap.ttfg.values,
      barWidth: '21%',
      itemStyle: {
        color: '#FFCD00',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'inside',
        rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        textStyle: {
          fontSize: 26,
          color: '#D8D9DF',
        },
      },
    },
  ];
  const lineSeries = [
    {
      name: data.ttfg_opmh.subTopicMap.opmh.legend + ' (kg)',
      type: 'line',
      data: data.ttfg_opmh.subTopicMap.opmh.values,
      smooth: true,
      symbol: 'circle',
      symbolSize: 16,
      lineStyle: { color: '#13EB49', width: 4 },
      itemStyle: { color: '#13EB49' },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        position: 'top',
        offset: [0, -10],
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
            s += `${p.marker} ${p.seriesName}：${p.value.toFixed(0).toLocaleString()}<br/>`;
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
      data: data.ttfg_opmh.subTopicMap.ttfg.category,
      axisLine: { lineStyle: { color: '#A2A3AB' } },
      axisLabel: { color: '#D8D9DF', fontSize: 26 },
      axisTick: { show: true },
      splitLine: { show: false },
    },
    yAxis: [
      {
        type: 'value',
        name: '',
        max: 25000,
        min: 0,
        nameLocation: 'center',
        nameTextStyle: { color: '#00BFFF', fontSize: 26 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#00BFFF', fontSize: 26 },
        splitLine: { show: false, lineStyle: { color: '#A2A3AB', type: 'dashed' } },
      },
      {
        type: 'value',
        name: '',
        max: 330,
        min: -100,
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

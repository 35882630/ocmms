<template>
  <DashboardChartTopic
    class="container-concern"
    :variant="variant"
    :refresh-interval="refreshInterval"
    endpoint="CONCERN_INDEX"
    data-key="concern_index"
    default-title="CONCERN REPORTED"
    title-id="chart-concern-reported-title"
    chart-id="chart-concern-reported"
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
  const data = { concern_index: topic };
  const barSeries = [
    {
      name: data.concern_index.subTopicMap.total.legend,
      type: 'bar',
      data: data.concern_index.subTopicMap.total.values,
      barWidth: '20%',
      itemStyle: {
        color: '#00d4ff',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'top',
        //rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(0);
        },
        textStyle: {
          fontSize: 12,
          color: '#a5c9ff',
        },
      },
    },
    {
      name: data.concern_index.subTopicMap.pc.legend,
      type: 'bar',
      data: data.concern_index.subTopicMap.pc.values,
      barWidth: '20%',
      itemStyle: {
        color: '#ffb84d',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'top',
        //rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(2);
        },
        textStyle: {
          fontSize: 12,
          color: '#a5c9ff',
        },
      },
    },
  ];
  const lineSeries = [
    /*{
            name: data.concern_index.subTopicMap.pr.legend ,
            type: 'line',
            data: data.concern_index.subTopicMap.pr.values,
            smooth: true,
            symbol: 'circle', symbolSize: 8, lineStyle: {color: '#960BE0', width: 2},
            itemStyle: {color: '#960BE0'},
            label: {
              show: true,
              formatter: function (params) {
                return params.value.toFixed(0) + '%';
              },
              position: 'right',
              offset: [0, -5],
              textStyle: {
                fontSize: 12,
                color: '#a5c9ff'
              }
            }
          },*/
    {
      name: data.concern_index.subTopicMap.otcr.legend,
      type: 'line',
      data: data.concern_index.subTopicMap.otcr.values,
      smooth: true,
      symbol: 'circle',
      symbolSize: 8,
      lineStyle: { color: '#00ff87', width: 2 },
      itemStyle: { color: '#00ff87' },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(0) + '%';
        },
        position: 'top',
        offset: [0, -5],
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
      textStyle: { color: '#a5c9ff', fontSize: 12 },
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
      bottom: '20%',
      containLabel: false,
    },
    xAxis: {
      type: 'category',
      data: data.concern_index.subTopicMap.total.category,
      axisLine: { lineStyle: { color: '#1a3a5a' } },
      axisLabel: { color: '#a5c9ff', fontSize: 12 },
      splitLine: { show: false },
    },
    yAxis: [
      {
        type: 'value',
        name: '',
        max: 750,
        min: 0,
        nameLocation: 'center',
        nameTextStyle: { color: 'rgba(180,220,255,0.3)', fontSize: 12 },
        axisLine: { show: false },
        axisLabel: { show: false, color: 'rgba(180,220,255,0.3)', fontSize: 12 },
        splitLine: {
          show: false,
          lineStyle: { color: 'rgba(180,220,255,0.3)', type: 'dashed' },
        },
      },
      {
        type: 'value',
        name: '',
        max: 100,
        min: -30,
        nameLocation: 'center',
        nameTextStyle: { fontSize: 12 },
        axisLine: { show: false },
        axisLabel: { show: false, color: 'rgba(180,220,255,0.3)', fontSize: 12 },
        splitLine: { show: false },
        //min: 0,
        //max: 100,
      },
    ],
    series: [...barSeries, ...lineSeries.map(s => ({ ...s, yAxisIndex: 1 }))],
    color: ['#00BFFF', '#FFCD00', '#E652FF', '#13EB49', '#0A21CC', '#F4781F', '#960BE0', '#00AB1F'],
  };
  return option;
}

function createHomeOption(topic) {
  const data = { concern_index: topic };
  const barSeries = [
    {
      name: data.concern_index.subTopicMap.total.legend,
      type: 'bar',
      data: data.concern_index.subTopicMap.total.values,
      barWidth: '30%',
      itemStyle: {
        color: '#00BFFF',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'top',
        //rotate: 90,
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
      name: data.concern_index.subTopicMap.pc.legend,
      type: 'bar',
      data: data.concern_index.subTopicMap.pc.values,
      barWidth: '21%',
      itemStyle: {
        color: '#FFCD00',
        borderRadius: [2, 2, 0, 0],
      },
      label: {
        show: true,
        position: 'top',
        //rotate: 90,
        formatter: function (params) {
          return params.value.toFixed(2);
        },
        textStyle: {
          fontSize: 26,
          color: '#D8D9DF',
        },
      },
    },
  ];
  const lineSeries = [
    /*{
            name: data.concern_index.subTopicMap.pr.legend ,
            type: 'line',
            data: data.concern_index.subTopicMap.pr.values,
            smooth: true,
            symbol: 'circle', symbolSize: 16, lineStyle: {color: '#960BE0', width: 4},
            itemStyle: {color: '#960BE0'},
            label: {
              show: true,
              formatter: function (params) {
                return params.value.toFixed(0) + '%';
              },
              position: 'right',
              offset: [0, -20],
              textStyle: {
                fontSize: 26,
                color: '#D8D9DF'
              }
            }
          },*/
    {
      name: data.concern_index.subTopicMap.otcr.legend,
      type: 'line',
      data: data.concern_index.subTopicMap.otcr.values,
      smooth: true,
      symbol: 'circle',
      symbolSize: 16,
      lineStyle: { color: '#13EB48', width: 4 },
      itemStyle: { color: '#13EB48' },
      label: {
        show: true,
        formatter: function (params) {
          return params.value.toFixed(0) + '%';
        },
        position: 'top',
        offset: [0, -20],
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
    grid: { left: '5%', right: '5%', top: '20%', bottom: '20%', containLabel: false },
    xAxis: {
      type: 'category',
      data: data.concern_index.subTopicMap.total.category,
      axisLine: { lineStyle: { color: '#A2A3AB' } },
      axisLabel: { color: '#D8D9DF', fontSize: 26 },
      axisTick: { show: true },
      splitLine: { show: false },
    },
    yAxis: [
      {
        type: 'value',
        name: '',
        max: 700,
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
        max: 100,
        min: 0,
        nameLocation: 'center',
        nameTextStyle: { fontSize: 26 },
        axisLine: { show: false },
        axisLabel: { show: false, color: '#00BFFF', fontSize: 26 },
        splitLine: { show: false },
        //min: 0,
        //max: 100,
      },
    ],
    series: [...barSeries, ...lineSeries.map(s => ({ ...s, yAxisIndex: 1 }))],
    color: ['#00BFFF', '#FFCD00', '#E652FF', '#13EB49', '#0A21CC', '#F4781F', '#960BE0', '#00AB1F'],
  };
  return option;
}
</script>

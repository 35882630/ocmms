function transformData(data) {
  const subTopicMap = data.sustainability.subTopicMap;
  const rawData = {};
  let categories = [];

  Object.keys(subTopicMap).forEach(key => {
    const item = subTopicMap[key];
    rawData[key] = item.values;
    if (categories.length === 0) {
      categories = item.category;
    }
  });

  return { rawData, categories };
}

function toPercentage(data) {
  const result = {};
  const keys = Object.keys(data);
  const count = data[keys[0]].length;

  for (let i = 0; i < count; i++) {
    let total = 0;
    keys.forEach(key => {
      total += data[key][i];
    });
    keys.forEach(key => {
      if (!result[key]) {
        result[key] = [];
      }
      result[key].push(Math.round((data[key][i] / total) * 100));
    });
  }
  return result;
}

function plantOption(topic) {
  const data = { sustainability: topic };
  const keys = Object.keys(data.sustainability.subTopicMap);
  const categories = data.sustainability.subTopicMap[keys[0]].category;
  const chartLegends = Object.values(data.sustainability.subTopicMap).map(item => item.legend);
  const result = transformData(data);
  const rawData = toPercentage(result.rawData);

  const colorMap = {
    externalgreenpower: '#00d4ff',
    internalsolarpower: '#00ff87',
    gridpower: '#ffb800',
  };

  const seriesNames = Object.keys(rawData);

  const series = seriesNames.reverse().map(name => ({
    name: data.sustainability.subTopicMap[name].legend,
    type: 'bar',
    barWidth: '30%',
    stack: 'total',
    smooth: true,
    areaStyle: {
      color: colorMap[name],
      opacity: 0.95,
    },
    lineStyle: {
      color: colorMap[name],
      width: 2,
    },
    itemStyle: {
      color: colorMap[name],
    },
    symbol: 'circle',
    symbolSize: 8,
    // ★ 关键：在数据点上显示数值
    label: {
      show: true,
      formatter: function (params) {
        if (params.value === 0) {
          return '';
        } else {
          return params.value + '%';
        }
      },
      position: 'right',
      textStyle: {
        fontSize: 12,
        color: '#a5c9ff',
      },
      labelLayout: {
        hideOverlap: false, // ⭐ 自动隐藏重叠
        moveOverlap: 'shiftY', // 垂直移动
      },
    },
    // 鼠标悬浮时也显示数值
    emphasis: {
      label: {
        show: true,
        fontSize: 12,
        fontWeight: 700,
      },
    },
    data: rawData[name],
  }));

  // —— ECharts 配置 ——
  const option = {
    title: {
      text: 'ENERGY CONSUMPTION PROPORTION', // 主标题         // 副标题
      left: 'center', // 水平居中
      top: 12,
      textStyle: {
        color: '#a5c9ff',
        fontSize: 12,
        fontWeight: 'bold',
        letterSpacing: 1,
      },
      subtextStyle: {
        color: '#8ab4ff',
        fontSize: 13,
        fontWeight: 400,
      },
      // 标题与图表之间的间距
      itemGap: 8,
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: '#e8f0f8', fontSize: 12 },
      formatter: function (params) {
        let total = 0;
        let html = `<strong style="font-size:12px;">${params[0].axisValue}</strong><br/>`;
        params.forEach(p => {
          total += p.value;
          html += `${p.marker} ${p.seriesName}: <strong>${p.value}%</strong><br/>`;
        });
        html += `<span style="color:#8ab4ff;border-top:1px solid #2a3a5a;padding-top:4px;display:block;">合计: <strong>${total.toFixed(
          1,
        )}%</strong></span>`;
        return html;
      },
    },
    legend: {
      data: chartLegends,
      textStyle: { color: '#b8cef0', fontSize: 12 },
      itemWidth: 10,
      itemHeight: 6,
      //top: -4,
      bottom: 0,
      icon: 'roundRect',
    },
    grid: { left: '10%', right: '10%', top: '20%', bottom: '20%' },
    xAxis: {
      type: 'category',
      data: categories,
      axisLine: { lineStyle: { color: '#1a3a5a' } },
      axisLabel: { color: '#a5c9ff', fontSize: 12 },
    },
    yAxis: {
      show: false,
      type: 'value',
      min: 0,
      max: 100,
      axisLabel: {
        color: '#a5c9ff',
        fontSize: 12,
        formatter: '{value}%',
      },
      splitLine: {
        lineStyle: { color: 'rgba(0,180,255,0.08)', type: 'dashed' },
      },
      // ★ 显示 0% 和 100% 参考线
      axisLine: { show: true, lineStyle: { color: '#2a3a5a' } },
    },
    // 在图表区域添加 100% 参考线（水平线）
    visualMap: false,
    // ★ 额外：在 100% 位置画一条参考线
    series: series,
  };
  return option;
}

function homeOption(topic) {
  const data = { sustainability: topic };
  const keys = Object.keys(data.sustainability.subTopicMap);

  const categories = data.sustainability.subTopicMap[keys[0]].category;
  const chartLegends = Object.values(data.sustainability.subTopicMap).map(item => item.legend);
  const result = transformData(data);
  const rawData = toPercentage(result.rawData);

  const colorMap = {
    externalgreenpower: '#00BFFF',
    internalsolarpower: '#13EB48',
    gridpower: '#FFCD00',
  };

  const seriesNames = Object.keys(rawData);

  const series = seriesNames.reverse().map(name => ({
    name: data.sustainability.subTopicMap[name].legend,
    type: 'bar',
    barWidth: '30%',
    stack: 'total',
    smooth: true,
    areaStyle: {
      color: colorMap[name],
      opacity: 0.95,
    },
    lineStyle: {
      color: colorMap[name],
      width: 4,
    },
    itemStyle: {
      color: colorMap[name],
    },
    //symbol: 'circle', symbolSize: 16,
    // ★ 关键：在数据点上显示数值
    label: {
      show: true,
      formatter: function (params) {
        if (params.value === 0) {
          return '';
        } else {
          return params.value + '%';
        }
      },
      position: 'right',
      textStyle: {
        fontSize: 26,
        color: '#D8D9DF',
      },
      labelLayout: {
        hideOverlap: false, // ⭐ 自动隐藏重叠
        moveOverlap: 'shiftY', // 垂直移动
      },
    },
    // 鼠标悬浮时也显示数值
    emphasis: {
      label: {
        show: true,
        fontSize: 26,
        fontWeight: 700,
      },
    },
    data: rawData[name],
  }));

  // —— ECharts 配置 ——
  const option = {
    title: {
      text: 'ENERGY CONSUMPTION PROPORTION', // 主标题         // 副标题
      left: 'center', // 水平居中
      top: 36,
      textStyle: {
        color: '#D8D9DF',
        fontSize: 26,
        fontWeight: 'bold',
        letterSpacing: 1,
      },
      subtextStyle: {
        color: '#D8D9DF',
        fontSize: 26,
        fontWeight: 400,
      },
      // 标题与图表之间的间距
      itemGap: 8,
    },

    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      backgroundColor: 'rgba(8,20,40,0.85)',
      borderColor: 'rgba(0,200,255,0.12)',
      borderWidth: 1,
      textStyle: { color: '#D8D9DF', fontSize: 26 },
      formatter: function (params) {
        let total = 0;
        let html = `<strong style="font-size:12px;">${params[0].axisValue}</strong><br/>`;
        params.forEach(p => {
          total += p.value;
          html += `${p.marker} ${p.seriesName}: <strong>${p.value}%</strong><br/>`;
        });
        html += `<span style="color:#00BFFF;border-top:1px solid #00BFFF;padding-top:4px;display:block;">合计: <strong>${total.toFixed(
          1,
        )}%</strong></span>`;
        return html;
      },
    },
    legend: {
      data: chartLegends,
      textStyle: { color: '#D8D9DF', fontSize: 28 },
      itemWidth: 40,
      itemHeight: 20,
      //top: -4,
      bottom: 0,
      icon: 'roundRect',
    },
    grid: { left: '10%', right: '10%', top: '20%', bottom: '20%' },
    xAxis: {
      type: 'category',
      data: categories,
      axisLine: { show: true, lineStyle: { color: '#A2A3AB' } },
      axisLabel: { color: '#D8D9DF', fontSize: 26 },
      axisTick: {
        show: true, // 隐藏刻度短分割线
      },
    },
    yAxis: {
      show: false,
      type: 'value',
      min: 0,
      max: 100,
      axisLabel: {
        color: '#00BFFF',
        fontSize: 26,
        formatter: '{value}%',
      },
      splitLine: {
        lineStyle: { show: false, color: '#A2A3AB', type: 'dashed' },
      },
      // ★ 显示 0% 和 100% 参考线
      axisLine: { show: true, lineStyle: { color: '#00BFFF' } },
    },
    // 在图表区域添加 100% 参考线（水平线）
    visualMap: false,
    // ★ 额外：在 100% 位置画一条参考线
    series: series,
  };
  return option;
}

export function createSolarOption(topic, variant) {
  return variant === 'home' ? homeOption(topic) : plantOption(topic);
}

<template>
  <div ref="dashboard" class="plant-dashboard">
    <!-- 顶部 -->
    <header>
      <div class="header-left">
        <div class="meta-info">
          <span>
            <strong>PLANT STATUS: </strong>
            <span class="dot yellow" id="statusDot"></span>&nbsp;
            <strong id="statusLabel">--</strong>
          </span>
          <div class="dashboard-update-status" id="dashboardUpdateStatus" role="status"></div>
          <div class="dashboard-update-status" id="iotUpdateStatus" role="status"></div>
        </div>
      </div>
      <div class="header-center">CQP OPERATION DASHBOARD</div>
      <div class="header-right">
        <span class="header-time" id="clockDisplay">--:--:--</span>
      </div>
    </header>

    <!-- 主体 24x12 网格 -->
    <main class="dashboard-grid">
      <SherTopic variant="plant" />

      <HeadcountTopic variant="plant" />

      <div class="card container-operation" style="border: 0px">
        <ProductionLineTopic v-for="line in [11, 12, 13, 14, 15]" :key="line" :line="line" variant="plant" />
      </div>

      <CustomerQualityTopic variant="plant" />

      <CapacityTopic variant="plant" />

      <QrOsfTopic variant="plant" />

      <SolarTopic variant="plant" />

      <div class="card container-recognition">
        <div class="card-title" id="chart-recognition-title">REWARD & RECOGNITION</div>
        <div class="marquee-wrap">
          <div class="marquee-track" id="marqueeTrack"></div>
          <div class="marquee-dots" id="marqueeDots"></div>
        </div>
      </div>

      <div class="card container-triangle">
        <div class="card-title" id="chart-triangle-title">INCIDENT TRIANGLE</div>
        <div class="card-content">
          <div id="svg-container"></div>
        </div>
      </div>

      <SafetyDaysTopic variant="plant" />
      <ProductPortfolioTopic variant="plant" />
      <EnergyIntensityTopic variant="plant" />
      <ConcernIndexTopic variant="plant" />
    </main>

    <!-- 底部 -->
    <footer class="footer">
      <div class="ticker" id="footerTicker"></div>
    </footer>
  </div>
</template>

<script setup>
import { onBeforeUnmount, onMounted, ref } from 'vue';
import SherTopic from '@/pages/dashboard-topics/sher-topic.vue';
import SafetyDaysTopic from '@/pages/dashboard-topics/safety-days-topic.vue';
import HeadcountTopic from '@/pages/dashboard-topics/headcount-topic.vue';
import ProductPortfolioTopic from '@/pages/dashboard-topics/product-portfolio-topic.vue';
import CustomerQualityTopic from '@/pages/dashboard-topics/customer-quality-topic.vue';
import QrOsfTopic from '@/pages/dashboard-topics/qr-osf-topic.vue';
import ProductionLineTopic from '@/pages/dashboard-topics/production-line-topic.vue';
import SolarTopic from '@/pages/dashboard-topics/solar-topic.vue';
import CapacityTopic from '@/pages/dashboard-topics/capacity-topic.vue';
import EnergyIntensityTopic from '@/pages/dashboard-topics/energy-intensity-topic.vue';
import ConcernIndexTopic from '@/pages/dashboard-topics/concern-index-topic.vue';
import '../../../../resources/static/js/dashboard-common.js';

const dashboard = ref(null);
let cleanup = () => {};
onMounted(() => {
  const DashboardCommon = window.DashboardCommon;

  const root = dashboard.value;
  const $ = id => root.querySelector('[id="' + id + '"]');
  const controller = new AbortController();
  const fetch = (url, options) => window.fetch(url, { ...options, signal: controller.signal });

  async function readResponse(response) {
    const data = await response.json();
    controller.signal.throwIfAborted();
    return data;
  }

  const API_URL = '/api/dashboard/';

  // ----- 3. 更新图表的核心方法 -----
  const updateDashboard = DashboardCommon.createRefresh([updateShortMessage, renderTriangle, initMarquee], $('dashboardUpdateStatus'));
  const updateDashboardIot = DashboardCommon.createRefresh([setStatus], $('iotUpdateStatus'));
  updateDashboardIot();
  // ----- 4. 启动周期性刷新（轮询） -----
  // 立即执行一次，避免首次空白
  updateDashboard();

  // 设定定时器，每 5000ms (5秒) 刷新一次
  const intervalId = setInterval(updateDashboard, 300000);
  const intervalId2 = setInterval(updateDashboardIot, 5000);

  async function updateShortMessage() {
    const response = await fetch(API_URL + 'SHORT_MESSAGE', {
      method: 'GET',
      headers: { 'Content-Type': 'application/json' },
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }

    const data = await readResponse(response);
    DashboardCommon.renderTicker($('footerTicker'), data.short_message.subTopicMap.short_message.values[0]);
  }

  // ============================================================
  //  顶部时间更新
  // ============================================================
  function updateHeaderTime() {
    const now = new Date();
    const s =
      now.getFullYear() +
      '-' +
      String(now.getMonth() + 1).padStart(2, '0') +
      '-' +
      String(now.getDate()).padStart(2, '0') +
      ' ' +
      String(now.getHours()).padStart(2, '0') +
      ':' +
      String(now.getMinutes()).padStart(2, '0') +
      ':' +
      String(now.getSeconds()).padStart(2, '0');
    // $('headerTime').textContent = s;
    $('clockDisplay').textContent = s + ' WEEK ' + Math.ceil(((now - new Date(now.getFullYear(), 0, 1)) / 86400000 + 1) / 7);
    //$('footerClock').textContent = s;
    //$('dataUpdateTime').textContent = 'Update: ' + s;
    //$('footerUpdateTime').textContent = s;
  }

  const clockTimer = setInterval(updateHeaderTime, 1000);

  // ============================================================
  //  网络状态指示
  // ============================================================
  async function setStatus() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'PLANT_STATUS', {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          //'Authorization': 'Bearer your-token'  // 如需要
        },
      });

      // 3. 检查 HTTP 状态
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      // 4. 解析 JSON 数据
      const data = await readResponse(response);
      const statusLabel = $('statusLabel');
      const statusDot = $('statusDot');
      const subTopicNames = Object.keys(data.plant_status.subTopicMap).reverse();
      let status = false;
      for (let i = 0; i < subTopicNames.length; i++) {
        if (data.plant_status.subTopicMap[subTopicNames[i]].values[0] === true) {
          status = true;
        }
      }
      if (status) {
        statusLabel.textContent = 'OPERATING';
        statusDot.className = 'dot green';
      } else {
        statusLabel.textContent = 'SHUTDOWN';
        statusDot.className = 'dot yellow';
      }
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      $('statusLabel').textContent = '--';
      $('statusDot').className = 'dot yellow';
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  // ============================================================
  //  表彰数据 (跑马灯)
  // ============================================================
  let currentHonor = 0;
  let honorTimer = null;

  async function renderMarquee() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'REWARD_RECOGNITION', {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          //'Authorization': 'Bearer your-token'  // 如需要
        },
      });

      // 3. 检查 HTTP 状态
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      // 4. 解析 JSON 数据
      const data = await readResponse(response);
      const track = $('marqueeTrack');
      const dots = $('marqueeDots');
      currentHonor = DashboardCommon.renderRecognition(track, dots, data.reward_recognition.subTopicMap.randr.values[0], currentHonor);
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  function nextHonor() {
    const items = root.querySelectorAll('.marquee-item');
    const dots = root.querySelectorAll('.marquee-dots .dot');
    if (!items.length) {
      return;
    }
    items.forEach(el => el.classList.remove('active'));
    dots.forEach(el => el.classList.remove('active'));
    currentHonor = (currentHonor + 1) % items.length;
    items[currentHonor].classList.add('active');
    dots[currentHonor].classList.add('active');
  }

  async function initMarquee() {
    await renderMarquee();
    if (controller.signal.aborted) return;
    if (honorTimer) {
      clearInterval(honorTimer);
    }
    honorTimer = setInterval(nextHonor, 4000);
  }

  // ============================================================
  //  2. EHSS Incident Triangle (倒置漏斗图)
  // ============================================================
  // 自定义三角形
  function getConfig(layers, baseWidth, height, gap, wingWidth, space, rightGroups, data) {
    return {
      layers: parseInt(layers),
      baseWidth: parseInt(baseWidth),
      height: parseInt(height),
      gap: parseInt(gap),
      wingWidth: parseInt(wingWidth),
      space: parseInt(space),
      rightGroups: parseInt(rightGroups),
      colors: ['#07084A', 'rgb(0, 119, 175)', 'rgb(0, 159, 233)', 'rgb(89, 202, 255)', 'rgb(185, 187, 190)', 'rgb(124, 126, 129)'],
      showText: true,
      padding: 40,
      data: data,
    };
  }

  function generatePyramid(config) {
    const { layers, baseWidth, height, gap, wingWidth, space, rightGroups, colors, showText, padding, data } = config;

    $('chart-triangle-title').innerHTML = data.ehss_incidents.title;

    const chartLegends = data.ehss_incidents.subTopicMap.ytd.category.reverse();
    const ytdValues = data.ehss_incidents.subTopicMap.ytd.values.reverse();
    const ytdHiPoValues = data.ehss_incidents.subTopicMap.ytdhipo.values.reverse();

    // 每层净高
    const layerHeight = (height - (layers - 1) * gap) / layers;

    // 总宽度：仅右侧有侧翼
    const totalW = baseWidth + 2 * padding + 2 * (rightGroups * (wingWidth + space));
    const totalH = height + 2 * padding;
    const centerX = totalW / 2 - 100;

    // 存储每层数据（从底部向上）
    const layerData = [];
    for (let i = 0; i < layers; i++) {
      // 底部 y 坐标：从 padding + height 开始向下递减
      const yBottom = padding + height - i * (layerHeight + gap);
      const yTop = yBottom - layerHeight; // 顶部在更上方
      const tBottom = i / layers;
      const tTop = (i + 1) / layers;
      const halfBottom = (baseWidth / 2) * (1 - tBottom);
      const halfTop = (baseWidth / 2) * (1 - tTop);
      layerData.push({
        i,
        yBottom,
        yTop,
        halfBottom,
        halfTop,
        color: colors[i % colors.length],
      });
    }

    // 辅助：生成主梯形顶点 [左下, 右下, 右上, 左上]
    function getMainTrapezoid(cx, yBottom, yTop, hb, ht) {
      return [
        { x: cx - hb, y: yBottom },
        { x: cx + hb, y: yBottom },
        { x: cx + ht, y: yTop },
        { x: cx - ht, y: yTop },
      ];
    }

    // 辅助：生成右侧翼平行四边形 [内下, 外下, 外上, 内上]
    function getRightWingPoints(mainPts, groupIndex) {
      const baseP1 = mainPts[1]; // 右下
      const baseP2 = mainPts[2]; // 右上
      const innerOffset = space + groupIndex * (wingWidth + space);
      const outerOffset = innerOffset + wingWidth;
      const p1Inner = { x: baseP1.x + innerOffset, y: baseP1.y };
      const p2Inner = { x: baseP2.x + innerOffset, y: baseP2.y };
      const p1Outer = { x: baseP1.x + outerOffset, y: baseP1.y };
      const p2Outer = { x: baseP2.x + outerOffset, y: baseP2.y };
      return [p1Inner, p1Outer, p2Outer, p2Inner];
    }

    function ptsToStr(pts) {
      return pts.map(p => `${p.x.toFixed(1)},${p.y.toFixed(1)}`).join(' ');
    }

    function getCenter(pts) {
      let cx = 0,
        cy = 0;
      for (let p of pts) {
        cx += p.x;
        cy += p.y;
      }
      return { x: cx / pts.length, y: cy / pts.length };
    }

    let svg = `<svg viewBox="0 0 ${totalW} ${totalH}" xmlns="http://www.w3.org/2000/svg">\n`;
    svg += `<style>
                    polygon { transition: opacity 0.3s; cursor: pointer; }
                    polygon:hover { opacity: 0.8; }
                    .wing { fill-opacity: 0.3; stroke-width: 2; }
                    .polygon-text { font-family: Arial, sans-serif; font-size: 48px; font-weight: bold; fill: #a5c9ff; text-anchor: middle; dominant-baseline: central; pointer-events: none; text-shadow: 0 1px 4px rgba(0,0,0,0.8); }
                    .main-layer { stroke: #07084A; stroke-width: 3; }
                </style>\n`;

    for (let layer of layerData) {
      const { i, yBottom, yTop, halfBottom, halfTop, color } = layer;
      const mainPts = getMainTrapezoid(centerX, yBottom, yTop, halfBottom, halfTop);

      // 主梯形
      svg += `<polygon class="main-layer" points="${ptsToStr(mainPts)}" fill="${color}" />\n`;
      if (showText) {
        const c = getCenter(mainPts);
        if (i === 0) {
          svg += `<text x="${c.x}" y="${c.y}" class="polygon-text">INCIDENTS CLASS</text>\n`;
        } else {
          svg += `<text x="${c.x}" y="${c.y}" class="polygon-text">${chartLegends[i - 1]}</text>\n`;
        }
      }

      // 右侧翼（左侧无）
      for (let g = 0; g < rightGroups; g++) {
        const wingPts = getRightWingPoints(mainPts, g);
        svg += `<polygon class="wing" points="${ptsToStr(wingPts)}" fill="${color}" stroke="${color}" />\n`;
        if (showText) {
          const c = getCenter(wingPts);
          if (g === 0) {
            if (i === 0) {
              svg += `<text x="${c.x}" y="${c.y}" class="polygon-text">HiPo</text>\n`;
            } else {
              svg += `<text x="${c.x}" y="${c.y}" class="polygon-text">${ytdHiPoValues[i - 1]}</text>\n`;
            }
          } else {
            if (i === 0) {
              svg += `<text x="${c.x}" y="${c.y}" class="polygon-text">TOTAL</text>\n`;
            } else {
              svg += `<text x="${c.x}" y="${c.y}" class="polygon-text">${ytdValues[i - 1]}</text>\n`;
            }
          }
        }
      }
    }

    return svg;
  }

  async function renderTriangle() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'EHSS_INCIDENTS', {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          //'Authorization': 'Bearer your-token'  // 如需要
        },
      });

      // 3. 检查 HTTP 状态
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      // 4. 解析 JSON 数据
      const data = await readResponse(response);
      //console.log(data);
      $('chart-triangle-title').innerHTML = data.ehss_incidents.title;
      const config = getConfig(6, 600, 700, 10, 120, 20, 2, data);
      const svgStr = generatePyramid(config);
      $('svg-container').innerHTML = svgStr;
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  // ============================================================
  //  初始化
  // ============================================================
  updateHeaderTime();

  cleanup = () => {
    controller.abort();
    clearInterval(intervalId);
    clearInterval(intervalId2);
    clearInterval(clockTimer);
    clearInterval(honorTimer);
  };
});
onBeforeUnmount(() => cleanup());
</script>

<style>
.plant-dashboard {
  font-weight: normal;
  line-height: normal;
}

.plant-dashboard .card {
  color: inherit;
  background-color: transparent;
}

/* ================= 全局重置与背景 ================= */
.plant-dashboard,
.plant-dashboard * {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.plant-dashboard {
  font-family: 'Segoe UI', 'Microsoft YaHei', sans-serif;
  height: 1080px;
  width: 1920px;
  /*overflow: hidden;*/
  /* 模拟背景图：顶部发光线框 + 底部弧形点阵 */
  background-size: cover; /* 覆盖整个区域 */
  /* 居中显示 */
  /* 固定背景，滚动时不移动 */
  background: url('../../../../resources/static/images/plant.png') no-repeat;
  color: #ffffff;
  display: flex;
  flex-direction: column;
}

/* ================= Header 区域 ================= */
.plant-dashboard header {
  height: 70px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 40px 10px 10px;
  position: relative;
  z-index: 10;
  margin: 5px;
}

.plant-dashboard header::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 50%;
  transform: translateX(-50%);
  width: 300px;
  height: 2px;
}

.plant-dashboard .header-left {
  font-size: 18px;
  color: #a5c9ff;
  width: 30%;
  letter-spacing: 2px;
}

.plant-dashboard .header-center {
  font-size: 30px;
  font-weight: bold;
  color: #a5c9ff;
  width: 40%;
  text-shadow: 0 0 20px rgba(0, 210, 255, 0.5);
  letter-spacing: 6px;
  text-align: center;
}

.plant-dashboard .header-right {
  display: flex;
  justify-content: flex-end;
  width: 30%;
  gap: 1.2vw;
  font-size: 18px;
  color: rgba(200, 230, 255, 0.7);
  flex-wrap: wrap;
}

.plant-dashboard .header-time {
  /*font-family: 'Consolas', monospace;
  font-size: 1.5vh;*/
  color: #7bdcff;
  letter-spacing: 1px;
  /*background: rgba(0, 180, 255, 0.06);*/
  padding: 0.2vh 0.6vw;
  border-radius: 4px;
  border: 1px solid rgba(0, 200, 255, 0.08);
}
.plant-dashboard .ws-status {
  display: flex;
  align-items: center;
  gap: 0.3vw;
  color: #7bdcff;
  /*background: rgba(0, 255, 100, 0.05);*/
  padding: 0.2vh 0.6vw;
  border-radius: 20px;
  border: 1px solid rgba(0, 255, 100, 0.1);
}
.plant-dashboard .ws-dot {
  width: 0.7vh;
  height: 0.7vh;
  border-radius: 50%;
  background: #00ff87;
  box-shadow: 0 0 10px #00ff87;
  animation: pulse-dot 2s infinite;
}
.plant-dashboard .ws-dot.warning {
  background: #ffb800;
  box-shadow: 0 0 10px #ffb800;
  animation: pulse-dot 1.5s infinite;
}
.plant-dashboard .ws-dot.error {
  background: #ff0040;
  box-shadow: 0 0 10px #ff0040;
  animation: pulse-dot-error 1s infinite;
}
.plant-dashboard .ws-dot.connecting {
  background: #ffb800;
  box-shadow: 0 0 10px #ffb800;
  animation: pulse-dot 1s infinite;
}

/* ================= 24x12 网格布局 ================= */
.plant-dashboard .dashboard-grid {
  flex: 1;
  padding: 10px 10px 10px 10px;
  display: grid;
  grid-template-columns: repeat(24, 1fr);
  grid-template-rows: repeat(12, 1fr);
  gap: 12px;
}

/* ================= 容器（卡片）样式 ================= */
.plant-dashboard .card {
  border: 1px solid rgba(0, 150, 255, 0.25);
  border-radius: 4px;
  position: relative;
  display: flex;
  flex-direction: column;
  box-shadow: inset 0 0 30px rgba(0, 100, 200, 0.1);
}

/* 科技感边框高亮角 */
.plant-dashboard .card::before {
  content: '';
  position: absolute;
  top: -1px;
  left: -1px;
  width: 18px;
  height: 18px;
  /*border-top: 2px solid #00d2ff;
  border-left: 2px solid #00d2ff;*/
}

.plant-dashboard .card::after {
  content: '';
  position: absolute;
  bottom: -1px;
  right: -1px;
  width: 18px;
  height: 18px;
  /*border-bottom: 2px solid #00d2ff;
  border-right: 2px solid #00d2ff;*/
}

.plant-dashboard .card-title {
  height: 30px;
  line-height: 30px;
  text-align: center;
  font-size: 14px;
  font-weight: bold;
  color: #a5c9ff;
  background: linear-gradient(90deg, transparent, rgba(0, 150, 255, 0.2), transparent);
  border-bottom: 1px solid rgba(0, 150, 255, 0.15);
  letter-spacing: 1px;
}

.plant-dashboard .card-content {
  flex: 1;
  position: relative;
  width: 100%;
  height: 100%;
  padding: 0;
}

.plant-dashboard .echarts-box {
  width: 100%;
  height: 100%;
}

/* ================= 容器定位 (基于 24x12 网格) ================= */
.plant-dashboard .container-sher {
  grid-column: 1 / 5;
  grid-row: 1 / 4;
}

/* 3列 x 8行 */
.plant-dashboard .container-triangle {
  grid-column: 5 / 9;
  grid-row: 1 / 4;
}

/* 3列 x 8行 */
.plant-dashboard .container-headcount {
  grid-column: 1 / 5;
  grid-row: 4 / 6;
}

/* 2列 x 4行 (原8行截断适配) */
.plant-dashboard .container-safety {
  grid-column: 5 / 9;
  grid-row: 4 / 6;
}

/* 3列 x 8行 */
.plant-dashboard .container-operation {
  grid-column: 9 / 25;
  grid-row: 1 / 6;
  width: 100%;
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 24px;
  background: transparent;
}

/* 5列 x 12行 (原16行截断适配) */
.plant-dashboard .container-customer-voice-iqc {
  grid-column: 1 / 5;
  grid-row: 6 / 9;
}

/* 3列 x 4行 (原8行截断适配) */
.plant-dashboard .container-npi {
  grid-column: 5 / 9;
  grid-row: 6 / 9;
}

/* 3列 x 4行 (原8行截断适配) */
.plant-dashboard .container-ttfg {
  grid-column: 14 / 20;
  grid-row: 6 / 9;
}

/* 3列 x 12行 (原16行截断适配) */
.plant-dashboard .container-intensity {
  grid-column: 20 / 25;
  grid-row: 6 / 9;
}

/* 3列 x 12行 (原16行截断适配) */
.plant-dashboard .container-qrosf {
  grid-column: 9 / 14;
  grid-row: 6 / 9;
}

/* 4列 x 8行 */
.plant-dashboard .container-concern {
  grid-column: 1 / 9;
  grid-row: 9 / 13;
}

/* 4列 x 8行 */
.plant-dashboard .container-solar {
  grid-column: 12 / 25;
  grid-row: 9 / 13;
}

/* 4列 x 4行 (原13行截断适配) */
.plant-dashboard .container-recognition {
  grid-column: 9 / 12;
  grid-row: 9 / 13;
}

/* 4列 x 3行 */

/* ================= Footer 区域 ================= */
.plant-dashboard .footer {
  width: 100%;
  flex-shrink: 0;
  height: 40px;
  margin-top: 2px;
  background: rgba(6, 18, 40, 0.4);
  border-radius: 8px;
  border-top: 1px solid rgba(0, 180, 255, 0.03);
  display: flex;
  align-items: center;
  padding: 0 0;
  font-size: 16px;
  color: #3a7a9a;
  overflow: hidden;
  position: relative;
  backdrop-filter: blur(4px);
  z-index: 1;
}
.plant-dashboard .footer .ticker {
  width: 100%;
  white-space: nowrap;
  animation: plant-ticker-scroll 60s linear infinite;
  letter-spacing: 0.5px;
}
.plant-dashboard .footer .ticker span {
  justify-content: flex-end;
  margin: 0 20px;
  color: #5a8aaa;
}
.plant-dashboard .footer .ticker .ALARM {
  color: #ffb84d;
}
.plant-dashboard .footer .ticker .NOTICE {
  color: #00d4ff;
}
@keyframes plant-ticker-scroll {
  0% {
    transform: translateX(100%);
  }
  100% {
    transform: translateX(-100%);
  }
}
.plant-dashboard .footer .update-time {
  margin-left: auto;
  font-size: 8px;
  color: #2a5a7a;
  flex-shrink: 0;
  padding-left: 14px;
  white-space: nowrap;
}

/* ===== 表彰跑马灯 (垂直单条) ===== */
.plant-dashboard .marquee-wrap {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  overflow: hidden;
  position: relative;
  padding: 0;
  min-height: 0;
}
.plant-dashboard .marquee-track {
  width: 100%;
  height: 100%;
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.plant-dashboard .marquee-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 2px;
  padding: 6px 6px;
  background: rgba(0, 36, 72, 0.2);
  border-radius: 10px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  opacity: 0;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%) scale(0.9);
  transition: all 0.55s ease;
  width: 94%;
  height: 92%;
}
.plant-dashboard .marquee-item.active {
  opacity: 1;
  transform: translate(-50%, -50%) scale(1);
}
.plant-dashboard .marquee-item.exit {
  opacity: 0;
  transform: translate(-50%, -50%) scale(0.9);
}
.plant-dashboard .marquee-item .info {
  text-align: center;
  width: 100%;
  padding: 0 2px;
}
.plant-dashboard .marquee-item .info .name {
  font-size: 11px;
  font-weight: 600;
  color: #c8e2ff;
  letter-spacing: 0.5px;
}
.plant-dashboard .marquee-item .info .dept {
  font-size: 8px;
  color: #4a8ab0;
  letter-spacing: 0.3px;
}
.plant-dashboard .marquee-item .info .desc {
  font-size: 12px;
  color: #a5c9ff;
  margin-top: 2px;
  letter-spacing: 0.3px;
  background: rgba(0, 180, 255, 0.03);
  padding: 2px 10px;
  border-radius: 12px;
  display: inline-block;
  border: 1px solid rgba(0, 180, 255, 0.03);
}
.plant-dashboard .marquee-dots {
  position: absolute;
  bottom: 5px;
  display: flex;
  gap: 4px;
  justify-content: center;
  width: 100%;
}
.plant-dashboard .marquee-dots .dot {
  width: 4px;
  height: 4px;
  border-radius: 50%;
  background: rgba(0, 180, 255, 0.1);
  transition: all 0.3s;
}
.plant-dashboard .marquee-dots .dot.active {
  background: #00d4ff;
  box-shadow: 0 0 10px rgba(0, 180, 255, 0.2);
}

.plant-dashboard .photo-wrapper {
  position: relative;
  width: 150px;
  height: 200px;
  margin: 0 4px 4px;
  border-radius: 24px;
  background: rgba(0, 200, 255, 0.04);
  border: 2px solid rgba(0, 200, 255, 0.08);
  overflow: hidden;
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.3);
}

.plant-dashboard .photo-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center 30%;
  display: block;
}

/* 如果图片加载失败，显示占位 */
.plant-dashboard .photo-placeholder {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background: linear-gradient(145deg, #1a2a4a, #0d1a30);
  color: rgba(160, 200, 240, 0.2);
  font-size: 3rem;
}

.plant-dashboard .photo-placeholder span {
  font-size: 0.8rem;
  margin-top: 8px;
  color: rgba(160, 200, 240, 0.15);
}

/* 姓名 + 称号 */
.plant-dashboard .name {
  font-size: 12px;
  font-weight: 700;
  color: #e8f4ff;
  letter-spacing: 3px;
  margin-bottom: 4px;
  text-shadow: 0 0 30px rgba(0, 180, 255, 0.08);
}

/* 分割装饰线 */
.plant-dashboard .divider {
  width: 60px;
  height: 2px;
  margin: 0 auto 5px;
  background: linear-gradient(90deg, transparent, #00d4ff, transparent);
  opacity: 0.25;
  border-radius: 4px;
}

/* 介绍文本 */
.plant-dashboard .bio {
  font-size: 12px;
  line-height: 1.8;
  color: #a5c9ff;
  letter-spacing: 0.5px;
  margin-bottom: 4px;
  text-align: left;
  padding: 0 4px;
}

.plant-dashboard .bio strong {
  color: #b0daff;
  font-weight: 600;
}

@keyframes plant-scroll-left {
  0% {
    transform: translateX(100%);
  }

  100% {
    transform: translateX(-100%);
  }
}

/* 三角形自定义 */
.plant-dashboard .triangle-container {
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.plant-dashboard .triangle-shape {
  position: relative;
  width: 80%;
  height: 80%;
  clip-path: polygon(50% 0%, 0% 100%, 100% 100%);
  background: rgba(0, 240, 255, 0.05);
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.plant-dashboard .triangle-shape .A {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(124, 126, 129);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .A:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .A .label {
  margin-right: 1px;
  color: #0a1a2b;
  display: inline-block;
  vertical-align: bottom;
}

.plant-dashboard .triangle-shape .A .value {
  color: #0a1a2b;
  display: inline-block;
  vertical-align: bottom;
}

.plant-dashboard .triangle-shape .B {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(185, 187, 190);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .B:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .B .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .B .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .C {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(89, 202, 255);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .C:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .C .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .C .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .D {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(0, 159, 233);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .D:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .D .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .D .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .E {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(0, 119, 175);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .E:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .E .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .E .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .CONCERN {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(83, 137, 245);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .CONCERN:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .CONCERN .label {
  margin-right: 1px;
  color: #a5c9ff;
}

.plant-dashboard .triangle-shape .CONCERN .value {
  color: #a5c9ff;
}

/* 仪表盘容器 — 固定比例 1:1 */
.plant-dashboard .gauge-wrapper {
  width: 100%;
  aspect-ratio: 1 / 1;
  margin: 0 0 0;
  padding: 0;
  box-shadow:
    inset 0 8px 18px rgba(0, 0, 0, 0.8),
    0 0 0 1px rgba(0, 150, 255, 0.1);
}

.plant-dashboard .gauge-chart {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: transparent;
}

/* 信息行 — 产能/转速/功率/频率 */
.plant-dashboard .info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 5px 5px;
  margin-top: 0;
  padding: 2px 1px 1px;
  border-radius: 10px;
  backdrop-filter: blur(2px);
  border: 1px solid rgba(64, 164, 255, 0.08);
}

.plant-dashboard .info-item {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: left;
  padding: 4px 0;
  border-radius: 14px;
  background: rgba(10, 30, 50, 0.3);
  transition: background 0.2s;
}

.plant-dashboard .info-item:hover {
  background: rgba(30, 80, 130, 0.25);
}

.plant-dashboard .info-label {
  font-size: 12px;
  font-weight: 400;
  text-transform: uppercase;
  letter-spacing: 1px;
  color: #a5c9ff;
  opacity: 0.7;
  padding: 0 5px;
}

.plant-dashboard .info-value {
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
  color: #a5c9ff;
  text-shadow: 0 0 8px rgba(0, 140, 255, 0.2);
  line-height: 1.4;
  letter-spacing: 1px;
}

.plant-dashboard .info-value small {
  font-size: 10px;
  font-weight: 300;
  color: #a5c9ff;
  margin-left: 4px;
}

.plant-dashboard .meta-info .dot {
  display: inline-block;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background: #3a7a9a;
}

.plant-dashboard .meta-info .dot.green {
  background: #00c9a7;
  box-shadow: 0 0 12px rgba(0, 255, 200, 0.3);
}
.plant-dashboard .meta-info .dot.red {
  background: #ff5a5a;
  box-shadow: 0 0 12px rgba(255, 50, 50, 0.3);
}
.plant-dashboard .meta-info .dot.yellow {
  background: #e6b800;
  box-shadow: 0 0 12px rgba(255, 200, 0, 0.3);
}

/* ===== 表格 ===== */
/* 表格容器 — 核心 */
.plant-dashboard .table-wrapper {
  position: relative;
  width: 100%;
  height: 100%;
  border-radius: 2px;
  border: 1px solid rgba(0, 200, 255, 0.06);
  overflow: hidden;
  background: rgba(0, 20, 40, 0.2);
}

/* 固定表头 */
.plant-dashboard .table-header {
  display: grid;
  grid-template-columns: 4fr 1fr 1fr 1fr;
  gap: 12px;
  padding: 4px 12px;
  background: rgba(0, 40, 80, 0.5);
  backdrop-filter: blur(6px);
  border-bottom: 2px solid rgba(0, 200, 255, 0.08);
  position: sticky;
  top: 0;
  z-index: 5;
  font-weight: 600;
  font-size: 12px;
  letter-spacing: 1px;
  color: rgba(160, 200, 240, 0.5);
  text-transform: uppercase;
}

.plant-dashboard .table-header .th-desc {
  text-align: center;
}
.plant-dashboard .table-header .th-owner {
  text-align: left;
}
.plant-dashboard .table-header .th-follower {
  text-align: left;
}
.plant-dashboard .table-header .th-status {
  text-align: left;
}

/* 滚动体容器 */
.plant-dashboard .scroll-body {
  height: 230px;
  overflow: hidden;
  position: relative;
}

/* 滚动列表 */
.plant-dashboard .scroll-list {
  display: flex;
  flex-direction: column;
  gap: 6px;
  padding: 8px 8px 8px 8px;
  animation: plant-scrollUp 900s linear infinite;
  will-change: transform;
}

/* 表格行 (卡片样式) */
.plant-dashboard .action-row {
  display: grid;
  grid-template-columns: 4fr 1fr 1fr 1fr;
  gap: 2px;
  align-items: center;
  padding: 2px 2px;
  border-radius: 12px;
  background: rgba(10, 30, 60, 0.3);
  border-left: 4px solid #00d4ff;
  border: 1px solid rgba(0, 200, 255, 0.04);
  border-left-width: 4px;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.plant-dashboard .action-row:hover {
  background: rgba(0, 80, 140, 0.2);
  border-color: rgba(0, 200, 255, 0.1);
}

/* 状态边框颜色 */
.plant-dashboard .action-row.status-todo {
  border-left-color: #f59e0b;
}
.plant-dashboard .action-row.status-progress {
  border-left-color: #3b82f6;
}
.plant-dashboard .action-row.status-done {
  border-left-color: #10b981;
}
.plant-dashboard .action-row.status-pending {
  border-left-color: #f97316;
}

/* 列内容 */
.plant-dashboard .col-desc {
  font-size: 12px;
  color: #e8f4ff;
  letter-spacing: 0.3px;
  word-break: break-word;
  padding-right: 8px;
}

.plant-dashboard .col-desc .tag {
  display: inline-block;
  font-size: 10px;
  background: rgba(0, 200, 255, 0.08);
  color: #7fc9ff;
  padding: 0 10px;
  border-radius: 20px;
  margin-left: 8px;
  letter-spacing: 0.5px;
  vertical-align: middle;
}

.plant-dashboard .col-owner,
.plant-dashboard .col-follower {
  font-size: 10px;
  color: #b8d6f0;
  display: flex;
  align-items: center;
  gap: 8px;
}

.plant-dashboard .col-status {
  display: flex;
  align-items: center;
  gap: 8px;
  justify-content: flex-start;
}

.plant-dashboard .status-badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 4px 4px 4px;
  border-radius: 2px;
  font-size: 10px;
  letter-spacing: 0.5px;
  background: rgba(255, 255, 255, 0.03);
  border: 1px solid rgba(255, 255, 255, 0.04);
}

.plant-dashboard .status-badge .dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  display: inline-block;
}

.plant-dashboard .status-badge.todo .dot {
  background: #f59e0b;
  box-shadow: 0 0 12px rgba(245, 158, 11, 0.2);
}
.plant-dashboard .status-badge.progress .dot {
  background: #3b82f6;
  box-shadow: 0 0 12px rgba(59, 130, 246, 0.2);
}
.plant-dashboard .status-badge.done .dot {
  background: #10b981;
  box-shadow: 0 0 12px rgba(16, 185, 129, 0.2);
}
.plant-dashboard .status-badge.pending .dot {
  background: #f97316;
  box-shadow: 0 0 12px rgba(249, 115, 22, 0.2);
}

/* 滚动动画 */
@keyframes plant-scrollUp {
  0% {
    transform: translateY(0);
  }
  100% {
    transform: translateY(-50%);
  }
}

/* 悬浮暂停 */
.plant-dashboard .scroll-body:hover .scroll-list {
  animation-play-state: paused;
}

/* 上下遮罩 */
.plant-dashboard .scroll-body::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 60px;
  background: linear-gradient(to top, rgba(8, 20, 48, 0.85), transparent);
  pointer-events: none;
  z-index: 2;
}

.plant-dashboard .scroll-body::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 60px;
  background: linear-gradient(to bottom, rgba(8, 20, 48, 0.85), transparent);
  pointer-events: none;
  z-index: 2;
}

/* 底部统计 */
.plant-dashboard .scroll-hint {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 1px;
  padding-top: 1px;
  border-top: 1px solid rgba(0, 200, 255, 0.04);
  color: rgba(160, 200, 240, 0.25);
  font-size: 10px;
  letter-spacing: 1px;
  flex-wrap: wrap;
  gap: 8px;
}

.plant-dashboard .scroll-hint .stats span {
  margin-right: 24px;
  color: rgba(160, 200, 240, 0.5);
}

.plant-dashboard .scroll-hint .stats strong {
  color: #b0daff;
  font-weight: 500;
}

.plant-dashboard .solar-grid {
  height: 100%;
  display: grid;
  grid-template-columns: 6fr 3fr;
  gap: 12px;
  align-items: center;
}

.plant-dashboard .solar-label-grid {
  display: grid;
  grid-template-columns: 2fr 2fr;
  gap: 15px;
  align-items: center;
}

/* ===== 卡片 ===== */

.plant-dashboard .solar-title {
  grid-column: span 2;
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(4px);
  -webkit-backdrop-filter: blur(4px);
  border-radius: 12px;
  padding: 10px 5px 5px 10px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  transition: all 0.25s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 10px;
  font-size: 12px;
  font-weight: bold;
  text-transform: uppercase;
  letter-spacing: 1px;
  color: #a5c9ff;
  text-align: center;
}

.plant-dashboard .solar-card {
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(4px);
  -webkit-backdrop-filter: blur(4px);
  border-radius: 12px;
  padding: 5px 5px 5px 5px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  transition: all 0.25s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 10px;
}

.plant-dashboard .solar-card:hover {
  transform: translateY(-4px);
  border-color: rgba(0, 200, 255, 0.08);
  box-shadow: 0 16px 48px rgba(0, 0, 0, 0.3);
}

/* 卡片顶部：图标 + 标签 */
.plant-dashboard .solar-card-top {
  display: flex;
  align-items: center;
  gap: 14px;
  margin-bottom: 12px;
}

.plant-dashboard .solar-card-icon {
  width: 30px;
  height: 30px;
  border-radius: 5px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  flex-shrink: 0;
  background: rgba(0, 200, 255, 0.04);
  border: 1px solid rgba(0, 200, 255, 0.04);
}

/* 不同卡片的图标背景色（微弱区别） */
.plant-dashboard .solar-card:nth-child(1) .card-icon {
  background: rgba(255, 200, 0, 0.06);
  border-color: rgba(255, 200, 0, 0.06);
}
.plant-dashboard .solar-card:nth-child(2) .card-icon {
  background: rgba(0, 200, 255, 0.06);
  border-color: rgba(0, 200, 255, 0.06);
}
.plant-dashboard .solar-card:nth-child(3) .card-icon {
  background: rgba(0, 255, 150, 0.06);
  border-color: rgba(0, 255, 150, 0.06);
}
.plant-dashboard .solar-card:nth-child(4) .card-icon {
  background: rgba(255, 150, 50, 0.06);
  border-color: rgba(255, 150, 50, 0.06);
}

.plant-dashboard .solar-card-label {
  font-size: 12px;
  color: #a5c9ff;
  letter-spacing: 1px;
  text-transform: uppercase;
}

/* 数值 */
.plant-dashboard .solar-card-value {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 700;
  color: #a5c9ff;
  letter-spacing: 1px;
  margin-bottom: 4px;
  line-height: 1.2;
}

.plant-dashboard .solar-card-value .solar-unit {
  font-size: 10px;
  font-weight: 400;
  color: #a5c9ff;
  margin-left: 6px;
}

/* 子信息 (变化量/辅助) */
.plant-dashboard .solar-card-sub {
  font-size: 0.8rem;
  color: rgba(160, 200, 240, 0.3);
  letter-spacing: 0.5px;
  margin-top: 2px;
}

.plant-dashboard .solar-card-sub .solar-highlight {
  color: #00d4ff;
}

.plant-dashboard .progress-track {
  width: 100%;
  height: 16px;
  background: rgba(30, 80, 130, 0.25);
  border-radius: 40px;
  box-shadow: inset 0 4px 10px rgba(0, 0, 0, 0.5);
  position: relative;
  overflow: hidden;
  padding: 2px 2px 2px 2px;
  grid-column: 1 / -1;
}

.plant-dashboard .bar-container {
  height: 100%;
  width: 0%;
  background: linear-gradient(90deg, #b8edff, #8ce2ff, #0084f7);
  border-radius: 40px;
  transition: width 0.8s cubic-bezier(0.25, 0.8, 0.25, 1);
  box-shadow: 0 0 16px rgba(50, 150, 255, 0.25);
}

.plant-dashboard .bar-container::after {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 60%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.15), transparent);
  animation: plant-shimmer 2.8s infinite;
  border-radius: 40px;
}

@keyframes plant-shimmer {
  0% {
    left: -100%;
  }
  100% {
    left: 200%;
  }
}

.plant-dashboard .dashboard-update-status {
  color: #ffd879;
  font-size: 0.6em;
  letter-spacing: normal;
  overflow-wrap: anywhere;
}

@media (prefers-reduced-motion: reduce) {
  .plant-dashboard .ticker,
  .plant-dashboard .scroll-list,
  .plant-dashboard .ws-dot,
  .plant-dashboard .dot {
    animation-play-state: paused !important;
  }
}

/* ================= 全局重置与背景 ================= */
.plant-dashboard,
.plant-dashboard * {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.plant-dashboard {
  font-family: 'Segoe UI', 'Microsoft YaHei', sans-serif;
  height: 1080px;
  width: 1920px;
  /*overflow: hidden;*/
  /* 模拟背景图：顶部发光线框 + 底部弧形点阵 */
  background-size: cover; /* 覆盖整个区域 */
  /* 居中显示 */
  /* 固定背景，滚动时不移动 */
  background: url('../../../../resources/static/images/plant.png') no-repeat;
  color: #ffffff;
  display: flex;
  flex-direction: column;
}

/* ================= Header 区域 ================= */
.plant-dashboard header {
  height: 70px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 40px 10px 10px;
  position: relative;
  z-index: 10;
  margin: 5px;
}

.plant-dashboard header::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 50%;
  transform: translateX(-50%);
  width: 300px;
  height: 2px;
}

.plant-dashboard .header-left {
  font-size: 18px;
  color: #a5c9ff;
  width: 30%;
  letter-spacing: 2px;
}

.plant-dashboard .header-center {
  font-size: 30px;
  font-weight: bold;
  color: #a5c9ff;
  width: 40%;
  text-shadow: 0 0 20px rgba(0, 210, 255, 0.5);
  letter-spacing: 6px;
  text-align: center;
}

.plant-dashboard .header-right {
  display: flex;
  justify-content: flex-end;
  width: 30%;
  gap: 1.2vw;
  font-size: 18px;
  color: rgba(200, 230, 255, 0.7);
  flex-wrap: wrap;
}

.plant-dashboard .header-time {
  /*font-family: 'Consolas', monospace;
      font-size: 1.5vh;*/
  color: #7bdcff;
  letter-spacing: 1px;
  /*background: rgba(0, 180, 255, 0.06);*/
  padding: 0.2vh 0.6vw;
  border-radius: 4px;
  border: 1px solid rgba(0, 200, 255, 0.08);
}

.plant-dashboard .ws-status {
  display: flex;
  align-items: center;
  gap: 0.3vw;
  color: #7bdcff;
  /*background: rgba(0, 255, 100, 0.05);*/
  padding: 0.2vh 0.6vw;
  border-radius: 20px;
  border: 1px solid rgba(0, 255, 100, 0.1);
}

.plant-dashboard .ws-dot {
  width: 0.7vh;
  height: 0.7vh;
  border-radius: 50%;
  background: #00ff87;
  box-shadow: 0 0 10px #00ff87;
  animation: pulse-dot 2s infinite;
}

.plant-dashboard .ws-dot.warning {
  background: #ffb800;
  box-shadow: 0 0 10px #ffb800;
  animation: pulse-dot 1.5s infinite;
}

.plant-dashboard .ws-dot.error {
  background: #ff0040;
  box-shadow: 0 0 10px #ff0040;
  animation: pulse-dot-error 1s infinite;
}

.plant-dashboard .ws-dot.connecting {
  background: #ffb800;
  box-shadow: 0 0 10px #ffb800;
  animation: pulse-dot 1s infinite;
}

/* ================= 24x12 网格布局 ================= */
.plant-dashboard .dashboard-grid {
  flex: 1;
  padding: 10px 10px 10px 10px;
  display: grid;
  grid-template-columns: repeat(24, 1fr);
  grid-template-rows: repeat(12, 1fr);
  gap: 12px;
}

/* ================= 容器（卡片）样式 ================= */
.plant-dashboard .card {
  border: 1px solid rgba(0, 150, 255, 0.25);
  border-radius: 4px;
  position: relative;
  display: flex;
  flex-direction: column;
  box-shadow: inset 0 0 30px rgba(0, 100, 200, 0.1);
}

/* 科技感边框高亮角 */
.plant-dashboard .card::before {
  content: '';
  position: absolute;
  top: -1px;
  left: -1px;
  width: 18px;
  height: 18px;
  /*border-top: 2px solid #00d2ff;
      border-left: 2px solid #00d2ff;*/
}

.plant-dashboard .card::after {
  content: '';
  position: absolute;
  bottom: -1px;
  right: -1px;
  width: 18px;
  height: 18px;
  /*border-bottom: 2px solid #00d2ff;
      border-right: 2px solid #00d2ff;*/
}

.plant-dashboard .card-title {
  height: 30px;
  line-height: 30px;
  text-align: center;
  font-size: 14px;
  font-weight: bold;
  color: #a5c9ff;
  background: linear-gradient(90deg, transparent, rgba(0, 150, 255, 0.2), transparent);
  border-bottom: 1px solid rgba(0, 150, 255, 0.15);
  letter-spacing: 1px;
}

.plant-dashboard .card-content {
  flex: 1;
  position: relative;
  width: 100%;
  height: 100%;
  padding: 0;
}

.plant-dashboard .echarts-box {
  width: 100%;
  height: 100%;
}

/* ================= 容器定位 (基于 24x12 网格) ================= */
.plant-dashboard .container-sher {
  grid-column: 1 / 5;
  grid-row: 1 / 4;
}

/* 3列 x 8行 */
.plant-dashboard .container-triangle {
  grid-column: 5 / 9;
  grid-row: 1 / 4;
}

/* 3列 x 8行 */
.plant-dashboard .container-headcount {
  grid-column: 1 / 5;
  grid-row: 4 / 6;
}

/* 2列 x 4行 (原8行截断适配) */
.plant-dashboard .container-safety {
  grid-column: 5 / 9;
  grid-row: 4 / 6;
}

/* 3列 x 8行 */
.plant-dashboard .container-operation {
  grid-column: 9 / 25;
  grid-row: 1 / 6;
  width: 100%;
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 24px;
  background: transparent;
}

/* 5列 x 12行 (原16行截断适配) */
.plant-dashboard .container-customer-voice-iqc {
  grid-column: 1 / 5;
  grid-row: 6 / 9;
}

/* 3列 x 4行 (原8行截断适配) */
.plant-dashboard .container-npi {
  grid-column: 5 / 9;
  grid-row: 6 / 9;
}

/* 3列 x 4行 (原8行截断适配) */
.plant-dashboard .container-ttfg {
  grid-column: 14 / 20;
  grid-row: 6 / 9;
}

/* 3列 x 12行 (原16行截断适配) */
.plant-dashboard .container-intensity {
  grid-column: 20 / 25;
  grid-row: 6 / 9;
}

/* 3列 x 12行 (原16行截断适配) */
.plant-dashboard .container-qrosf {
  grid-column: 9 / 14;
  grid-row: 6 / 9;
}

/* 4列 x 8行 */
.plant-dashboard .container-concern {
  grid-column: 1 / 9;
  grid-row: 9 / 13;
}

/* 4列 x 8行 */
.plant-dashboard .container-solar {
  grid-column: 12 / 25;
  grid-row: 9 / 13;
}

/* 4列 x 4行 (原13行截断适配) */
.plant-dashboard .container-recognition {
  grid-column: 9 / 12;
  grid-row: 9 / 13;
}

/* 4列 x 3行 */

/* ================= Footer 区域 ================= */
.plant-dashboard .footer {
  width: 100%;
  flex-shrink: 0;
  height: 40px;
  margin-top: 2px;
  background: rgba(6, 18, 40, 0.4);
  border-radius: 8px;
  border-top: 1px solid rgba(0, 180, 255, 0.03);
  display: flex;
  align-items: center;
  padding: 0 0;
  font-size: 16px;
  color: #3a7a9a;
  overflow: hidden;
  position: relative;
  backdrop-filter: blur(4px);
  z-index: 1;
}

.plant-dashboard .footer .ticker {
  width: 100%;
  white-space: nowrap;
  animation: plant-ticker-scroll 60s linear infinite;
  letter-spacing: 0.5px;
}

.plant-dashboard .footer .ticker span {
  justify-content: flex-end;
  margin: 0 20px;
  color: #5a8aaa;
}

.plant-dashboard .footer .ticker .ALARM {
  color: #ffb84d;
}

.plant-dashboard .footer .ticker .NOTICE {
  color: #00d4ff;
}

@keyframes plant-ticker-scroll {
  0% {
    transform: translateX(100%);
  }
  100% {
    transform: translateX(-100%);
  }
}

.plant-dashboard .footer .update-time {
  margin-left: auto;
  font-size: 8px;
  color: #2a5a7a;
  flex-shrink: 0;
  padding-left: 14px;
  white-space: nowrap;
}

/* ===== 表彰跑马灯 (垂直单条) ===== */
.plant-dashboard .marquee-wrap {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  overflow: hidden;
  position: relative;
  padding: 0;
  min-height: 0;
}

.plant-dashboard .marquee-track {
  width: 100%;
  height: 100%;
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.plant-dashboard .marquee-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 2px;
  padding: 6px 6px;
  background: rgba(0, 36, 72, 0.2);
  border-radius: 10px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  opacity: 0;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%) scale(0.9);
  transition: all 0.55s ease;
  width: 94%;
  height: 92%;
}

.plant-dashboard .marquee-item.active {
  opacity: 1;
  transform: translate(-50%, -50%) scale(1);
}

.plant-dashboard .marquee-item.exit {
  opacity: 0;
  transform: translate(-50%, -50%) scale(0.9);
}

.plant-dashboard .marquee-item .info {
  text-align: center;
  width: 100%;
  padding: 0 2px;
}

.plant-dashboard .marquee-item .info .name {
  font-size: 11px;
  font-weight: 600;
  color: #c8e2ff;
  letter-spacing: 0.5px;
}

.plant-dashboard .marquee-item .info .dept {
  font-size: 8px;
  color: #4a8ab0;
  letter-spacing: 0.3px;
}

.plant-dashboard .marquee-item .info .desc {
  font-size: 12px;
  color: #a5c9ff;
  margin-top: 2px;
  letter-spacing: 0.3px;
  background: rgba(0, 180, 255, 0.03);
  padding: 2px 10px;
  border-radius: 12px;
  display: inline-block;
  border: 1px solid rgba(0, 180, 255, 0.03);
}

.plant-dashboard .marquee-dots {
  position: absolute;
  bottom: 5px;
  display: flex;
  gap: 4px;
  justify-content: center;
  width: 100%;
}

.plant-dashboard .marquee-dots .dot {
  width: 4px;
  height: 4px;
  border-radius: 50%;
  background: rgba(0, 180, 255, 0.1);
  transition: all 0.3s;
}

.plant-dashboard .marquee-dots .dot.active {
  background: #00d4ff;
  box-shadow: 0 0 10px rgba(0, 180, 255, 0.2);
}

.plant-dashboard .photo-wrapper {
  position: relative;
  width: 150px;
  height: 200px;
  margin: 0 4px 4px;
  border-radius: 24px;
  background: rgba(0, 200, 255, 0.04);
  border: 2px solid rgba(0, 200, 255, 0.08);
  overflow: hidden;
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.3);
}

.plant-dashboard .photo-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center 30%;
  display: block;
}

/* 如果图片加载失败，显示占位 */
.plant-dashboard .photo-placeholder {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background: linear-gradient(145deg, #1a2a4a, #0d1a30);
  color: rgba(160, 200, 240, 0.2);
  font-size: 3rem;
}

.plant-dashboard .photo-placeholder span {
  font-size: 0.8rem;
  margin-top: 8px;
  color: rgba(160, 200, 240, 0.15);
}

/* 姓名 + 称号 */
.plant-dashboard .name {
  font-size: 12px;
  font-weight: 700;
  color: #e8f4ff;
  letter-spacing: 3px;
  margin-bottom: 4px;
  text-shadow: 0 0 30px rgba(0, 180, 255, 0.08);
}

/* 分割装饰线 */
.plant-dashboard .divider {
  width: 60px;
  height: 2px;
  margin: 0 auto 5px;
  background: linear-gradient(90deg, transparent, #00d4ff, transparent);
  opacity: 0.25;
  border-radius: 4px;
}

/* 介绍文本 */
.plant-dashboard .bio {
  font-size: 12px;
  line-height: 1.8;
  color: #a5c9ff;
  letter-spacing: 0.5px;
  margin-bottom: 4px;
  text-align: left;
  padding: 0 4px;
}

.plant-dashboard .bio strong {
  color: #b0daff;
  font-weight: 600;
}

@keyframes plant-scroll-left {
  0% {
    transform: translateX(100%);
  }

  100% {
    transform: translateX(-100%);
  }
}

/* 三角形自定义 */
.plant-dashboard .triangle-container {
  width: 100%;
  height: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.plant-dashboard .triangle-shape {
  position: relative;
  width: 80%;
  height: 80%;
  clip-path: polygon(50% 0%, 0% 100%, 100% 100%);
  background: rgba(0, 240, 255, 0.05);
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.plant-dashboard .triangle-shape .A {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(124, 126, 129);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .A:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .A .label {
  margin-right: 1px;
  color: #0a1a2b;
  display: inline-block;
  vertical-align: bottom;
}

.plant-dashboard .triangle-shape .A .value {
  color: #0a1a2b;
  display: inline-block;
  vertical-align: bottom;
}

.plant-dashboard .triangle-shape .B {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(185, 187, 190);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .B:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .B .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .B .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .C {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(89, 202, 255);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .C:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .C .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .C .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .D {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(0, 159, 233);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .D:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .D .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .D .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .E {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(0, 119, 175);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .E:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .E .label {
  margin-right: 1px;
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .E .value {
  color: #0a1a2b;
}

.plant-dashboard .triangle-shape .CONCERN {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: rgb(83, 137, 245);
  border-bottom: 1px solid rgba(0, 240, 255, 0.15);
  color: #a5c9ff;
  font-size: 12px;
  font-weight: 500;
  text-shadow: 0 0 8px #00f0ff;
}

.plant-dashboard .triangle-shape .CONCERN:last-child {
  border-bottom: none;
}

.plant-dashboard .triangle-shape .CONCERN .label {
  margin-right: 1px;
  color: #a5c9ff;
}

.plant-dashboard .triangle-shape .CONCERN .value {
  color: #a5c9ff;
}

/* 仪表盘容器 — 固定比例 1:1 */
.plant-dashboard .gauge-wrapper {
  width: 100%;
  aspect-ratio: 1 / 1;
  margin: 0 0 0;
  padding: 0;
  box-shadow:
    inset 0 8px 18px rgba(0, 0, 0, 0.8),
    0 0 0 1px rgba(0, 150, 255, 0.1);
}

.plant-dashboard .gauge-chart {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: transparent;
}

/* 信息行 — 产能/转速/功率/频率 */
.plant-dashboard .info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 5px 5px;
  margin-top: 0;
  padding: 2px 1px 1px;
  border-radius: 10px;
  backdrop-filter: blur(2px);
  border: 1px solid rgba(64, 164, 255, 0.08);
}

.plant-dashboard .info-item {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: left;
  padding: 4px 0;
  border-radius: 14px;
  background: rgba(10, 30, 50, 0.3);
  transition: background 0.2s;
}

.plant-dashboard .info-item:hover {
  background: rgba(30, 80, 130, 0.25);
}

.plant-dashboard .info-label {
  font-size: 12px;
  font-weight: 400;
  text-transform: uppercase;
  letter-spacing: 1px;
  color: #a5c9ff;
  opacity: 0.7;
  padding: 0 5px;
}

.plant-dashboard .info-value {
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
  color: #a5c9ff;
  text-shadow: 0 0 8px rgba(0, 140, 255, 0.2);
  line-height: 1.4;
  letter-spacing: 1px;
}

.plant-dashboard .info-value small {
  font-size: 10px;
  font-weight: 300;
  color: #a5c9ff;
  margin-left: 4px;
}

.plant-dashboard .meta-info .dot {
  display: inline-block;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background: #3a7a9a;
}

.plant-dashboard .meta-info .dot.green {
  background: #00c9a7;
  box-shadow: 0 0 12px rgba(0, 255, 200, 0.3);
}

.plant-dashboard .meta-info .dot.red {
  background: #ff5a5a;
  box-shadow: 0 0 12px rgba(255, 50, 50, 0.3);
}

.plant-dashboard .meta-info .dot.yellow {
  background: #e6b800;
  box-shadow: 0 0 12px rgba(255, 200, 0, 0.3);
}

/* ===== 表格 ===== */
/* 表格容器 — 核心 */
.plant-dashboard .table-wrapper {
  position: relative;
  width: 100%;
  height: 100%;
  border-radius: 2px;
  border: 1px solid rgba(0, 200, 255, 0.06);
  overflow: hidden;
  background: rgba(0, 20, 40, 0.2);
}

/* 固定表头 */
.plant-dashboard .table-header {
  display: grid;
  grid-template-columns: 4fr 1fr 1fr 1fr;
  gap: 12px;
  padding: 4px 12px;
  background: rgba(0, 40, 80, 0.5);
  backdrop-filter: blur(6px);
  border-bottom: 2px solid rgba(0, 200, 255, 0.08);
  position: sticky;
  top: 0;
  z-index: 5;
  font-weight: 600;
  font-size: 12px;
  letter-spacing: 1px;
  color: rgba(160, 200, 240, 0.5);
  text-transform: uppercase;
}

.plant-dashboard .table-header .th-desc {
  text-align: center;
}

.plant-dashboard .table-header .th-owner {
  text-align: left;
}

.plant-dashboard .table-header .th-follower {
  text-align: left;
}

.plant-dashboard .table-header .th-status {
  text-align: left;
}

/* 滚动体容器 */
.plant-dashboard .scroll-body {
  height: 230px;
  overflow: hidden;
  position: relative;
}

/* 滚动列表 */
.plant-dashboard .scroll-list {
  display: flex;
  flex-direction: column;
  gap: 6px;
  padding: 8px 8px 8px 8px;
  animation: plant-scrollUp 900s linear infinite;
  will-change: transform;
}

/* 表格行 (卡片样式) */
.plant-dashboard .action-row {
  display: grid;
  grid-template-columns: 4fr 1fr 1fr 1fr;
  gap: 2px;
  align-items: center;
  padding: 2px 2px;
  border-radius: 12px;
  background: rgba(10, 30, 60, 0.3);
  border-left: 4px solid #00d4ff;
  border: 1px solid rgba(0, 200, 255, 0.04);
  border-left-width: 4px;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.plant-dashboard .action-row:hover {
  background: rgba(0, 80, 140, 0.2);
  border-color: rgba(0, 200, 255, 0.1);
}

/* 状态边框颜色 */
.plant-dashboard .action-row.status-todo {
  border-left-color: #f59e0b;
}

.plant-dashboard .action-row.status-progress {
  border-left-color: #3b82f6;
}

.plant-dashboard .action-row.status-done {
  border-left-color: #10b981;
}

.plant-dashboard .action-row.status-pending {
  border-left-color: #f97316;
}

/* 列内容 */
.plant-dashboard .col-desc {
  font-size: 12px;
  color: #e8f4ff;
  letter-spacing: 0.3px;
  word-break: break-word;
  padding-right: 8px;
}

.plant-dashboard .col-desc .tag {
  display: inline-block;
  font-size: 10px;
  background: rgba(0, 200, 255, 0.08);
  color: #7fc9ff;
  padding: 0 10px;
  border-radius: 20px;
  margin-left: 8px;
  letter-spacing: 0.5px;
  vertical-align: middle;
}

.plant-dashboard .col-owner,
.plant-dashboard .col-follower {
  font-size: 10px;
  color: #b8d6f0;
  display: flex;
  align-items: center;
  gap: 8px;
}

.plant-dashboard .col-status {
  display: flex;
  align-items: center;
  gap: 8px;
  justify-content: flex-start;
}

.plant-dashboard .status-badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 4px 4px 4px;
  border-radius: 2px;
  font-size: 10px;
  letter-spacing: 0.5px;
  background: rgba(255, 255, 255, 0.03);
  border: 1px solid rgba(255, 255, 255, 0.04);
}

.plant-dashboard .status-badge .dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  display: inline-block;
}

.plant-dashboard .status-badge.todo .dot {
  background: #f59e0b;
  box-shadow: 0 0 12px rgba(245, 158, 11, 0.2);
}

.plant-dashboard .status-badge.progress .dot {
  background: #3b82f6;
  box-shadow: 0 0 12px rgba(59, 130, 246, 0.2);
}

.plant-dashboard .status-badge.done .dot {
  background: #10b981;
  box-shadow: 0 0 12px rgba(16, 185, 129, 0.2);
}

.plant-dashboard .status-badge.pending .dot {
  background: #f97316;
  box-shadow: 0 0 12px rgba(249, 115, 22, 0.2);
}

/* 滚动动画 */
@keyframes plant-scrollUp {
  0% {
    transform: translateY(0);
  }
  100% {
    transform: translateY(-50%);
  }
}

/* 悬浮暂停 */
.plant-dashboard .scroll-body:hover .scroll-list {
  animation-play-state: paused;
}

/* 上下遮罩 */
.plant-dashboard .scroll-body::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 60px;
  background: linear-gradient(to top, rgba(8, 20, 48, 0.85), transparent);
  pointer-events: none;
  z-index: 2;
}

.plant-dashboard .scroll-body::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 60px;
  background: linear-gradient(to bottom, rgba(8, 20, 48, 0.85), transparent);
  pointer-events: none;
  z-index: 2;
}

/* 底部统计 */
.plant-dashboard .scroll-hint {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 1px;
  padding-top: 1px;
  border-top: 1px solid rgba(0, 200, 255, 0.04);
  color: rgba(160, 200, 240, 0.25);
  font-size: 10px;
  letter-spacing: 1px;
  flex-wrap: wrap;
  gap: 8px;
}

.plant-dashboard .scroll-hint .stats span {
  margin-right: 24px;
  color: rgba(160, 200, 240, 0.5);
}

.plant-dashboard .scroll-hint .stats strong {
  color: #b0daff;
  font-weight: 500;
}

.plant-dashboard .solar-grid {
  height: 100%;
  display: grid;
  grid-template-columns: 6fr 3fr;
  gap: 12px;
  align-items: center;
}

.plant-dashboard .solar-label-grid {
  display: grid;
  grid-template-columns: 2fr 2fr;
  gap: 15px;
  align-items: center;
}

/* ===== 卡片 ===== */

.plant-dashboard .solar-title {
  grid-column: span 2;
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(4px);
  -webkit-backdrop-filter: blur(4px);
  border-radius: 12px;
  padding: 10px 5px 5px 10px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  transition: all 0.25s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 10px;
  font-size: 12px;
  font-weight: bold;
  text-transform: uppercase;
  letter-spacing: 1px;
  color: #a5c9ff;
  text-align: center;
}

.plant-dashboard .solar-card {
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(4px);
  -webkit-backdrop-filter: blur(4px);
  border-radius: 12px;
  padding: 5px 5px 5px 5px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  transition: all 0.25s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 10px;
}

.plant-dashboard .solar-card:hover {
  transform: translateY(-4px);
  border-color: rgba(0, 200, 255, 0.08);
  box-shadow: 0 16px 48px rgba(0, 0, 0, 0.3);
}

/* 卡片顶部：图标 + 标签 */
.plant-dashboard .solar-card-top {
  display: flex;
  align-items: center;
  gap: 14px;
  margin-bottom: 12px;
}

.plant-dashboard .solar-card-icon {
  width: 30px;
  height: 30px;
  border-radius: 5px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  flex-shrink: 0;
  background: rgba(0, 200, 255, 0.04);
  border: 1px solid rgba(0, 200, 255, 0.04);
}

/* 不同卡片的图标背景色（微弱区别） */
.plant-dashboard .solar-card:nth-child(1) .card-icon {
  background: rgba(255, 200, 0, 0.06);
  border-color: rgba(255, 200, 0, 0.06);
}

.plant-dashboard .solar-card:nth-child(2) .card-icon {
  background: rgba(0, 200, 255, 0.06);
  border-color: rgba(0, 200, 255, 0.06);
}

.plant-dashboard .solar-card:nth-child(3) .card-icon {
  background: rgba(0, 255, 150, 0.06);
  border-color: rgba(0, 255, 150, 0.06);
}

.plant-dashboard .solar-card:nth-child(4) .card-icon {
  background: rgba(255, 150, 50, 0.06);
  border-color: rgba(255, 150, 50, 0.06);
}

.plant-dashboard .solar-card-label {
  font-size: 12px;
  color: #a5c9ff;
  letter-spacing: 1px;
  text-transform: uppercase;
}

/* 数值 */
.plant-dashboard .solar-card-value {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 700;
  color: #a5c9ff;
  letter-spacing: 1px;
  margin-bottom: 4px;
  line-height: 1.2;
}

.plant-dashboard .solar-card-value .solar-unit {
  font-size: 10px;
  font-weight: 400;
  color: #a5c9ff;
  margin-left: 6px;
}

/* 子信息 (变化量/辅助) */
.plant-dashboard .solar-card-sub {
  font-size: 0.8rem;
  color: rgba(160, 200, 240, 0.3);
  letter-spacing: 0.5px;
  margin-top: 2px;
}

.plant-dashboard .solar-card-sub .solar-highlight {
  color: #00d4ff;
}

.plant-dashboard .progress-track {
  width: 100%;
  height: 16px;
  background: rgba(30, 80, 130, 0.25);
  border-radius: 40px;
  box-shadow: inset 0 4px 10px rgba(0, 0, 0, 0.5);
  position: relative;
  overflow: hidden;
  padding: 2px 2px 2px 2px;
  grid-column: 1 / -1;
}

.plant-dashboard .bar-container {
  height: 100%;
  width: 0%;
  background: linear-gradient(90deg, #b8edff, #8ce2ff, #0084f7);
  border-radius: 40px;
  transition: width 0.8s cubic-bezier(0.25, 0.8, 0.25, 1);
  box-shadow: 0 0 16px rgba(50, 150, 255, 0.25);
}

.plant-dashboard .bar-container::after {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 60%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.15), transparent);
  animation: plant-shimmer 2.8s infinite;
  border-radius: 40px;
}

@keyframes plant-shimmer {
  0% {
    left: -100%;
  }
  100% {
    left: 200%;
  }
}
</style>

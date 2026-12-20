<template>
  <div ref="dashboard" class="home-display" id="screen" lang="zh-CN">
    <!-- 顶部 -->
    <header>
      <svg class="header-frame" viewBox="0 0 1920 82" preserveAspectRatio="none" aria-hidden="true">
        <path fill="#020e2e" d="M0 0h1920v61h-695l-12 21h-18l-8-11H701l-8 11h-19l-12-21H0z" />
        <g fill="none" stroke="#1e6fff" stroke-width="1">
          <path d="M0 61h662M1225 61h695M626 0l48 82h19l8-11h486l8 11h18l44-82" />
          <path d="M702 76h480M243 18l25 25M437 18l25 25M1450 18l-25 25M1646 18l-25 25" />
        </g>
      </svg>
      <div class="header-left">
        <div class="meta-info">
          <span>
            <strong>PLANT STATUS: </strong>{{ ' ' }}
            <span class="dot yellow" id="statusDot"></span>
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
      <SherTopic variant="home" />

      <HeadcountTopic variant="home" />

      <div class="card container-operation" style="border: 0px">
        <ProductionLineTopic v-for="line in [11, 12, 13, 14, 15]" :key="line" :line="line" variant="home" />
      </div>

      <CustomerQualityTopic variant="home" />

      <CapacityTopic variant="home" />

      <QrOsfTopic variant="home" />

      <SolarTopic variant="home" />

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

      <SafetyDaysTopic variant="home" />
      <ProductPortfolioTopic variant="home" />
      <EnergyIntensityTopic variant="home" />
      <ConcernIndexTopic variant="home" />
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
  // 1. 适配：scale 缩放
  const designWidth = 3840,
    designHeight = 2160;
  function setScale() {
    const scale = Math.min(window.innerWidth / designWidth, window.innerHeight / designHeight);
    const screen = root;
    screen.style.transform = `scale(${scale})`;
    screen.style.transformOrigin = 'left top';
    screen.style.left = '50%';
    screen.style.top = '50%';
    screen.style.marginLeft = -(designWidth * scale) / 2 + 'px';
    screen.style.marginTop = -(designHeight * scale) / 2 + 'px';
  }
  setScale();

  // ----- 2. 定义获取数据的函数（模拟 REST API） -----
  // 实际部署时，将此 URL 替换为真实的后端 API 地址
  const API_URL = '/api/dashboard/'; // 此处替换为你的真实接口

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
      console.log(data);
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
      //console.log(data);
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
    honorTimer = setInterval(nextHonor, 60000);
  }

  // ============================================================
  //  2. EHSS Incident Triangle (倒置漏斗图)
  // ============================================================
  function getConfig(layers, baseWidth, height, gap, wingWidth, space, rightGroups, data) {
    return {
      layers: parseInt(layers),
      baseWidth: parseInt(baseWidth),
      height: parseInt(height),
      gap: parseInt(gap),
      wingWidth: parseInt(wingWidth),
      space: parseInt(space),
      rightGroups: parseInt(rightGroups),
      colors: ['rgba(0,8,42,0)', 'rgb(0, 119, 175)', 'rgb(0, 159, 233)', 'rgb(89, 202, 255)', 'rgb(185, 187, 190)', 'rgb(124, 126, 129)'],
      showText: true,
      padding: 10,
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
                    .polygon-text { font-family: Arial, sans-serif; font-size: 48px; font-weight: bold; fill: #D8D9DF; text-anchor: middle; dominant-baseline: central; pointer-events: none; text-shadow: 0 1px 4px rgba(0,0,0,0.8); }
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
      const config = getConfig(6, 600, 670, 15, 120, 20, 2, data);
      const svgStr = generatePyramid(config);
      $('svg-container').innerHTML = svgStr;
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  // ============================================================
  //  5. 产线仪表盘 L11~L15
  // ============================================================

  // 辅助: 格式化百分比 (保留整数)

  // ============================================================
  //  初始化
  // ============================================================
  updateHeaderTime();

  // ============================================================
  //  窗口自适应 & 交互
  // ============================================================
  const handleResize = () => setScale();
  window.addEventListener('resize', handleResize);
  cleanup = () => {
    controller.abort();
    clearInterval(intervalId);
    clearInterval(intervalId2);
    clearInterval(clockTimer);
    clearInterval(honorTimer);
    window.removeEventListener('resize', handleResize);
  };
});
onBeforeUnmount(() => cleanup());
</script>

<style>
body:has(.home-display) {
  margin: 0;
  background: #07084a;
  overflow: hidden;
}
.home-display {
  font-weight: normal;
  line-height: normal;
  text-size-adjust: auto;
}
.home-display .card {
  color: inherit;
  background-color: transparent;
  overflow-wrap: normal;
}
.home-display .dashboard-update-status {
  color: #ffd879;
  font-size: 0.6em;
  letter-spacing: normal;
  overflow-wrap: anywhere;
}

@media (prefers-reduced-motion: reduce) {
  .home-display .ticker,
  .home-display .scroll-list,
  .home-display .ws-dot,
  .home-display .dot {
    animation-play-state: paused !important;
  }
}

.home-display,
.home-display * {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
.home-display {
  background: #07084a; /* 深色底 */
  overflow: hidden; /* 关键：禁止滚动 */
  font-family: 'Noto Sans', 'Noto Sans SC', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #d8d9df;
  position: absolute;
  width: 3840px;
  height: 2160px;
}
/* 顶部标题栏 */
.home-display header {
  height: 160px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-weight: bold;
  position: relative;
  z-index: 10;
  padding: 0 80px 20px 20px;
}

.home-display .header-frame {
  position: absolute;
  left: 0;
  top: 0;
  width: 100%;
  height: 164px;
  pointer-events: none;
}

.home-display header > div {
  position: relative;
}

.home-display .header-left {
  font-size: 36px;
  color: #a5c9ff;
  width: 30%;
  letter-spacing: 2px;
}

.home-display .header-center {
  font-size: 60px;
  font-weight: bold;
  color: #a5c9ff;
  width: 40%;
  text-shadow: 0 0 20px rgba(0, 210, 255, 0.5);
  letter-spacing: 12px;
  text-align: center;
}

.home-display .header-right {
  display: flex;
  justify-content: flex-end;
  width: 30%;
  gap: 1.2vw;
  font-size: 36px;
  color: rgba(200, 230, 255, 0.7);
  flex-wrap: wrap;
}

.home-display .header-time {
  color: #7bdcff;
  letter-spacing: 1px;
  padding: 0.2vh 0.6vw;
  border-radius: 4px;
  border: 1px solid rgba(0, 200, 255, 0.08);
}

.home-display .ws-status {
  display: flex;
  align-items: center;
  gap: 0.3vw;
  color: #d8d9df;
  /*background: rgba(0, 255, 100, 0.05);*/
  padding: 0.2vh 0.6vw;
  border-radius: 20px;
  border: 1px solid rgba(0, 255, 100, 0.1);
}

.home-display .ws-dot {
  width: 0.7vh;
  height: 0.7vh;
  border-radius: 50%;
  background: #13eb49;
  box-shadow: 0 0 10px #13eb49;
  animation: pulse-dot 2s infinite;
}

.home-display .ws-dot.warning {
  background: #ffcd00;
  box-shadow: 0 0 10px #ffcd00;
  animation: pulse-dot 1.5s infinite;
}

.home-display .ws-dot.error {
  background: #e652ff;
  box-shadow: 0 0 10px #e652ff;
  animation: pulse-dot-error 1s infinite;
}

.home-display .ws-dot.connecting {
  background: #ffcd00;
  box-shadow: 0 0 10px #ffcd00;
  animation: pulse-dot 1s infinite;
}
/* ================= 24x12 网格布局 ================= */
.home-display .dashboard-grid {
  flex: 1;
  padding: 20px;
  display: grid;
  grid-template-columns: repeat(24, 1fr);
  grid-template-rows: repeat(12, 1fr);
  gap: 40px;
  width: 100%;
  height: calc(90% - 40px);
}

/* ================= 容器（卡片）样式 ================= */
.home-display .card {
  border: 1px solid rgba(0, 150, 255, 0.25);
  border-radius: 4px;
  position: relative;
  display: flex;
  flex-direction: column;
  box-shadow: inset 0 0 30px rgba(0, 100, 200, 0.1);
}

/* 科技感边框高亮角 */
.home-display .card::before {
  content: '';
  position: absolute;
  top: -1px;
  left: -1px;
  width: 18px;
  height: 18px;
  /*border-top: 2px solid #00d2ff;
      border-left: 2px solid #00d2ff;*/
}

.home-display .card::after {
  content: '';
  position: absolute;
  bottom: -1px;
  right: -1px;
  width: 18px;
  height: 18px;
  /*border-bottom: 2px solid #00d2ff;
      border-right: 2px solid #00d2ff;*/
}

.home-display .card-title {
  height: 70px;
  line-height: 70px;
  text-align: center;
  font-size: 30px;
  font-weight: bold;
  color: #d8d9df;
  background: linear-gradient(90deg, transparent, rgba(0, 150, 255, 0.2), transparent);
  border-bottom: 1px solid rgba(0, 150, 255, 0.15);
  letter-spacing: 1px;
}

.home-display .card-content {
  flex: 1;
  position: relative;
  width: 100%;
  height: 100%;
  padding: 0 0 0px 0;
}

.home-display .echarts-box {
  width: 100%;
  height: 100%;
}

/* ================= 容器定位 (基于 24x12 网格) ================= */
.home-display .container-sher {
  grid-column: 1 / 5;
  grid-row: 1 / 4;
}

/* 3列 x 8行 */
.home-display .container-triangle {
  grid-column: 5 / 9;
  grid-row: 1 / 4;
}

/* 3列 x 8行 */
.home-display .container-headcount {
  grid-column: 1 / 5;
  grid-row: 4 / 6;
}

/* 2列 x 4行 (原8行截断适配) */
.home-display .container-safety {
  grid-column: 5 / 9;
  grid-row: 4 / 6;
}

/* 3列 x 8行 */
.home-display .container-operation {
  grid-column: 9 / 25;
  grid-row: 1 / 6;
  width: 100%;
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 24px;
  background: transparent;
}

/* 5列 x 12行 (原16行截断适配) */
.home-display .container-customer-voice-iqc {
  grid-column: 1 / 5;
  grid-row: 6 / 9;
}

/* 3列 x 4行 (原8行截断适配) */
.home-display .container-npi {
  grid-column: 5 / 9;
  grid-row: 6 / 9;
}

/* 3列 x 4行 (原8行截断适配) */
.home-display .container-ttfg {
  grid-column: 14 / 20;
  grid-row: 6 / 9;
}

/* 3列 x 12行 (原16行截断适配) */
.home-display .container-intensity {
  grid-column: 20 / 25;
  grid-row: 6 / 9;
}

/* 3列 x 12行 (原16行截断适配) */
.home-display .container-qrosf {
  grid-column: 9 / 14;
  grid-row: 6 / 9;
}

/* 4列 x 8行 */
.home-display .container-concern {
  grid-column: 1 / 9;
  grid-row: 9 / 13;
}

/* 4列 x 8行 */
.home-display .container-solar {
  grid-column: 12 / 25;
  grid-row: 9 / 13;
}

/* 4列 x 4行 (原13行截断适配) */
.home-display .container-recognition {
  grid-column: 9 / 12;
  grid-row: 9 / 13;
}

/* ================= Footer 区域 ================= */
.home-display .footer {
  width: 100%;
  flex-shrink: 0;
  height: 90px;
  margin-top: 2px;
  border-radius: 8px;
  border-top: 1px solid rgba(0, 180, 255, 0.03);
  display: flex;
  align-items: center;
  padding: 0 0;
  font-size: 36px;
  color: #00bfff;
  overflow: hidden;
  position: relative;
  backdrop-filter: blur(4px);
  z-index: 1;
}
.home-display .footer .ticker {
  width: 100%;
  white-space: nowrap;
  animation: home-display-ticker-scroll 60s linear infinite;
  letter-spacing: 0.5px;
}
.home-display .footer .ticker span {
  justify-content: flex-end;
  margin: 0 20px;
  color: #d8d9df;
}
.home-display .footer .ticker .ALARM {
  color: #ffcd00;
}
.home-display .footer .ticker .NOTICE {
  color: #00bfff;
}
@keyframes home-display-ticker-scroll {
  0% {
    transform: translateX(100%);
  }
  100% {
    transform: translateX(-100%);
  }
}
.home-display .footer .update-time {
  margin-left: auto;
  font-size: 24px;
  color: #00bfff;
  flex-shrink: 0;
  padding-left: 14px;
  white-space: nowrap;
}

.home-display #svg-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  border-radius: 16px;
  padding: 20px 0 20px 0;
  margin-bottom: 10px;
}
.home-display svg {
  display: block;
  border-radius: 8px;
  width: 100%;
  height: 100%;
}

/* ===== 表彰跑马灯 (垂直单条) ===== */
.home-display .marquee-wrap {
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
.home-display .marquee-track {
  width: 100%;
  height: 100%;
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.home-display .marquee-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 2px;
  padding: 6px 6px;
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
.home-display .marquee-item.active {
  opacity: 1;
  transform: translate(-50%, -50%) scale(1);
}
.home-display .marquee-item.exit {
  opacity: 0;
  transform: translate(-50%, -50%) scale(0.9);
}
.home-display .marquee-item .info {
  text-align: center;
  width: 100%;
  padding: 0 2px;
}
.home-display .marquee-item .info .name {
  font-size: 26px;
  font-weight: 600;
  color: #d8d9df;
  letter-spacing: 0.5px;
}
.home-display .marquee-item .info .dept {
  font-size: 26px;
  color: #d8d9df;
  letter-spacing: 0.3px;
}
.home-display .marquee-item .info .desc {
  font-size: 26px;
  color: #d8d9df;
  margin-top: 2px;
  letter-spacing: 0.3px;
  padding: 2px 10px;
  border-radius: 12px;
  display: inline-block;
  border: 1px solid rgba(0, 180, 255, 0.03);
}
.home-display .marquee-dots {
  position: absolute;
  bottom: 5px;
  display: flex;
  gap: 4px;
  justify-content: center;
  width: 100%;
}
.home-display .marquee-dots .dot {
  width: 4px;
  height: 4px;
  border-radius: 50%;
  background: rgba(0, 180, 255, 0.1);
  transition: all 0.3s;
}
.home-display .marquee-dots .dot.active {
  background: #00bfff;
  box-shadow: 0 0 10px rgba(0, 180, 255, 0.2);
}

.home-display .photo-wrapper {
  position: relative;
  width: 300px;
  height: 400px;
  margin: 0 4px 14px;
  border-radius: 24px;
  background: rgba(0, 200, 255, 0.04);
  border: 2px solid rgba(0, 200, 255, 0.08);
  overflow: hidden;
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.3);
}

.home-display .photo-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center 30%;
  display: block;
}

/* 如果图片加载失败，显示占位 */
.home-display .photo-placeholder {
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

.home-display .photo-placeholder span {
  font-size: 0.8rem;
  margin-top: 8px;
  color: rgba(160, 200, 240, 0.15);
}

/* 姓名 + 称号 */
.home-display .name {
  font-size: 26px;
  font-weight: 700;
  color: #e8f4ff;
  letter-spacing: 3px;
  margin-bottom: 4px;
  text-shadow: 0 0 30px rgba(0, 180, 255, 0.08);
}

/* 分割装饰线 */
.home-display .divider {
  width: 60px;
  height: 2px;
  margin: 0 auto 5px;
  background: linear-gradient(90deg, transparent, #00bfff, transparent);
  opacity: 0.25;
  border-radius: 4px;
}

/* 介绍文本 */
.home-display .bio {
  font-size: 26px;
  line-height: 1.8;
  color: #d8d9df;
  letter-spacing: 0.5px;
  margin-bottom: 4px;
  text-align: left;
  padding: 0 4px;
}

.home-display .bio strong {
  color: #d8d9df;
  font-weight: 600;
}

@keyframes home-display-scroll-left {
  0% {
    transform: translateX(100%);
  }

  100% {
    transform: translateX(-100%);
  }
}

/* 仪表盘容器 — 固定比例 1:1 */
.home-display .gauge-wrapper {
  width: 100%;
  aspect-ratio: 1 / 1;
  margin: 0 0 0;
  padding: 0;
  box-shadow:
    inset 0 8px 18px rgba(0, 0, 0, 0.8),
    0 0 0 1px rgba(0, 150, 255, 0.1);
}

.home-display .gauge-chart {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: transparent;
}

/* 信息行 — 产能/转速/功率/频率 */
.home-display .info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 5px 10px;
  margin-top: 0;
  padding: 4px 2px 2px;
  border-radius: 20px;
  backdrop-filter: blur(2px);
  border: 1px solid rgba(64, 164, 255, 0.08);
}

.home-display .info-item {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: left;
  padding: 8px 0;
  border-radius: 12px;
  background: rgba(10, 30, 50, 0.3);
  transition: background 0.2s;
}

.home-display .info-item:hover {
  background: rgba(30, 80, 130, 0.25);
}

.home-display .info-label {
  font-size: 26px;
  font-weight: 400;
  text-transform: uppercase;
  letter-spacing: 2px;
  color: #d8d9df;
  opacity: 0.7;
  padding: 0 5px;
}

.home-display .info-value {
  font-size: 26px;
  font-weight: 600;
  text-transform: uppercase;
  color: #d8d9df;
  text-shadow: 0 0 8px rgba(0, 140, 255, 0.2);
  line-height: 1.4;
  letter-spacing: 2px;
}

.home-display .info-value small {
  font-size: 26px;
  font-weight: 300;
  color: #d8d9df;
  margin-left: 8px;
}

.home-display .progress-track {
  width: 100%;
  height: 32px;
  background: rgba(30, 80, 130, 0.25);
  border-radius: 60px;
  box-shadow: inset 0 4px 10px rgba(0, 0, 0, 0.5);
  position: relative;
  overflow: hidden;
  padding: 4px 4px 4px 4px;
  grid-column: 1 / -1;
}

.home-display .bar-container {
  height: 100%;
  width: 0%;
  background: linear-gradient(90deg, #b8edff, #8ce2ff, #0084f7);
  border-radius: 60px;
  transition: width 0.8s cubic-bezier(0.25, 0.8, 0.25, 1);
  box-shadow: 0 0 16px rgba(50, 150, 255, 0.25);
}

.home-display .bar-container::after {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 60%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.15), transparent);
  animation: home-display-shimmer 2.8s infinite;
  border-radius: 40px;
}

@keyframes home-display-shimmer {
  0% {
    left: -100%;
  }
  100% {
    left: 200%;
  }
}

.home-display .meta-info .dot {
  display: inline-block;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background: #3a7a9a;
}

.home-display .meta-info .dot.green {
  background: #00c9a7;
  box-shadow: 0 0 12px rgba(0, 255, 200, 0.3);
}
.home-display .meta-info .dot.red {
  background: #ff5a5a;
  box-shadow: 0 0 12px rgba(255, 50, 50, 0.3);
}
.home-display .meta-info .dot.yellow {
  background: #e6b800;
  box-shadow: 0 0 12px rgba(255, 200, 0, 0.3);
}

/* ===== SOLAR 卡片 ===== */

.home-display .solar-grid {
  height: 100%;
  display: grid;
  grid-template-columns: 6fr 3fr;
  gap: 12px;
  align-items: center;
}

.home-display .solar-label-grid {
  display: grid;
  grid-template-columns: 2fr 2fr;
  gap: 15px;
  align-items: center;
}

.home-display .solar-title {
  grid-column: span 2;
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(4px);
  -webkit-backdrop-filter: blur(4px);
  border-radius: 24px;
  padding: 20px 10px 10px 20px;
  border: 1px solid rgba(0, 200, 255, 0.04);
  transition: all 0.25s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 20px;
  font-size: 26px;
  font-weight: bold;
  text-transform: uppercase;
  letter-spacing: 2px;
  color: #d8d9df;
  text-align: center;
}

.home-display .solar-card {
  background: rgba(10, 30, 60, 0.4);
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border-radius: 24px;
  padding: 10px 10px 10px 10px;
  border: 2px solid rgba(0, 200, 255, 0.04);
  transition: all 0.25s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  margin: 0 20px;
}

.home-display .solar-card:hover {
  transform: translateY(-4px);
  border-color: rgba(0, 200, 255, 0.08);
  box-shadow: 0 16px 48px rgba(0, 0, 0, 0.3);
}

/* 卡片顶部：图标 + 标签 */
.home-display .solar-card-top {
  display: flex;
  align-items: center;
  gap: 28px;
  margin-bottom: 24px;
}

.home-display .solar-card-icon {
  width: 60px;
  height: 60px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 26px;
  flex-shrink: 0;
  background: rgba(0, 200, 255, 0.04);
  border: 1px solid rgba(0, 200, 255, 0.04);
}

/* 不同卡片的图标背景色（微弱区别） */
.home-display .solar-card:nth-child(1) .card-icon {
  background: rgba(255, 200, 0, 0.06);
  border-color: rgba(255, 200, 0, 0.06);
}
.home-display .solar-card:nth-child(2) .card-icon {
  background: rgba(0, 200, 255, 0.06);
  border-color: rgba(0, 200, 255, 0.06);
}
.home-display .solar-card:nth-child(3) .card-icon {
  background: rgba(0, 255, 150, 0.06);
  border-color: rgba(0, 255, 150, 0.06);
}
.home-display .solar-card:nth-child(4) .card-icon {
  background: rgba(255, 150, 50, 0.06);
  border-color: rgba(255, 150, 50, 0.06);
}

.home-display .solar-card-label {
  font-size: 26px;
  color: #d8d9df;
  letter-spacing: 2px;
  text-transform: uppercase;
}

/* 数值 */
.home-display .solar-card-value {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 26px;
  font-weight: 700;
  color: #d8d9df;
  letter-spacing: 2px;
  margin-bottom: 8px;
  line-height: 1.2;
}

.home-display .solar-card-value .solar-unit {
  font-size: 24px;
  font-weight: 400;
  color: #d8d9df;
  margin-left: 12px;
}

/* 子信息 (变化量/辅助) */
.home-display .solar-card-sub {
  font-size: 0.8rem;
  color: rgba(160, 200, 240, 0.3);
  letter-spacing: 0.5px;
  margin-top: 2px;
}

.home-display .solar-card-sub .solar-highlight {
  color: #d8d9df;
}
</style>

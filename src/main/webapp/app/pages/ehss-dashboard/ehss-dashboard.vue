<template>
  <div ref="dashboard" class="ehss-dashboard" id="screen" lang="zh-CN">
    <header style="position: relative">
      <div class="header">EHSS DIGITAL DASHBOARD</div>
      <div class="dashboard-update-status" id="dashboardUpdateStatus" role="status" style="position: absolute; left: 20px; bottom: 0"></div>
    </header>
    <main class="main">
      <SherTopic variant="ehss" :refresh-interval="72000000" />

      <div class="card container-operation">
        <div class="card-title" id="container-operation-title">OBERVATIONS & HAZARDS</div>
        <div class="container-concernlabel">
          <div class="kpi-card">
            <div class="number" id="total">--</div>
            <div class="label">YTD TOTAL</div>
          </div>
          <div class="kpi-card" style="border-bottom-color: #ffcd00">
            <div class="number" id="on-time-closure-rate">--</div>
            <div class="label">ON-TIME CLOSURE RATE</div>
          </div>
          <div class="kpi-card" style="border-bottom-color: #13eb49">
            <div class="number" id="participation-rate">--</div>
            <div class="label">PARTICIPATION RATE</div>
          </div>
          <div class="kpi-card" style="border-bottom-color: #e652ff">
            <div class="number" id="per-capita">--</div>
            <div class="label">PER CAPITA</div>
          </div>
        </div>
      </div>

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

      <SafetyDaysTopic variant="ehss" :refresh-interval="72000000" />
      <div class="card container-lfi">
        <div class="card-title" id="chart-lfi-title">LEARNING FROM INCIDENTS</div>
        <div class="card-content" id="carousel" role="region" aria-label="图片轮播展示">
          <!-- 加载占位（纯装饰） -->
          <div class="loading-placeholder" id="carouselStatus" role="status">载入中</div>

          <!-- ===== 图片轨道 ===== -->
          <div class="carousel-track" id="track">
            <!-- 幻灯片由 JS 动态生成 -->
          </div>

          <!-- ===== 导航箭头 ===== -->
          <button class="arrow prev" id="prevBtn" aria-label="上一张">‹</button>
          <button class="arrow next" id="nextBtn" aria-label="下一张">›</button>

          <!-- ===== 底部控制区 ===== -->
          <div class="carousel-controls">
            <!-- 指示器小圆点 -->
            <div class="dots" id="dotsContainer"></div>

            <!-- 页码 -->
            <div class="slide-counter" id="slideCounter"><span id="currentNum">1</span> / <span id="totalNum">0</span></div>
          </div>

          <!-- ===== 底部进度条 ===== -->
          <div class="progress-bar" id="progressBar"></div>
        </div>
      </div>

      <div class="card container-concern">
        <div class="card-title" id="chart-concern-title">CONCERN REPORTED</div>
        <div class="table-wrapper">
          <!-- 表格区域 -->
          <!-- 固定表头 -->
          <div class="table-header">
            <div class="th-desc">Description</div>
            <div class="th-owner">Submitter</div>
            <div class="th-follower">Owner</div>
            <div class="th-status">Status</div>
          </div>

          <!-- 滚动体 -->
          <div class="scroll-body" id="scrollBody">
            <div class="scroll-list" id="scrollList">
              <!-- 由 JS 动态渲染，两份数据实现无缝滚动 -->
            </div>
          </div>
        </div>
      </div>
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
  const updateDashboard = DashboardCommon.createRefresh(
    [renderTriangle, renderSummarySuggestions, renderSuggestions, updateShortMessage, initMarquee],
    $('dashboardUpdateStatus'),
  );

  // ----- 4. 启动周期性刷新（轮询） -----
  // 立即执行一次，避免首次空白
  updateDashboard();

  // 设定定时器，每 5000ms (5秒) 刷新一次
  const intervalId = setInterval(updateDashboard, 72000000);

  // ----- 5. 清理（可选） -----
  // 当页面关闭或切换时，清除定时器，避免内存泄漏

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
      colors: ['#07084A', 'rgb(0, 119, 175)', 'rgb(0, 159, 233)', 'rgb(89, 202, 255)', 'rgb(185, 187, 190)', 'rgb(124, 126, 129)'],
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
                    .polygon-text { font-family: Arial, sans-serif; font-size: 36px; font-weight: bold; fill: #ffffff; text-anchor: middle; dominant-baseline: central; pointer-events: none; text-shadow: 0 1px 4px rgba(0,0,0,0.8); }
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
      const config = getConfig(6, 560, 700, 20, 90, 20, 2, data);
      const svgStr = generatePyramid(config);
      $('svg-container').innerHTML = svgStr;
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  // ============================================================
  //  3. 表彰数据 (跑马灯)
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
      console.log(data);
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
  //  16. 安全天数动态更新
  // ============================================================
  async function renderSummarySuggestions() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'CONCERN_INDEX', {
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
      $('total').textContent = data.concern_index.subTopicMap.total.values[3];
      console.log(data.concern_index.subTopicMap.total.values[3]);
      $('per-capita').textContent = data.concern_index.subTopicMap.pc.values[3];
      console.log(data.concern_index.subTopicMap.pc.values[3]);
      $('participation-rate').textContent = Math.round(data.concern_index.subTopicMap.pr.values[3]) + '%';
      console.log(data.concern_index.subTopicMap.pr.values[3]);
      $('on-time-closure-rate').textContent = Math.round(data.concern_index.subTopicMap.otcr.values[3]) + '%';
      console.log(data.concern_index.subTopicMap.otcr.values[3]);
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }
  // ============================================================
  //  17. 表格数据
  // ============================================================

  // 状态映射
  const statusMap = {
    TODO: { label: '待办', cls: 'NEW' },
    PROGRESS: { label: '进行中', cls: 'INPROGRESS' },
    DONE: { label: '已完成', cls: 'CLOSED' },
    PENDING: { label: '待定', cls: 'PENDING' },
  };

  // 渲染单行
  function renderRow(item) {
    const statusInfo = statusMap[item.status] || statusMap.TODO;
    return `
        <div class="action-row status-${statusInfo.cls.toLowerCase()}">
          <div class="col-desc">
            ${escapeText(item.description)}
          </div>
          <div class="col-owner">
            ${escapeText(item.submitter?.fullName)}
          </div>
          <div class="col-follower">
            ${escapeText(item.owner?.fullName)}
          </div>
          <div class="col-status">
            <span class="status-badge ${statusInfo.cls.toLowerCase()}">
              <span class="dot"></span> ${statusInfo.label}
            </span>
          </div>
        </div>
      `;
  }

  function escapeText(value) {
    const element = document.createElement('div');
    element.textContent = value ?? '';
    return element.innerHTML;
  }

  // DOM 引用
  const listEl = $('scrollList');
  const title = $('chart-concern-title');

  // 构建列表 (两份实现无缝)
  async function renderSuggestions() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'CONCERNS_REPORTED', {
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
      let concerns = data.concerns_reported.subTopicMap.ongoing.values[0];
      //console.log(concerns);
      title.textContent = data.concerns_reported.title;
      let html = concerns.map(item => renderRow(item)).join('');
      html += concerns.map(item => renderRow(item)).join('');
      listEl.innerHTML = html;
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }
  // ============================================================
  //  1. 配置 ———— 在这里替换成你的图片列表
  // ============================================================
  async function updateShortMessage() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'SHORT_MESSAGE', {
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

      const track = $('footerTicker');
      DashboardCommon.renderTicker(track, data.short_message.subTopicMap.short_message.values[0]);
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  //////////////////////////
  // ============================================================
  //  1. 配置 ———— 在这里替换成你的图片列表
  // ============================================================
  let IMAGES = [];

  // ============================================================
  //  2. 轮播配置参数
  // ============================================================
  const CONFIG = {
    interval: 300000, // 自动切换间隔 (ms)
    transitionDuration: 900, // 过渡动画时长 (ms) 需与 CSS 匹配
    pauseOnHover: true, // 鼠标悬停暂停
    showArrows: true, // 显示箭头
    autoplay: true, // 自动播放
    loop: true, // 循环
  };

  // ============================================================
  //  3. DOM 引用
  // ============================================================
  const track = $('track');
  const dotsContainer = $('dotsContainer');
  const prevBtn = $('prevBtn');
  const nextBtn = $('nextBtn');
  const progressBar = $('progressBar');
  const currentNumEl = $('currentNum');
  const totalNumEl = $('totalNum');

  // ============================================================
  //  4. 状态
  // ============================================================
  let currentIndex = 0;
  let totalSlides = IMAGES.length;
  let timer = null;
  let progressTimer = null;
  let isTransitioning = false;
  let isPaused = false;

  // ============================================================
  //  5. 渲染幻灯片 & 指示器
  // ============================================================
  async function renderSlides() {
    try {
      // 2. 发起请求，等待响应
      const response = await fetch(API_URL + 'LEARNING_FROM_INCIDENTS', {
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
      // 清空轨道
      track.innerHTML = '';

      IMAGES = data.learning_from_incidents.subTopicMap.lfi.values[0];
      totalSlides = IMAGES.length;
      $('chart-lfi-title').textContent = data.learning_from_incidents.title;
      IMAGES.forEach((imgData, index) => {
        const slide = document.createElement('div');
        slide.className = 'slide';
        slide.dataset.index = index;

        // 图片
        const img = document.createElement('img');
        img.src = imgData.src;
        img.alt = imgData.title || `图片 ${index + 1}`;
        img.loading = 'eager';

        // 信息层
        const info = document.createElement('div');
        info.className = 'slide-info';
        const h2 = document.createElement('h2');
        h2.textContent = imgData.title || ` `;
        const p = document.createElement('p');
        p.textContent = imgData.desc || '';

        info.appendChild(h2);
        info.appendChild(p);

        slide.appendChild(img);
        slide.appendChild(info);
        track.appendChild(slide);
      });

      // 更新总数
      totalNumEl.textContent = totalSlides;

      // 渲染指示器
      renderDots();

      // 定位到第一张
      if (totalSlides) goToSlide(0, false);
    } catch (error) {
      // 5. 统一错误处理（网络问题、解析失败等）
      console.error('API 请求失败:', error);
      throw error; // 可向上层抛出
    }
  }

  function renderDots() {
    dotsContainer.innerHTML = '';
    for (let i = 0; i < totalSlides; i++) {
      const dot = document.createElement('button');
      dot.type = 'button';
      dot.className = 'dot' + (i === 0 ? ' active' : '');
      dot.dataset.index = i;
      dot.setAttribute('aria-label', `转到第 ${i + 1} 张`);
      dot.addEventListener('click', () => {
        if (i !== currentIndex && !isTransitioning) {
          goToSlide(i);
          resetAutoplay();
        }
      });
      dotsContainer.appendChild(dot);
    }
  }

  // ============================================================
  //  6. 核心切换逻辑
  // ============================================================
  function goToSlide(index, animate = true) {
    if (index < 0) index = totalSlides - 1;
    if (index >= totalSlides) index = 0;
    if (index === currentIndex && animate === true) return;

    isTransitioning = true;

    // 更新轨道位置
    const offset = -index * 100;
    track.style.transition = animate ? `transform ${CONFIG.transitionDuration}ms cubic-bezier(0.65, 0, 0.35, 1)` : 'none';
    track.style.transform = `translateX(${offset}%)`;

    // 更新当前索引
    currentIndex = index;

    // 更新指示器
    updateDots();

    // 更新页码
    currentNumEl.textContent = index + 1;

    // 重置进度条
    resetProgressBar();

    // 解锁过渡
    if (animate) {
      transitionTimer = setTimeout(() => {
        isTransitioning = false;
      }, CONFIG.transitionDuration + 50);
    } else {
      isTransitioning = false;
    }
  }

  function updateDots() {
    const dots = dotsContainer.querySelectorAll('.dot');
    dots.forEach((dot, i) => {
      dot.classList.toggle('active', i === currentIndex);
    });
  }

  // ============================================================
  //  7. 进度条控制
  // ============================================================
  function resetProgressBar() {
    if (progressTimer) {
      cancelAnimationFrame(progressTimer);
      progressTimer = null;
    }
    progressBar.style.width = '0%';

    if (!isPaused && CONFIG.autoplay) {
      startProgressBar();
    }
  }

  function startProgressBar() {
    if (progressTimer) {
      cancelAnimationFrame(progressTimer);
      progressTimer = null;
    }

    const startTime = performance.now();
    const duration = CONFIG.interval;

    function updateProgress(now) {
      const elapsed = now - startTime;
      const progress = Math.min(elapsed / duration, 1);
      progressBar.style.width = `${progress * 100}%`;

      if (progress < 1) {
        progressTimer = requestAnimationFrame(updateProgress);
      } else {
        progressBar.style.width = '100%';
        progressTimer = null;
      }
    }

    progressTimer = requestAnimationFrame(updateProgress);
  }

  // ============================================================
  //  8. 自动播放控制
  // ============================================================
  function startAutoplay() {
    if (timer) clearInterval(timer);
    if (!CONFIG.autoplay) return;

    timer = setInterval(() => {
      if (!isPaused && !isTransitioning) {
        goToSlide(currentIndex + 1);
      }
    }, CONFIG.interval);

    // 同时启动进度条
    if (!isPaused) {
      resetProgressBar();
    }
  }

  function resetAutoplay() {
    if (timer) {
      clearInterval(timer);
      timer = null;
    }
    if (CONFIG.autoplay) {
      startAutoplay();
    }
  }

  function togglePause(pause) {
    isPaused = pause;
    if (pause) {
      // 暂停进度条
      if (progressTimer) {
        cancelAnimationFrame(progressTimer);
        progressTimer = null;
      }
      if (timer) {
        clearInterval(timer);
        timer = null;
      }
    } else {
      if (CONFIG.autoplay) {
        startAutoplay();
      }
    }
  }

  // ============================================================
  //  9. 事件绑定
  // ============================================================
  // 上一张 / 下一张
  prevBtn.addEventListener('click', () => {
    if (!isTransitioning) {
      goToSlide(currentIndex - 1);
      resetAutoplay();
    }
  });

  nextBtn.addEventListener('click', () => {
    if (!isTransitioning) {
      goToSlide(currentIndex + 1);
      resetAutoplay();
    }
  });

  // 键盘控制
  const handleKeydown = e => {
    if (e.key === 'ArrowLeft') {
      e.preventDefault();
      if (!isTransitioning) {
        goToSlide(currentIndex - 1);
        resetAutoplay();
      }
    } else if (e.key === 'ArrowRight') {
      e.preventDefault();
      if (!isTransitioning) {
        goToSlide(currentIndex + 1);
        resetAutoplay();
      }
    } else if (e.key === ' ' || e.key === 'Space') {
      e.preventDefault();
      togglePause(!isPaused);
    }
  };
  document.addEventListener('keydown', handleKeydown);

  // 鼠标悬停暂停
  const carousel = $('carousel');
  if (CONFIG.pauseOnHover) {
    carousel.addEventListener('mouseenter', () => {
      togglePause(true);
    });
    carousel.addEventListener('mouseleave', () => {
      togglePause(false);
    });
    // 触摸设备支持
    carousel.addEventListener('touchstart', () => {
      togglePause(true);
    });
    carousel.addEventListener('touchend', () => {
      togglePause(false);
    });
  }

  // 窗口变化时保持位置
  let resizeTimer;
  let resizeFrame;
  let transitionTimer;
  const handleResize = () => {
    setScale();
    clearTimeout(resizeTimer);
    resizeTimer = setTimeout(() => {
      // 重新定位，防止偏移
      const offset = -currentIndex * 100;
      track.style.transition = 'none';
      track.style.transform = `translateX(${offset}%)`;
      // 强制回流后恢复过渡
      resizeFrame = requestAnimationFrame(() => {
        track.style.transition = `transform ${CONFIG.transitionDuration}ms cubic-bezier(0.65, 0, 0.35, 1)`;
      });
    }, 150);
  };
  window.addEventListener('resize', handleResize);

  // 点击指示器已经绑定

  // ============================================================
  //  10. 初始化
  // ============================================================
  async function init() {
    try {
      await renderSlides();
      $('carouselStatus').textContent = totalSlides ? '' : '暂无图片';
    } catch {
      if (controller.signal.aborted) return;
      $('carouselStatus').textContent = '图片加载失败，请刷新页面重试';
    }
    if (controller.signal.aborted) return;
    currentNumEl.textContent = totalSlides ? 1 : 0;
    totalNumEl.textContent = totalSlides;

    if (CONFIG.autoplay && totalSlides > 1) {
      startAutoplay();
    }

    // 如果只有一张，隐藏箭头和指示器
    if (totalSlides <= 1) {
      prevBtn.style.display = 'none';
      nextBtn.style.display = 'none';
      dotsContainer.style.display = 'none';
      progressBar.style.display = 'none';
      root.querySelector('.slide-counter').style.display = 'none';
    }

    // 如果不想显示箭头，可配置
    if (!CONFIG.showArrows) {
      prevBtn.style.display = 'none';
      nextBtn.style.display = 'none';
    }

    console.log('✅ 大屏轮播已启动 | 共 ' + totalSlides + ' 张图片');
  }

  init();
  cleanup = () => {
    controller.abort();
    clearInterval(intervalId);
    clearInterval(honorTimer);
    clearInterval(timer);
    clearTimeout(resizeTimer);
    clearTimeout(transitionTimer);
    cancelAnimationFrame(progressTimer);
    cancelAnimationFrame(resizeFrame);
    document.removeEventListener('keydown', handleKeydown);
    window.removeEventListener('resize', handleResize);
  };
});
onBeforeUnmount(() => cleanup());
</script>

<style>
body:has(.ehss-dashboard) {
  margin: 0;
  background: #07084a;
  overflow: hidden;
}
.ehss-dashboard {
  font-weight: normal;
  line-height: normal;
  text-size-adjust: auto;
}
.ehss-dashboard .card {
  color: inherit;
  background-color: transparent;
  overflow-wrap: normal;
}
.ehss-dashboard .dashboard-update-status {
  color: #ffd879;
  font-size: 0.6em;
  letter-spacing: normal;
  overflow-wrap: anywhere;
}

@media (prefers-reduced-motion: reduce) {
  .ehss-dashboard .ticker,
  .ehss-dashboard .scroll-list,
  .ehss-dashboard .ws-dot,
  .ehss-dashboard .dot {
    animation-play-state: paused !important;
  }
}

.ehss-dashboard,
.ehss-dashboard * {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
.ehss-dashboard {
  background: #07084a; /* 深色底 */
  overflow: hidden; /* 关键：禁止滚动 */
  font-family: 'Noto Sans', 'Noto Sans SC', 'PingFang SC', 'Microsoft YaHei', sans-serif;
  color: #ffffff;
  position: absolute;
  /*width: 1920px;
      height: 1080px;*/
  width: 3840px;
  height: 2160px;
}
/* 顶部标题栏 */
.ehss-dashboard header {
  height: 120px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 64px;
  font-weight: bold;
  letter-spacing: 6px;
  background: url('../../../../resources/static/images/SABIC_Flowlines_Lge_Dark.png') no-repeat;
  font-family: 'Noto Sans', 'Noto Sans SC', serif;
  background-size: cover;
  background-position: center; /* 居中显示 */
}
/* ================= 24x12 网格布局 ================= */
.ehss-dashboard .main {
  flex: 1;
  padding: 20px;
  display: grid;
  grid-template-columns: repeat(24, 1fr);
  grid-template-rows: repeat(12, 1fr);
  gap: 20px;
  width: 100%;
  height: 90%;
}

/* ================= 容器（卡片）样式 ================= */
.ehss-dashboard .card {
  border: 1px solid rgba(0, 150, 255, 0.25);
  border-radius: 4px;
  position: relative;
  display: flex;
  flex-direction: column;
  box-shadow: inset 0 0 30px rgba(0, 100, 200, 0.1);
}

/* 科技感边框高亮角 */
.ehss-dashboard .card::before {
  content: '';
  position: absolute;
  top: -1px;
  left: -1px;
  width: 18px;
  height: 18px;
  /*border-top: 2px solid #00d2ff;
      border-left: 2px solid #00d2ff;*/
}

.ehss-dashboard .card::after {
  content: '';
  position: absolute;
  bottom: -1px;
  right: -1px;
  width: 18px;
  height: 18px;
  /*border-bottom: 2px solid #00d2ff;
      border-right: 2px solid #00d2ff;*/
}

.ehss-dashboard .card-title {
  height: 70px;
  line-height: 70px;
  text-align: center;
  font-size: 30px;
  font-weight: bold;
  color: #ffffff;
  background: linear-gradient(90deg, transparent, rgba(0, 150, 255, 0.2), transparent);
  border-bottom: 1px solid rgba(0, 150, 255, 0.15);
  letter-spacing: 1px;
}

.ehss-dashboard .card-content {
  flex: 1;
  position: relative;
  width: 100%;
  height: 100%;
  padding: 0 0 20px 0;
}

.ehss-dashboard .echarts-box {
  width: 100%;
  height: 100%;
}

/* ================= 容器定位 (基于 24x12 网格) ================= */
.ehss-dashboard .container-sher {
  grid-column: 1 / 5;
  grid-row: 1 / 5;
}

/* 3列 x 8行 */
.ehss-dashboard .container-triangle {
  grid-column: 5 / 10;
  grid-row: 1 / 5;
}

/* 4列 x 4行 (原13行截断适配) */
.ehss-dashboard .container-recognition {
  grid-column: 10 / 14;
  grid-row: 1 / 5;
}

/* 2列 x 4行 (原8行截断适配) */
.ehss-dashboard .container-safety {
  grid-column: 14 / 19;
  grid-row: 1 / 5;
}

/* 3列 x 8行 */
.ehss-dashboard .container-operation {
  grid-column: 19 / 25;
  grid-row: 1 / 5;
}

/* 4列 x 8行 */
.ehss-dashboard .container-lfi {
  grid-column: 1 / 14;
  grid-row: 5 / 13;
}

/* 4列 x 8行 */
.ehss-dashboard .container-concern {
  grid-column: 14 / 25;
  grid-row: 5 / 13;
}

.ehss-dashboard .container-concernlabel {
  flex: 1;
  position: relative;
  height: 100%;
  grid-template-columns: repeat(2, 1fr);
  gap: 40px;
  background: transparent;
  z-index: 2;
  display: grid;
  flex-direction: row;
  align-items: center;
  padding: 40px;
  width: 100%;
}

/* ================= Footer 区域 ================= */
.ehss-dashboard .footer {
  width: 100%;
  flex-shrink: 0;
  height: 90px;
  margin-top: 2px;
  border-radius: 8px;
  border-top: 1px solid rgba(0, 180, 255, 0.03);
  display: flex;
  align-items: center;
  padding: 0 0;
  font-size: 30px;
  color: #3a7a9a;
  overflow: hidden;
  position: relative;
  backdrop-filter: blur(4px);
  z-index: 1;
}
.ehss-dashboard .footer .ticker {
  width: 100%;
  white-space: nowrap;
  animation: ehss-dashboard-ticker-scroll 60s linear infinite;
  letter-spacing: 0.5px;
}
.ehss-dashboard .footer .ticker span {
  justify-content: flex-end;
  margin: 0 20px;
  color: #ffffff;
}
.ehss-dashboard .footer .ticker .ALARM {
  color: #ffce00;
}
.ehss-dashboard .footer .ticker .NOTICE {
  color: #00bfff;
}
@keyframes ehss-dashboard-ticker-scroll {
  0% {
    transform: translateX(100%);
  }
  100% {
    transform: translateX(-100%);
  }
}
.ehss-dashboard .footer .update-time {
  margin-left: auto;
  font-size: 24px;
  color: #2a5a7a;
  flex-shrink: 0;
  padding-left: 14px;
  white-space: nowrap;
}

.ehss-dashboard #svg-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  border-radius: 16px;
  padding: 20px 0 20px 0;
  margin-bottom: 10px;
}
.ehss-dashboard svg {
  display: block;
  border-radius: 8px;
  width: 100%;
  height: 100%;
}

/* ===== 表彰跑马灯 (垂直单条) ===== */
.ehss-dashboard .marquee-wrap {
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
.ehss-dashboard .marquee-track {
  width: 100%;
  height: 100%;
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.ehss-dashboard .marquee-item {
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
.ehss-dashboard .marquee-item.active {
  opacity: 1;
  transform: translate(-50%, -50%) scale(1);
}
.ehss-dashboard .marquee-item.exit {
  opacity: 0;
  transform: translate(-50%, -50%) scale(0.9);
}
.ehss-dashboard .marquee-item .info {
  text-align: center;
  width: 100%;
  padding: 0 2px;
}
.ehss-dashboard .marquee-item .info .name {
  font-size: 26px;
  font-weight: 600;
  color: #ffffff;
  letter-spacing: 0.5px;
}
.ehss-dashboard .marquee-item .info .dept {
  font-size: 26px;
  color: #ffffff;
  letter-spacing: 0.3px;
}
.ehss-dashboard .marquee-item .info .desc {
  font-size: 26px;
  color: #ffffff;
  margin-top: 2px;
  letter-spacing: 0.3px;
  padding: 2px 10px;
  border-radius: 12px;
  display: inline-block;
  border: 1px solid rgba(0, 180, 255, 0.03);
}
.ehss-dashboard .marquee-dots {
  position: absolute;
  bottom: 5px;
  display: flex;
  gap: 4px;
  justify-content: center;
  width: 100%;
}
.ehss-dashboard .marquee-dots .dot {
  width: 4px;
  height: 4px;
  border-radius: 50%;
  background: rgba(0, 180, 255, 0.1);
  transition: all 0.3s;
}
.ehss-dashboard .marquee-dots .dot.active {
  background: #00d4ff;
  box-shadow: 0 0 10px rgba(0, 180, 255, 0.2);
}

.ehss-dashboard .photo-wrapper {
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

.ehss-dashboard .photo-wrapper img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center 30%;
  display: block;
}

/* 如果图片加载失败，显示占位 */
.ehss-dashboard .photo-placeholder {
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

.ehss-dashboard .photo-placeholder span {
  font-size: 0.8rem;
  margin-top: 8px;
  color: rgba(160, 200, 240, 0.15);
}

/* 姓名 + 称号 */
.ehss-dashboard .name {
  font-size: 26px;
  font-weight: 700;
  color: #e8f4ff;
  letter-spacing: 3px;
  margin-bottom: 4px;
  text-shadow: 0 0 30px rgba(0, 180, 255, 0.08);
}

/* 分割装饰线 */
.ehss-dashboard .divider {
  width: 60px;
  height: 2px;
  margin: 0 auto 5px;
  background: linear-gradient(90deg, transparent, #00d4ff, transparent);
  opacity: 0.25;
  border-radius: 4px;
}

/* 介绍文本 */
.ehss-dashboard .bio {
  font-size: 26px;
  line-height: 1.8;
  color: #ffffff;
  letter-spacing: 0.5px;
  margin-bottom: 4px;
  text-align: left;
  padding: 0 4px;
}

.ehss-dashboard .bio strong {
  color: #ffffff;
  font-weight: 600;
}

@keyframes ehss-dashboard-scroll-left {
  0% {
    transform: translateX(100%);
  }

  100% {
    transform: translateX(-100%);
  }
}

/* ===== 表格 ===== */
/* 表格容器 — 核心 */
.ehss-dashboard .table-wrapper {
  position: relative;
  width: 100%;
  height: 100%;
  border-radius: 12px;
  border: 1px solid rgba(0, 200, 255, 0.06);
  overflow: hidden;
  padding: 4px 0 20px;
}

/* 固定表头 */
.ehss-dashboard .table-header {
  display: grid;
  grid-template-columns: 4fr 1fr 1fr 1fr;
  gap: 12px;
  padding: 4px 12px;
  background: rgba(8, 18, 124, 0.5);
  backdrop-filter: blur(6px);
  border-bottom: 2px solid rgba(10, 33, 204, 0.08);
  position: sticky;
  top: 0;
  z-index: 5;
  font-weight: 600;
  font-size: 26px;
  letter-spacing: 1px;
  color: #ffffff;
  text-transform: uppercase;
}

.ehss-dashboard .table-header .th-desc {
  text-align: center;
}
.ehss-dashboard .table-header .th-owner {
  text-align: left;
}
.ehss-dashboard .table-header .th-follower {
  text-align: left;
}
.ehss-dashboard .table-header .th-status {
  text-align: left;
}

/* 滚动体容器 */
.ehss-dashboard .scroll-body {
  height: 100%;
  overflow: hidden;
  position: relative;
}

/* 滚动列表 */
.ehss-dashboard .scroll-list {
  display: flex;
  flex-direction: column;
  gap: 6px;
  padding: 8px 8px 8px 8px;
  animation: ehss-dashboard-scrollUp 900s linear infinite;
  will-change: transform;
}

/* 表格行 (卡片样式) */
.ehss-dashboard .action-row {
  display: grid;
  grid-template-columns: 4fr 1fr 1fr 1fr;
  gap: 2px;
  align-items: center;
  padding: 2px 2px;
  border-radius: 12px;
  background: rgba(10, 30, 60, 0.3);
  border: 1px solid rgba(0, 200, 255, 0.04);
  border-left-width: 8px;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.ehss-dashboard .action-row:hover {
  background: rgba(0, 80, 140, 0.2);
  border-color: rgba(0, 200, 255, 0.1);
}

/* 状态边框颜色 */
.ehss-dashboard .action-row.status-new {
  border-left-color: #ffcd00;
}
.ehss-dashboard .action-row.status-inprogress {
  border-left-color: #00bfff;
}
.ehss-dashboard .action-row.status-closed {
  border-left-color: #13eb49;
}
.ehss-dashboard .action-row.status-pending {
  border-left-color: #e652ff;
}

/* 列内容 */
.ehss-dashboard .col-desc {
  font-size: 26px;
  color: #ffffff;
  letter-spacing: 0.3px;
  word-break: break-word;
  padding-right: 8px;
}

.ehss-dashboard .col-desc .tag {
  display: inline-block;
  font-size: 26px;
  background: rgba(0, 200, 255, 0.08);
  color: #ffffff;
  padding: 0 10px;
  border-radius: 20px;
  margin-left: 8px;
  letter-spacing: 0.5px;
  vertical-align: middle;
}

.ehss-dashboard .col-owner,
.ehss-dashboard .col-follower {
  font-size: 26px;
  color: #ffffff;
  display: flex;
  align-items: center;
  gap: 8px;
}

.ehss-dashboard .col-status {
  display: flex;
  align-items: center;
  gap: 8px;
  justify-content: flex-start;
}

.ehss-dashboard .status-badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 4px 4px 4px;
  border-radius: 2px;
  font-size: 26px;
  letter-spacing: 0.5px;
  background: rgba(255, 255, 255, 0.03);
  border: 1px solid rgba(255, 255, 255, 0.04);
}

.ehss-dashboard .status-badge .dot {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  display: inline-block;
}

.ehss-dashboard .status-badge.new .dot {
  background: #ffcd00;
  box-shadow: 0 0 12px rgba(255, 205, 0, 0.2);
}
.ehss-dashboard .status-badge.inprogress .dot {
  background: #00bfff;
  box-shadow: 0 0 12px rgba(0, 191, 255, 0.2);
}
.ehss-dashboard .status-badge.closed .dot {
  background: #13eb49;
  box-shadow: 0 0 12px rgba(19, 235, 73, 0.2);
}
.ehss-dashboard .status-badge.pending .dot {
  background: #e652ff;
  box-shadow: 0 0 12px rgba(230, 82, 255, 0.2);
}

/* 滚动动画 */
@keyframes ehss-dashboard-scrollUp {
  0% {
    transform: translateY(0);
  }
  100% {
    transform: translateY(-50%);
  }
}

/* 悬浮暂停 */
.ehss-dashboard .scroll-body:hover .scroll-list {
  animation-play-state: paused;
}

/* 上下遮罩 */
.ehss-dashboard .scroll-body::after {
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

.ehss-dashboard .scroll-body::before {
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
.ehss-dashboard .scroll-hint {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 1px;
  padding-top: 1px;
  border-top: 1px solid rgba(0, 200, 255, 0.04);
  color: rgba(160, 200, 240, 0.25);
  font-size: 26px;
  letter-spacing: 1px;
  flex-wrap: wrap;
  gap: 8px;
}

.ehss-dashboard .scroll-hint .stats span {
  margin-right: 24px;
  color: rgba(160, 200, 240, 0.5);
}

.ehss-dashboard .scroll-hint .stats strong {
  color: #ffffff;
  font-weight: 500;
}
/* ===== 轮播容器 ===== */
.ehss-dashboard #carousel {
  position: relative;
  width: 100%;
  height: 100%;
  overflow: hidden;
}

/* ===== 图片轨道 ===== */
.ehss-dashboard .carousel-track {
  display: flex;
  width: 100%;
  height: 100%;
  transition: transform 0.9s cubic-bezier(0.65, 0, 0.35, 1);
  will-change: transform;
}

/* ===== 每一张幻灯片 ===== */
.ehss-dashboard .slide {
  flex: 0 0 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.ehss-dashboard .slide img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  /* 大屏用 cover 铺满，保持比例裁剪 */
  display: block;
  /* 加载时淡入 */
  opacity: 0;
  animation: ehss-dashboard-fadeInImg 0.6s ease forwards;
}

/* 图片加载淡入 */
@keyframes ehss-dashboard-fadeInImg {
  0% {
    opacity: 0;
    transform: scale(1.02);
  }
  100% {
    opacity: 1;
    transform: scale(1);
  }
}

/* ===== 渐变遮罩（底部 / 边缘增强文字可读性） ===== */
.ehss-dashboard .slide::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  height: 40%;
  background: linear-gradient(to top, rgba(0, 0, 0, 0.55) 0%, transparent 100%);
  pointer-events: none;
  z-index: 1;
}

/* ===== 图片信息（可选标题/描述） ===== */
.ehss-dashboard .slide-info {
  position: absolute;
  bottom: 12%;
  left: 6%;
  z-index: 2;
  color: #ffffff;
  max-width: 60%;
  text-shadow: 0 4px 30px rgba(0, 0, 0, 0.5);
  pointer-events: none;
}

.ehss-dashboard .slide-info h2 {
  font-size: clamp(2rem, 5vw, 4.5rem);
  font-weight: 700;
  letter-spacing: 0.04em;
  margin-bottom: 0.3em;
  opacity: 0;
  transform: translateY(20px);
  animation: ehss-dashboard-slideUpText 0.7s 0.3s ease forwards;
}

.ehss-dashboard .slide-info p {
  font-size: clamp(0.9rem, 1.6vw, 1.6rem);
  opacity: 0.85;
  letter-spacing: 0.06em;
  font-weight: 300;
  transform: translateY(16px);
  animation: ehss-dashboard-slideUpText 0.7s 0.5s ease forwards;
}

@keyframes ehss-dashboard-slideUpText {
  0% {
    opacity: 0;
    transform: translateY(20px);
  }
  100% {
    opacity: 1;
    transform: translateY(0);
  }
}

/* ===== 底部控制栏 ===== */
.ehss-dashboard .carousel-controls {
  position: absolute;
  bottom: 3.5%;
  left: 0;
  right: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: clamp(8px, 1.5vw, 20px);
  z-index: 10;
  padding: 0 20px;
  flex-wrap: wrap;
}

/* ===== 指示器小圆点 ===== */
.ehss-dashboard .dots {
  display: flex;
  gap: clamp(8px, 1.2vw, 16px);
  align-items: center;
}

.ehss-dashboard .dot {
  width: clamp(8px, 0.9vw, 14px);
  height: clamp(8px, 0.9vw, 14px);
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.25);
  cursor: pointer;
  transition: all 0.4s ease;
  border: 2px solid transparent;
  position: relative;
}

.ehss-dashboard .dot:hover {
  background: rgba(255, 255, 255, 0.45);
  transform: scale(1.15);
}

.ehss-dashboard .dot.active {
  background: #fff;
  border-color: rgba(255, 255, 255, 0.6);
  box-shadow: 0 0 20px rgba(255, 255, 255, 0.3);
  transform: scale(1.2);
}

/* 进度环（在激活的圆点内） */
.ehss-dashboard .dot.active::after {
  content: '';
  position: absolute;
  inset: -3px;
  border-radius: 50%;
  border: 2px solid transparent;
  border-top-color: rgba(255, 255, 255, 0.7);
  animation: ehss-dashboard-spinProgress 6s linear infinite;
}

@keyframes ehss-dashboard-spinProgress {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

/* ===== 导航箭头（大屏友好） ===== */
.ehss-dashboard .arrow {
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  z-index: 10;
  width: clamp(44px, 4vw, 72px);
  height: clamp(44px, 4vw, 72px);
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.08);
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border: 1px solid rgba(255, 255, 255, 0.15);
  color: #fff;
  font-size: clamp(20px, 2.2vw, 36px);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  opacity: 0.5;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
}

.ehss-dashboard .arrow:hover {
  opacity: 1;
  background: rgba(255, 255, 255, 0.18);
  border-color: rgba(255, 255, 255, 0.3);
  transform: translateY(-50%) scale(1.05);
}

.ehss-dashboard .arrow:active {
  transform: translateY(-50%) scale(0.95);
}

.ehss-dashboard .arrow.prev {
  left: clamp(16px, 2vw, 40px);
}

.ehss-dashboard .arrow.next {
  right: clamp(16px, 2vw, 40px);
}

/* ===== 自动播放指示器（进度条） ===== */
.ehss-dashboard .progress-bar {
  position: absolute;
  bottom: 0;
  left: 0;
  height: 3px;
  background: linear-gradient(90deg, #fff, rgba(255, 255, 255, 0.6));
  z-index: 20;
  width: 0%;
  transition: width 0.1s linear;
  box-shadow: 0 0 20px rgba(255, 255, 255, 0.15);
}

/* ===== 页码（大屏风格） ===== */
.ehss-dashboard .slide-counter {
  color: rgba(255, 255, 255, 0.5);
  font-size: clamp(0.8rem, 1.2vw, 1.2rem);
  font-weight: 300;
  letter-spacing: 0.1em;
  font-variant-numeric: tabular-nums;
  min-width: 70px;
  text-align: center;
}

.ehss-dashboard .slide-counter span {
  color: #fff;
  font-weight: 500;
}

/* ===== 响应式微调 ===== */
@media (max-width: 768px) {
  .ehss-dashboard .arrow {
    width: 40px;
    height: 40px;
    font-size: 18px;
    opacity: 0.6;
  }
  .ehss-dashboard .arrow.prev {
    left: 10px;
  }
  .ehss-dashboard .arrow.next {
    right: 10px;
  }
  .ehss-dashboard .slide-info {
    bottom: 16%;
    left: 5%;
    max-width: 80%;
  }
  .ehss-dashboard .slide-info h2 {
    font-size: 1.8rem;
  }
  .ehss-dashboard .slide-info p {
    font-size: 0.9rem;
  }
  .ehss-dashboard .carousel-controls {
    bottom: 2.5%;
    gap: 10px;
  }
  .ehss-dashboard .dot {
    width: 10px;
    height: 10px;
  }
  .ehss-dashboard .slide-counter {
    font-size: 0.75rem;
    min-width: 50px;
  }
}

@media (max-width: 480px) {
  .ehss-dashboard .arrow {
    display: none;
  }
  .ehss-dashboard .slide-info h2 {
    font-size: 1.4rem;
  }
  .ehss-dashboard .slide-info p {
    font-size: 0.75rem;
  }
  .ehss-dashboard .dot {
    width: 8px;
    height: 8px;
  }
}

/* ===== 辅助：加载占位 ===== */
.ehss-dashboard .loading-placeholder {
  position: absolute;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #d8d9df;
  font-size: 28px;
  letter-spacing: 0.2em;
  z-index: 0;
}

.ehss-dashboard .kpi-card {
  width: 100%;
  height: 100%;
  border-radius: 36px;
  padding: 28px 20px 28px 20px;
  text-align: center;
  border-bottom: 26px solid #00bfff;
  transition: 0.2s;
}
.ehss-dashboard .kpi-card .number {
  font-size: 62px;
  font-weight: 600;
  line-height: 1.2;
}
.ehss-dashboard .kpi-card .label {
  font-size: 26px;
  color: #ffffff;
  margin-top: 24px;
  letter-spacing: 2px;
}
</style>

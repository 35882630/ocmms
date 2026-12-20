<template>
  <div ref="page" class="attendance-events" lang="zh-CN">
    <div class="container">
      <!-- ===== 头部 ===== -->
      <div class="header">
        <h1>门禁考勤记录</h1>
        <div>
          <button class="btn btn-success" id="exportBtn" @click="actions.exportCSV()">导出 CSV</button>
        </div>
      </div>

      <!-- ===== 查询条件 ===== -->
      <div class="filter-section">
        <label for="startTime">开始时间</label>
        <input type="datetime-local" id="startTime" />

        <label for="endTime">结束时间</label>
        <input type="datetime-local" id="endTime" />

        <div class="quick-btns">
          <button class="btn btn-outline" @click="actions.setToday()">今天</button>
          <button class="btn btn-outline" @click="actions.setYesterday()">昨天</button>
          <button class="btn btn-outline" @click="actions.setThisWeek()">本周</button>
          <button class="btn btn-outline" @click="actions.setThisMonth()">本月</button>
          <button class="btn btn-outline" @click="actions.clearTime()">清空</button>
        </div>

        <div class="btn-group">
          <button class="btn btn-primary" id="queryBtn" @click="actions.fetchData()">查询</button>
          <button class="btn btn-outline" @click="actions.resetAndFetch()">重置</button>
        </div>

        <span style="font-size: 13px; color: #6b7280; margin-left: auto" id="queryInfo" aria-live="polite">未查询</span>
      </div>

      <!-- ===== URL 显示 ===== -->
      <div class="url-display" id="urlDisplay">
        <span class="label">请求 URL:</span>{{ ' ' }}
        <span id="urlText">等待查询...</span>
      </div>

      <!-- ===== 统计 ===== -->
      <div class="stats">
        <span class="stat-item">总记录：<strong id="totalCount">0</strong> 条</span>
        <span class="stat-item">总人数：<strong id="personCount">0</strong> 人</span>
        <span class="stat-item">日期范围：<strong id="dateRange">-</strong></span>
        <span class="stat-item" id="statusBadge" role="status"><span class="badge badge-success"></span>就绪</span>
      </div>

      <!-- ===== 表格 ===== -->
      <div class="table-wrapper">
        <table>
          <thead>
            <tr>
              <th style="width: 48px">#</th>
              <th style="min-width: 72px">姓名</th>
              <th style="min-width: 70px">工号</th>
              <th style="min-width: 120px">部门</th>
              <th style="min-width: 90px">事件类型</th>
              <th style="min-width: 50px">方向</th>
              <th style="min-width: 180px">门禁点</th>
              <th style="min-width: 140px">事件时间</th>
            </tr>
          </thead>
          <tbody id="tableBody">
            <tr class="empty-row">
              <td colspan="8">请选择时间范围后点击「查询」</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onBeforeUnmount, onMounted, ref } from 'vue';
const page = ref(null);
const actions = {};
let cleanup = () => {};
onMounted(() => {
  const root = page.value;
  const controller = new AbortController();

  // ==========================================
  // 配置
  // ==========================================
  // ⚠️ 替换为你的实际 API 地址（不含参数）
  const API_BASE_URL = '/api/acs/events';
  // 时区偏移（默认 +08:00）
  const TIMEZONE_OFFSET = '+08:00';

  // ==========================================
  // 全局状态
  // ==========================================
  let allData = [];
  let filteredData = [];
  let isQuerying = false;
  let lastQueryRange = { start: '', end: '' };

  // ==========================================
  // DOM 引用
  // ==========================================
  const startInput = root.querySelector('[id=' + 'startTime' + ']');
  const endInput = root.querySelector('[id=' + 'endTime' + ']');
  const queryBtn = root.querySelector('[id=' + 'queryBtn' + ']');
  const exportBtn = root.querySelector('[id=' + 'exportBtn' + ']');
  const filterControls = root.querySelectorAll('.filter-section input, .filter-section button');
  const tableBody = root.querySelector('[id=' + 'tableBody' + ']');
  const totalCount = root.querySelector('[id=' + 'totalCount' + ']');
  const personCount = root.querySelector('[id=' + 'personCount' + ']');
  const dateRange = root.querySelector('[id=' + 'dateRange' + ']');
  const statusBadge = root.querySelector('[id=' + 'statusBadge' + ']');
  const queryInfo = root.querySelector('[id=' + 'queryInfo' + ']');
  const urlText = root.querySelector('[id=' + 'urlText' + ']');

  // ==========================================
  // 🔧 核心：格式化时间为 ISO-8601 带时区
  // ==========================================
  function formatToISOWithTimezone(date) {
    if (!date) return null;

    // 获取本地时间的年、月、日、时、分、秒
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');
    const seconds = String(date.getSeconds()).padStart(2, '0');

    // 格式: YYYY-MM-DDTHH:mm:ss+08:00
    return `${year}-${month}-${day}T${hours}:${minutes}:${seconds}${TIMEZONE_OFFSET}`;
  }

  // ==========================================
  // 工具函数
  // ==========================================
  function getEventLabel(eventName) {
    const map = {
      'acs.acs.eventType.successFace': '刷脸成功',
      'acs.acs.eventType.successCard': '刷卡成功',
      'acs.acs.eventType.failForRecognizePerson': '识别失败',
    };
    return map[eventName] || eventName || '-';
  }

  function getEventClass(eventName) {
    if (eventName === 'acs.acs.eventType.successFace') return 'tag-face';
    if (eventName === 'acs.acs.eventType.successCard') return 'tag-card';
    if (eventName === 'acs.acs.eventType.failForRecognizePerson') return 'tag-fail';
    return 'tag-unknown';
  }

  function getDirectionLabel(type) {
    if (type === '1') return '进';
    if (type === '2') return '出';
    return type || '-';
  }

  function getDirectionClass(type) {
    if (type === '1') return 'dir-in';
    if (type === '2') return 'dir-out';
    return '';
  }

  function escapeHtml(text) {
    if (text == null || text === '') return '-';
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML.replace(/"/g, '&quot;').replace(/'/g, '&#39;');
  }

  function setStatus(text, type) {
    const icons = {
      success: '<span class="badge badge-success"></span>',
      loading: '<span class="badge badge-loading"></span>',
      error: '<span class="badge badge-error"></span>',
    };
    statusBadge.innerHTML = (icons[type] || icons.success) + ' ' + escapeHtml(text);
    statusBadge.style.color = type === 'error' ? '#dc2626' : type === 'loading' ? '#f59e0b' : '#4b5563';
  }

  // ==========================================
  // 快捷时间设置
  // ==========================================
  function setToday() {
    const now = new Date();
    const start = new Date(now);
    start.setHours(0, 0, 0, 0);
    const end = new Date(now);
    end.setHours(23, 59, 59, 999);
    startInput.value = formatDateTimeLocal(start);
    endInput.value = formatDateTimeLocal(end);
    fetchData();
  }

  function setYesterday() {
    const now = new Date();
    const start = new Date(now);
    start.setDate(start.getDate() - 1);
    start.setHours(0, 0, 0, 0);
    const end = new Date(now);
    end.setDate(end.getDate() - 1);
    end.setHours(23, 59, 59, 999);
    startInput.value = formatDateTimeLocal(start);
    endInput.value = formatDateTimeLocal(end);
    fetchData();
  }

  function setThisWeek() {
    const now = new Date();
    const day = now.getDay() || 7;
    const start = new Date(now);
    start.setDate(now.getDate() - day + 1);
    start.setHours(0, 0, 0, 0);
    const end = new Date(now);
    end.setHours(23, 59, 59, 999);
    startInput.value = formatDateTimeLocal(start);
    endInput.value = formatDateTimeLocal(end);
    fetchData();
  }

  function setThisMonth() {
    const now = new Date();
    const start = new Date(now.getFullYear(), now.getMonth(), 1);
    const end = new Date(now);
    end.setHours(23, 59, 59, 999);
    startInput.value = formatDateTimeLocal(start);
    endInput.value = formatDateTimeLocal(end);
    fetchData();
  }

  function clearTime() {
    startInput.value = '';
    endInput.value = '';
    fetchData();
  }

  function resetAndFetch() {
    startInput.value = '';
    endInput.value = '';
    fetchData();
  }

  // 用于 input[type="datetime-local"] 的格式
  function formatDateTimeLocal(date) {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');
    return `${year}-${month}-${day}T${hours}:${minutes}`;
  }

  // ==========================================
  // 核心：获取数据（使用 ISO-8601 格式参数）
  // ==========================================
  function fetchData() {
    if (isQuerying) return;

    const startVal = startInput.value;
    const endVal = endInput.value;

    // 校验时间
    if (startVal && endVal) {
      const startDate = new Date(startVal);
      const endDate = new Date(endVal);
      if (startDate > endDate) {
        alert('开始时间不能晚于结束时间！');
        return;
      }
    }

    isQuerying = true;
    filterControls.forEach(control => (control.disabled = true));
    exportBtn.disabled = true;
    queryBtn.textContent = '查询中...';

    // 显示加载状态
    tableBody.innerHTML = `
            <tr class="loading-row">
                <td colspan="8">
                    <div class="spinner"></div>
                    <div>正在加载数据...</div>
                </td>
            </tr>
        `;
    setStatus('加载中...', 'loading');
    queryInfo.textContent = '查询中...';

    // ===== 🔧 关键修改：构建 ISO-8601 格式参数 =====
    const params = new URLSearchParams();

    if (startVal) {
      const startDate = new Date(startVal);
      // 设置秒为 00
      startDate.setSeconds(0);
      const isoStr = formatToISOWithTimezone(startDate);
      if (isoStr) params.append('startTime', isoStr);
    }

    if (endVal) {
      const endDate = new Date(endVal);
      // 设置秒为 59
      endDate.setSeconds(59);
      const isoStr = formatToISOWithTimezone(endDate);
      if (isoStr) params.append('endTime', isoStr);
    }

    // 构建完整 URL（参数会自动 URL 编码，+ 会变成 %2B）
    const fullUrl = params.toString() ? `${API_BASE_URL}?${params.toString()}` : API_BASE_URL;

    // 显示 URL
    urlText.textContent = fullUrl;

    fetch(fullUrl, { signal: controller.signal })
      .then(response => {
        if (!response.ok) {
          throw new Error(`HTTP ${response.status}: ${response.statusText}`);
        }
        return response.json();
      })
      .then(data => {
        controller.signal.throwIfAborted();
        // 处理返回数据（兼容多种格式）
        if (Array.isArray(data)) {
          allData = data;
        } else if (data.data && Array.isArray(data.data)) {
          allData = data.data;
        } else if (data.list && Array.isArray(data.list)) {
          allData = data.list;
        } else {
          throw new Error('服务器返回了无法识别的数据格式');
        }

        filteredData = [...allData];
        lastQueryRange = { start: startVal, end: endVal };
        renderTable(filteredData);
        updateStats();

        const infoText = startVal || endVal ? `查询 ${startVal || '任意'} ~ ${endVal || '任意'}` : '全部数据';
        queryInfo.textContent = `${infoText} (${allData.length} 条)`;
        setStatus(`已加载 ${allData.length} 条记录`, 'success');
      })
      .catch(error => {
        if (controller.signal.aborted) return;
        console.error('加载失败:', error);
        tableBody.innerHTML = `
                    <tr class="error-row">
                        <td colspan="8">
                            <div style="font-weight:600;margin-bottom:4px;">数据加载失败</div>
                            <div style="font-size:13px;color:#6b7280;">${escapeHtml(error.message)}</div>
                            <div style="font-size:12px;color:#9ca3af;margin-top:6px;">
                                请检查登录状态和访问权限，或稍后重试。
                            </div>
                        </td>
                    </tr>
                `;
        queryInfo.textContent = '加载失败';
        setStatus('加载失败: ' + error.message, 'error');
        allData = [];
        filteredData = [];
        updateStats();
      })
      .finally(() => {
        if (controller.signal.aborted) return;
        isQuerying = false;
        filterControls.forEach(control => (control.disabled = false));
        exportBtn.disabled = false;
        queryBtn.textContent = '查询';
      });
  }

  // ==========================================
  // 渲染表格
  // ==========================================
  function renderTable(data) {
    if (!data || data.length === 0) {
      tableBody.innerHTML = `<tr class="empty-row"><td colspan="8">没有匹配的记录，请调整时间范围后重新查询。</td></tr>`;
      return;
    }

    let html = '';
    data.forEach((item, index) => {
      const name = item.personName || '-';
      const jobNo = item.jobNo || '-';
      const org = item.orgName || '-';
      const eventName = item.eventName;
      const eventLabel = getEventLabel(eventName);
      const eventClass = getEventClass(eventName);
      const direction = getDirectionLabel(item.inAndOutType);
      const dirClass = getDirectionClass(item.inAndOutType);
      const door = item.doorName || '-';
      const eventTime = item.eventTime || '-';

      html += `
                <tr>
                    <td>${index + 1}</td>
                    <td><strong>${escapeHtml(name)}</strong></td>
                    <td>${escapeHtml(jobNo)}</td>
                    <td class="cell-org" title="${escapeHtml(org)}">${escapeHtml(org)}</td>
                    <td><span class="tag ${eventClass}">${escapeHtml(eventLabel)}</span></td>
                    <td class="${dirClass}">${escapeHtml(direction)}</td>
                    <td class="cell-door" title="${escapeHtml(door)}">${escapeHtml(door)}</td>
                    <td class="cell-time">${escapeHtml(eventTime)}</td>
                </tr>
            `;
    });

    tableBody.innerHTML = html;
  }

  // ==========================================
  // 更新统计
  // ==========================================
  function updateStats() {
    const data = filteredData.length > 0 ? filteredData : allData;
    totalCount.textContent = data.length;

    const names = data.map(item => item.personName).filter(Boolean);
    const uniqueNames = new Set(names);
    personCount.textContent = uniqueNames.size;

    const times = data
      .map(item => item.eventTime)
      .filter(Boolean)
      .sort();
    if (times.length > 0) {
      const first = times[0].split(' ')[0];
      const last = times[times.length - 1].split(' ')[0];
      dateRange.textContent = first + ' ~ ' + last;
    } else {
      dateRange.textContent = '-';
    }
  }

  // ==========================================
  // 导出 CSV
  // ==========================================
  function exportCSV() {
    const data = filteredData.length > 0 ? filteredData : allData;

    if (!data || data.length === 0) {
      alert('没有数据可导出');
      return;
    }

    const headers = ['序号', '姓名', '工号', '卡号', '部门', '事件类型', '进出方向', '门禁点', '事件时间', '接收时间'];
    const rows = data.map((item, index) => [
      index + 1,
      item.personName || '',
      item.jobNo || '',
      item.cardNo || '',
      item.orgName || '',
      getEventLabel(item.eventName),
      getDirectionLabel(item.inAndOutType),
      item.doorName || '',
      item.eventTime || '',
      item.receiveTime || '',
    ]);

    let csv = '\uFEFF';
    csv += headers.join(',') + '\n';

    rows.forEach(row => {
      const escaped = row.map(cell => {
        if (typeof cell === 'string') {
          const safeCell = /^[\s]*[=+\-@\t\r]/.test(cell) ? `'${cell}` : cell;
          if (/[",\r\n]/.test(safeCell)) return `"${safeCell.replace(/"/g, '""')}"`;
          return safeCell;
        }
        return cell;
      });
      csv += escaped.join(',') + '\n';
    });

    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    const url = URL.createObjectURL(blob);
    link.href = url;
    const startLabel = lastQueryRange.start ? lastQueryRange.start.replace('T', ' ').slice(0, 16) : '全部';
    const endLabel = lastQueryRange.end ? lastQueryRange.end.replace('T', ' ').slice(0, 16) : '全部';
    link.download = `考勤记录_${startLabel}_至_${endLabel}.csv`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  }

  // ==========================================
  // 键盘事件：回车触发查询
  // ==========================================
  Object.assign(actions, { exportCSV, setToday, setYesterday, setThisWeek, setThisMonth, clearTime, fetchData, resetAndFetch });
  {
    startInput.addEventListener('keyup', function (e) {
      if (e.key === 'Enter') fetchData();
    });
    endInput.addEventListener('keyup', function (e) {
      if (e.key === 'Enter') fetchData();
    });

    // 默认加载今天数据
    setToday();
  }

  cleanup = () => controller.abort();
});
onBeforeUnmount(() => cleanup());
</script>

<style>
.attendance-events {
  min-height: 100vh;
  color: #000;
  font-weight: normal;
  line-height: normal;
  text-size-adjust: auto;
}
.attendance-events h1,
.attendance-events button {
  line-height: normal;
}
.attendance-events button {
  font-family: Arial;
}
.attendance-events input[type='datetime-local'] {
  font-family: monospace;
}
.attendance-events .filter-section .btn-group > .btn + .btn {
  margin-left: 0;
}
.attendance-events .stats .stat-item .badge {
  padding: 0;
  color: inherit;
  font-size: inherit;
  font-weight: inherit;
  line-height: inherit;
}

.attendance-events,
.attendance-events * {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
.attendance-events {
  font-family: 'Microsoft YaHei', 'PingFang SC', Arial, sans-serif;
  background: #f0f2f5;
  padding: 20px;
}
.attendance-events .container {
  max-width: 1400px;
  margin: 0 auto;
  background: #ffffff;
  border-radius: 12px;
  box-shadow: 0 2px 16px rgba(0, 0, 0, 0.08);
  padding: 24px 28px 32px;
}
.attendance-events .header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  padding-bottom: 16px;
  border-bottom: 2px solid #e8ecf1;
  margin-bottom: 16px;
}
.attendance-events .header h1 {
  font-size: 22px;
  color: #1a2332;
  font-weight: 600;
}

/* ===== 查询条件区域 ===== */
.attendance-events .filter-section {
  background: #f8fafc;
  border-radius: 8px;
  padding: 16px 20px;
  margin-bottom: 16px;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px 16px;
  border: 1px solid #e5e7eb;
}
.attendance-events .filter-section label {
  font-size: 14px;
  font-weight: 500;
  color: #374151;
  white-space: nowrap;
}
.attendance-events .filter-section input[type='datetime-local'] {
  padding: 8px 12px;
  border: 1px solid #d0d7de;
  border-radius: 6px;
  font-size: 14px;
  transition: border 0.2s;
  background: white;
  min-width: 200px;
}
.attendance-events .filter-section input[type='datetime-local']:focus {
  border-color: #2563eb;
  box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.15);
}
.attendance-events .btn:focus-visible,
.attendance-events .filter-section input[type='datetime-local']:focus-visible {
  outline: 2px solid #1d4ed8;
  outline-offset: 2px;
}
.attendance-events .filter-section .btn-group {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}
.attendance-events .btn {
  padding: 8px 20px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
  font-weight: 500;
  transition:
    background-color 0.2s,
    color 0.2s;
  white-space: nowrap;
}
.attendance-events .btn-primary {
  background: #2563eb;
  color: white;
}
.attendance-events .btn-primary:hover {
  background: #1d4ed8;
}
.attendance-events .btn-primary:disabled {
  background: #93a3b8;
  cursor: not-allowed;
}
.attendance-events .btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
.attendance-events .btn-success {
  background: #15803d;
  color: white;
}
.attendance-events .btn-success:hover {
  background: #15803d;
}
.attendance-events .btn-outline {
  background: transparent;
  color: #4b5563;
  border: 1px solid #d0d7de;
}
.attendance-events .btn-outline:hover {
  background: #f3f4f6;
}
.attendance-events .btn-danger {
  background: #dc2626;
  color: white;
}
.attendance-events .btn-danger:hover {
  background: #b91c1c;
}
.attendance-events .filter-section .quick-btns {
  display: flex;
  gap: 6px;
  flex-wrap: wrap;
}
.attendance-events .filter-section .quick-btns .btn {
  font-size: 14px;
  padding: 8px 12px;
}
.attendance-events .btn,
.attendance-events .filter-section input[type='datetime-local'] {
  min-height: 44px;
}
.attendance-events .filter-section input[type='datetime-local'] {
  font-size: 16px;
}

/* ===== 统计 ===== */
.attendance-events .stats {
  display: flex;
  gap: 20px;
  flex-wrap: wrap;
  margin-bottom: 16px;
  font-size: 14px;
  color: #4b5563;
}
.attendance-events .stats .stat-item {
  background: #f8fafc;
  padding: 6px 16px;
  border-radius: 20px;
  border: 1px solid #e5e7eb;
}
.attendance-events .stats .stat-item strong {
  color: #1a2332;
}
.attendance-events .stats .stat-item .badge {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  margin-right: 4px;
}
.attendance-events .badge-success {
  background: #16a34a;
}
.attendance-events .badge-loading {
  background: #f59e0b;
  animation: attendance-events-pulse 1s infinite;
}
.attendance-events .badge-error {
  background: #dc2626;
}
@keyframes attendance-events-pulse {
  0%,
  100% {
    opacity: 1;
  }
  50% {
    opacity: 0.4;
  }
}

/* ===== 当前 URL 显示 ===== */
.attendance-events .url-display {
  background: #1e293b;
  color: #a5b4fc;
  padding: 8px 14px;
  border-radius: 6px;
  font-size: 12px;
  font-family: 'Courier New', monospace;
  word-break: break-all;
  margin-bottom: 12px;
  max-height: 60px;
  overflow-y: auto;
}
.attendance-events .url-display .label {
  color: #94a3b8;
  margin-right: 8px;
}

/* ===== 表格 ===== */
.attendance-events .table-wrapper {
  overflow-x: auto;
  max-height: 580px;
  overflow-y: auto;
  border-radius: 8px;
  border: 1px solid #e5e7eb;
  position: relative;
}
.attendance-events table {
  width: 100%;
  border-collapse: collapse;
  font-size: 14px;
  min-width: 1000px;
}
.attendance-events thead {
  position: sticky;
  top: 0;
  z-index: 10;
}
.attendance-events thead th {
  background: #1e293b;
  color: #f1f5f9;
  padding: 12px 12px;
  text-align: left;
  font-weight: 600;
  font-size: 13px;
  white-space: nowrap;
  border-bottom: 2px solid #334155;
}
.attendance-events thead th:not(:last-child) {
  border-right: 1px solid #334155;
}
.attendance-events tbody td {
  padding: 10px 12px;
  border-bottom: 1px solid #e5e7eb;
  color: #1a2332;
  vertical-align: middle;
}
.attendance-events tbody tr:hover td {
  background: #f8fafc;
}
.attendance-events tbody tr:nth-child(even) td {
  background: #fafbfc;
}
.attendance-events tbody tr:nth-child(even):hover td {
  background: #f1f5f9;
}
.attendance-events .tag {
  display: inline-block;
  padding: 2px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}
.attendance-events .tag-face {
  background: #dcfce7;
  color: #166534;
}
.attendance-events .tag-card {
  background: #dbeafe;
  color: #1e40af;
}
.attendance-events .tag-fail {
  background: #fee2e2;
  color: #991b1b;
}
.attendance-events .tag-unknown {
  background: #f3f4f6;
  color: #4b5563;
}
.attendance-events .dir-in {
  color: #16a34a;
  font-weight: 600;
}
.attendance-events .dir-out {
  color: #dc2626;
  font-weight: 600;
}
.attendance-events .loading-row td {
  text-align: center;
  padding: 60px 20px;
  color: #6b7280;
  font-size: 16px;
}
.attendance-events .loading-row .spinner {
  display: inline-block;
  width: 32px;
  height: 32px;
  border: 4px solid #e5e7eb;
  border-top-color: #2563eb;
  border-radius: 50%;
  animation: attendance-events-spin 0.8s linear infinite;
  margin-bottom: 12px;
}
@keyframes attendance-events-spin {
  to {
    transform: rotate(360deg);
  }
}
.attendance-events .error-row td {
  text-align: center;
  padding: 40px 20px;
  color: #dc2626;
}
.attendance-events .error-row .error-icon {
  font-size: 40px;
  display: block;
  margin-bottom: 8px;
}
.attendance-events .empty-row td {
  text-align: center;
  padding: 40px 20px;
  color: #6b7280;
}
.attendance-events .cell-org {
  font-size: 12px;
  color: #4b5563;
  max-width: 140px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.attendance-events .cell-door {
  font-size: 12px;
  max-width: 200px;
  word-break: break-all;
}
.attendance-events .cell-time {
  font-size: 12px;
  color: #4b5563;
  white-space: nowrap;
}

@media (prefers-reduced-motion: reduce) {
  .attendance-events .badge-loading,
  .attendance-events .loading-row .spinner {
    animation-duration: 2s;
  }
}

@media (max-width: 768px) {
  .attendance-events {
    padding: 12px;
  }
  .attendance-events .container {
    padding: 16px;
  }
  .attendance-events .header {
    flex-direction: column;
    align-items: stretch;
  }
  .attendance-events .filter-section {
    flex-direction: column;
    align-items: stretch;
  }
  .attendance-events .filter-section input[type='datetime-local'] {
    min-width: auto;
    width: 100%;
  }
  .attendance-events .stats .stat-item {
    font-size: 12px;
    padding: 4px 12px;
  }
}
</style>

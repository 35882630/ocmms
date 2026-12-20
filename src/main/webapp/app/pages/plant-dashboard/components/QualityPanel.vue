<template>
  <DashboardPanel title="CUSTOMER VOICE & IQC">
    <div class="metric-row metric-large"><b>12</b><span>customer voices</span><b>97.4%</b><span>IQC pass rate</span></div>
    <DashboardSparkline points="0,48 30,42 60,45 90,30 120,34 150,20 180,25 200,12" />
  </DashboardPanel>
</template>
<script setup lang="ts">
import DashboardPanel from './DashboardPanel.vue';
import DashboardSparkline from './DashboardSparkline.vue';
</script>

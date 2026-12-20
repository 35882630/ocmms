<template>
  <DashboardPanel title="SHER">
    <div class="metric-hero"><strong>98.6%</strong><span>safe execution rate</span></div>
    <DashboardSparkline points="0,44 25,36 50,40 75,24 100,30 125,16 150,22 175,10 200,14" />
    <div class="metric-row"><span>Near misses</span><b>04</b><span>Open actions</span><b>02</b></div>
  </DashboardPanel>
</template>
<script setup lang="ts">
import DashboardPanel from './DashboardPanel.vue';
import DashboardSparkline from './DashboardSparkline.vue';
</script>

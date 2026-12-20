<template>
  <DashboardPanel title="ENERGY INTENSITY">
    <div class="metric-hero"><strong>0.42</strong><span>kWh / kg output</span></div>
    <DashboardSparkline points="0,12 30,20 60,18 90,30 120,25 150,40 180,35 200,48" />
  </DashboardPanel>
</template>
<script setup lang="ts">
import DashboardPanel from './DashboardPanel.vue';
import DashboardSparkline from './DashboardSparkline.vue';
</script>

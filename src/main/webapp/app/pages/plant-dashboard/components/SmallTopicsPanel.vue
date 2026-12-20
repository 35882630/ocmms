<template>
  <DashboardPanel :title="title" :tone="tone">
    <div class="metric-hero">
      <strong>{{ value }}</strong
      ><span>{{ subtitle }}</span>
    </div>
    <div class="mini-bars"><i v-for="(bar, index) in bars" :key="index" :style="{ height: `${bar}%` }" /></div>
  </DashboardPanel>
</template>
<script setup lang="ts">
import DashboardPanel from './DashboardPanel.vue';
withDefaults(defineProps<{ title: string; value: string; subtitle: string; bars?: number[]; tone?: 'blue' | 'green' | 'amber' }>(), {
  bars: () => [28, 54, 42, 70, 58, 84],
  tone: 'blue',
});
</script>

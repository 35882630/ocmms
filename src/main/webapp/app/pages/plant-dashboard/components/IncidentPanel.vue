、
<template>
  <DashboardPanel title="INCIDENT TRIANGLE" tone="amber">
    <div class="triangle">
      <span>0<br /><small>recordable</small></span
      ><span>2<br /><small>first aid</small></span
      ><span>12<br /><small>near miss</small></span>
    </div>
  </DashboardPanel>
</template>
<script setup lang="ts">
import DashboardPanel from './DashboardPanel.vue';
</script>

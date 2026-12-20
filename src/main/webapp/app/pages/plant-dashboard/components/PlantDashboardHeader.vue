<template>
  <header class="dashboard-header">
    <div class="header-status"><span class="status-dot" /> PLANT STATUS: <strong>OPERATIONAL</strong></div>
    <h1>CQP OPERATION DASHBOARD</h1>
    <time>{{ formattedTime }}</time>
  </header>
</template>
<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue';
const formattedTime = ref('');
let timer: number | undefined;
const updateTime = () => (formattedTime.value = new Intl.DateTimeFormat('en-GB', { dateStyle: 'medium', timeStyle: 'medium' }).format());
onMounted(() => {
  updateTime();
  timer = window.setInterval(updateTime, 1000);
});
onBeforeUnmount(() => timer && window.clearInterval(timer));
</script>

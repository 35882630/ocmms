<template>
  <div class="line-grid">
    <article v-for="line in lines" :key="line" class="line-card">
      <h3>LINE {{ line }}</h3>
      <div class="gauge">
        <span :style="{ '--value': `${values[line - 11]}%` }">{{ values[line - 11] }}%</span>
      </div>
      <div class="line-meta">
        <span
          >Plan <b>{{ 420 + line * 8 }} kg</b></span
        ><span
          >Actual <b>{{ 390 + line * 7 }} kg</b></span
        >
      </div>
      <div class="goal-track"><span :style="{ width: `${values[line - 11]}%` }" /></div>
    </article>
  </div>
</template>
<script setup lang="ts">
const lines = [11, 12, 13, 14, 15];
const values = [86, 74, 92, 68, 81];
</script>

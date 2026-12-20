<template>
  <div class="sparkline" aria-hidden="true">
    <svg viewBox="0 0 200 60" preserveAspectRatio="none">
      <polyline :points="points" fill="none" stroke="currentColor" stroke-width="3" vector-effect="non-scaling-stroke" />
    </svg>
  </div>
</template>

<script setup lang="ts">
defineProps<{ points: string }>();
</script>

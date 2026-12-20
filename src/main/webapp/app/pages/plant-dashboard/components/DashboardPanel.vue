<template>
  <section class="dashboard-panel" :class="`panel-${tone}`">
    <header class="panel-title">{{ title }}</header>
    <div class="panel-content">
      <slot />
    </div>
  </section>
</template>

<script setup lang="ts">
withDefaults(
  defineProps<{
    title: string;
    tone?: 'blue' | 'green' | 'amber';
  }>(),
  { tone: 'blue' },
);
</script>

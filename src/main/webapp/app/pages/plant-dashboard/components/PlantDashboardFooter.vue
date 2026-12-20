<template>
  <footer class="dashboard-footer">
    <span>OCMMS • LIVE OPERATIONS</span><span>Last refresh {{ refreshTime }}</span>
  </footer>
</template>
<script setup lang="ts">
defineProps<{ refreshTime: string }>();
</script>

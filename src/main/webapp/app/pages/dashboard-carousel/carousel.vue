<template>
  <main class="dashboard-carousel" :aria-label="t('global.dashboardCarousel.label')">
    <div v-if="isPlant" class="plant-frame" :style="plantStyle">
      <iframe :key="frameKey" :src="currentItem.route" :title="currentItem.route" />
    </div>
    <iframe v-else :key="frameKey" :src="currentItem.route" :title="currentItem.route" />
    <div v-if="settingsUnavailable" class="carousel-warning" role="status">{{ t('global.dashboardCarousel.unavailable') }}</div>
  </main>
</template>

<script setup lang="ts">
import axios from 'axios';
import { computed, onBeforeUnmount, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { DEFAULT_CAROUSEL_SETTINGS, isDashboardCarousel } from '@/shared/carousel.ts';

const { t } = useI18n();
const items = ref(DEFAULT_CAROUSEL.items.map(item => ({ ...item })));
const currentScreen = ref(0);
const currentItem = computed(() => items.value[currentScreen.value]);
const frameKey = computed(() => `${currentScreen.value}:${currentItem.value.route}`);
const isPlant = computed(() => new URL(currentItem.value.route, window.location.origin).pathname === '/plant-dashboard');
const settingsUnavailable = ref(false);
const plantStyle = ref({ transform: 'translate(-50%, -50%) scale(1)' });
const controller = new AbortController();
let switchTimer: ReturnType<typeof setTimeout> | undefined;
let settingsTimer: ReturnType<typeof setTimeout> | undefined;
let disposed = false;

function resize() {
  const scale = Math.min(window.innerWidth / 1920, window.innerHeight / 1080);
  plantStyle.value = { transform: `translate(-50%, -50%) scale(${scale})` };
}

function scheduleSwitch() {
  clearTimeout(switchTimer);
  if (items.value.length < 2) return;
  switchTimer = setTimeout(() => {
    currentScreen.value = (currentScreen.value + 1) % items.value.length;
    scheduleSwitch();
  }, currentItem.value.intervalSeconds * 1000);
}

async function refreshSettings() {
  try {
    const response = await axios.get<unknown>('api/dashboard-carousel', {
      signal: controller.signal,
      timeout: 10000,
    });
    if (disposed) return;
    if (!isDashboardCarousel(response.data)) throw new Error('Invalid carousel settings response');
    settingsUnavailable.value = false;
    if (JSON.stringify(items.value) !== JSON.stringify(response.data.items)) {
      const current = currentItem.value;
      const matchingIndex = response.data.items.findIndex(
        item => item.route === current.route && item.intervalSeconds === current.intervalSeconds,
      );
      const routeIndex = response.data.items.findIndex(item => item.route === current.route);
      items.value = response.data.items.map(item => ({ ...item }));
      currentScreen.value = matchingIndex >= 0 ? matchingIndex : routeIndex >= 0 ? routeIndex : 0;
      scheduleSwitch();
    }
  } catch {
    if (!disposed) settingsUnavailable.value = true;
  } finally {
    if (!disposed) settingsTimer = setTimeout(refreshSettings, 5000);
  }
}

onMounted(() => {
  resize();
  window.addEventListener('resize', resize);
  scheduleSwitch();
  void refreshSettings();
});

onBeforeUnmount(() => {
  disposed = true;
  controller.abort();
  clearTimeout(switchTimer);
  clearTimeout(settingsTimer);
  window.removeEventListener('resize', resize);
});
</script>

<style scoped>
.dashboard-carousel {
  position: fixed;
  inset: 0;
  overflow: hidden;
  background: #07084a;
}

iframe {
  width: 100%;
  height: 100%;
  border: 0;
}

.plant-frame {
  position: absolute;
  top: 50%;
  left: 50%;
  width: 1920px;
  height: 1080px;
  transform-origin: center;
}

.carousel-warning {
  position: fixed;
  z-index: 10000;
  right: 1rem;
  bottom: 1rem;
  padding: 0.5rem 0.75rem;
  color: #fff;
  background: #8b3c00;
  border-radius: 0.25rem;
}
</style>

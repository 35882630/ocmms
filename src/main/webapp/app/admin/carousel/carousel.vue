<template>
  <div>
    <h2>{{ t('global.dashboardCarousel.settingsTitle') }}</h2>
    <p>{{ t('global.dashboardCarousel.settingsHint') }}</p>
    <form class="card card-body" @submit.prevent="save">
      <div v-for="(item, index) in items" :key="index" class="row g-2 align-items-end mb-3">
        <div class="col-md-6">
          <label :for="`carousel-route-${index}`" class="form-label">{{ t('global.dashboardCarousel.routeLabel') }} {{ index + 1 }}</label>
          <input
            :id="`carousel-route-${index}`"
            v-model.trim="item.route"
            class="form-control"
            maxlength="1024"
            :disabled="busy || !loaded"
            required
          />
        </div>
        <div class="col-md-3">
          <label :for="`carousel-interval-${index}`" class="form-label">{{ t('global.dashboardCarousel.intervalLabel') }}</label>
          <input
            :id="`carousel-interval-${index}`"
            v-model.number="item.intervalSeconds"
            class="form-control"
            type="number"
            min="1"
            :max="MAX_CAROUSEL_INTERVAL_SECONDS"
            step="1"
            :disabled="busy || !loaded"
            required
          />
        </div>
        <div class="col-md-3 d-flex gap-1">
          <button type="button" class="btn btn-outline-secondary" :disabled="busy || index === 0" @click="move(index, -1)">
            {{ t('global.dashboardCarousel.moveUp') }}
          </button>
          <button type="button" class="btn btn-outline-secondary" :disabled="busy || index === items.length - 1" @click="move(index, 1)">
            {{ t('global.dashboardCarousel.moveDown') }}
          </button>
          <button type="button" class="btn btn-outline-danger" :disabled="busy || items.length === 1" @click="items.splice(index, 1)">
            {{ t('global.dashboardCarousel.remove') }}
          </button>
        </div>
      </div>
      <div class="d-flex flex-wrap gap-2">
        <button
          type="button"
          class="btn btn-outline-primary"
          :disabled="busy || !loaded || items.length >= MAX_CAROUSEL_ITEMS"
          @click="add"
        >
          {{ t('global.dashboardCarousel.add') }}
        </button>
        <button type="submit" class="btn btn-primary" :disabled="busy || !loaded">{{ t('entity.action.save') }}</button>
        <button v-if="!loaded" type="button" class="btn btn-secondary" :disabled="busy" @click="load">
          {{ t('global.dashboardCarousel.retry') }}
        </button>
        <router-link class="btn btn-link" :to="{ name: 'DashboardCarousel' }">{{ t('global.dashboardCarousel.open') }}</router-link>
      </div>
    </form>
  </div>
</template>

<script setup lang="ts">
import axios from 'axios';
import { onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRouter } from 'vue-router';
import { useAlertService } from '@/shared/alert/alert.service';
import { isDashboardCarousel, MAX_CAROUSEL_INTERVAL_SECONDS, MAX_CAROUSEL_ITEMS } from '@/shared/carousel.ts';

interface EditableItem {
  route: string;
  intervalSeconds: number | '';
}

const { t } = useI18n();
const router = useRouter();
const alerts = useAlertService();
const items = ref<EditableItem[]>([]);
const busy = ref(false);
const loaded = ref(false);

function showError(error: unknown) {
  const status = axios.isAxiosError(error) && error.response ? ` (${error.response.status})` : '';
  alerts.showError(`${t('global.dashboardCarousel.failed')}${status}`);
}

function add() {
  items.value.push({ route: '', intervalSeconds: 10 });
}

function move(index: number, offset: number) {
  const target = index + offset;
  if (target < 0 || target >= items.value.length) return;
  [items.value[index], items.value[target]] = [items.value[target], items.value[index]];
}

async function load() {
  busy.value = true;
  try {
    const response = await axios.get<unknown>('api/dashboard-carousels');
    if (!isDashboardCarousel(response.data)) throw new Error(t('global.dashboardCarousel.invalidResponse').toString());
    items.value = response.data.items.map(item => ({ ...item }));
    loaded.value = true;
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function save() {
  const settings = { items: items.value };
  if (!isDashboardCarousel(settings) || settings.items.some(item => !router.resolve(item.route).matched.length)) {
    alerts.showError(t('global.dashboardCarousel.invalidItems').toString());
    return;
  }
  busy.value = true;
  try {
    const response = await axios.put<unknown>('api/admin/dashboard-carousels', settings);
    if (!isDashboardCarousel(response.data)) throw new Error(t('global.dashboardCarousel.invalidResponse').toString());
    items.value = response.data.items.map(item => ({ ...item }));
    alerts.showSuccess(t('global.dashboardCarousel.saved').toString());
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

onMounted(() => void load());
</script>

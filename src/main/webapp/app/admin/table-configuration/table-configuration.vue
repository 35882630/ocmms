<template>
  <div>
    <h2>{{ t('global.tableConfiguration.title') }}</h2>
    <label for="table-config-route" class="form-label">{{ t('global.tableConfiguration.entity') }}</label>
    <select id="table-config-route" v-model="route" class="form-select mb-3">
      <option v-for="name in routes" :key="name" :value="name">{{ name }}</option>
    </select>
    <div class="table-responsive">
      <table class="table table-striped">
        <thead>
          <tr>
            <th>{{ t('global.tableConfiguration.field') }}</th>
            <th>{{ t('global.tableConfiguration.displayField') }}</th>
            <th>{{ t('global.tableConfiguration.sortable') }}</th>
            <th>{{ t('global.tableConfiguration.visible') }}</th>
            <th>{{ t('global.tableConfiguration.width') }}</th>
            <th>{{ t('global.tableConfiguration.order') }}</th>
            <th>{{ t('global.entityTable.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="column in visibleColumns" :key="column.id">
            <td>{{ t(column.labelKey) }} ({{ column.fieldName }})</td>
            <td>{{ column.displayField }}</td>
            <td>
              <input
                v-model="column.sortable"
                type="checkbox"
                :disabled="!column.canSort || saving === column.id"
                :aria-label="t('global.tableConfiguration.sortable')"
              />
            </td>
            <td>
              <input
                v-model="column.defaultVisible"
                type="checkbox"
                :disabled="saving === column.id"
                :aria-label="t('global.tableConfiguration.visible')"
              />
            </td>
            <td>
              <input
                v-model.number="column.width"
                type="number"
                min="0"
                max="2000"
                class="form-control"
                :aria-label="t('global.tableConfiguration.width')"
              />
            </td>
            <td>
              <input
                v-model.number="column.displayOrder"
                type="number"
                min="0"
                class="form-control"
                :aria-label="t('global.tableConfiguration.order')"
              />
            </td>
            <td>
              <button type="button" class="btn btn-primary btn-sm" :disabled="saving !== null" @click="save(column)">
                {{ t('entity.action.save') }}
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import axios from 'axios';
import type { FrontendTableColumn } from '@/shared/frontend-table-configuration';
import { useAlertService } from '@/shared/alert/alert.service';

const { t } = useI18n();
const alerts = useAlertService();
const columns = ref<FrontendTableColumn[]>([]);
const route = ref('');
const saving = ref<number | null>(null);
const routes = computed(() => [...new Set(columns.value.map(column => column.entityRoute))].sort());
const visibleColumns = computed(() =>
  columns.value.filter(column => column.entityRoute === route.value).sort((a, b) => a.displayOrder - b.displayOrder || a.id - b.id),
);

function showError(error: unknown) {
  if (axios.isAxiosError(error)) alerts.showHttpError(error.response ?? { status: 0 });
  else alerts.showError(error instanceof Error ? error.message : t('global.tableConfiguration.failed').toString());
}

async function load() {
  const response = await axios.get<FrontendTableColumn[]>('api/admin/frontend-table-columns');
  if (!response) throw new Error(t('global.tableConfiguration.failed').toString());
  columns.value = response.data;
  if (!route.value) route.value = routes.value[0] ?? '';
}

async function save(column: FrontendTableColumn) {
  if (
    !Number.isInteger(column.width) ||
    column.width < 0 ||
    column.width > 2000 ||
    !Number.isInteger(column.displayOrder) ||
    column.displayOrder < 0
  ) {
    alerts.showError(t('global.tableConfiguration.invalid').toString());
    return;
  }
  saving.value = column.id;
  try {
    const response = await axios.put(`api/admin/frontend-table-columns/${column.id}`, {
      sortable: column.sortable,
      defaultVisible: column.defaultVisible,
      width: column.width,
      displayOrder: column.displayOrder,
    });
    if (!response) throw new Error(t('global.tableConfiguration.failed').toString());
    alerts.showSuccess(t('global.tableConfiguration.saved').toString());
  } catch (error) {
    showError(error);
  } finally {
    saving.value = null;
  }
}

onMounted(() => {
  void load().catch(showError);
});
</script>

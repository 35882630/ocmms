<template>
  <button
    type="button"
    class="btn btn-outline-secondary btn-sm"
    data-cy="entityReportExportButton"
    :disabled="isDisabled"
    :aria-label="t('global.entityTable.downloadReportFor', { id: entityId })"
    :title="t('global.entityTable.downloadReportFor', { id: entityId })"
    @click="exportReport"
  >
    <font-awesome-icon icon="download"></font-awesome-icon>
    <span class="d-none d-md-inline">{{ t('global.entityTable.downloadReport') }}</span>
  </button>
</template>

<script setup lang="ts">
import { computed, inject } from 'vue';
import { useI18n } from 'vue-i18n';

import { reportExportContextKey } from '@/shared/report-export';

const props = defineProps<{ entityId?: number }>();
const { t } = useI18n();
const reportExport = inject(reportExportContextKey, null);
const isDisabled = computed(() => !reportExport?.canExport.value || props.entityId == null);

const exportReport = () => {
  if (!isDisabled.value) {
    void reportExport?.exportItemReport(props.entityId);
  }
};
</script>

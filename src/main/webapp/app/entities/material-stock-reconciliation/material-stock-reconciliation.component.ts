import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockReconciliation } from '@/shared/model/material-stock-reconciliation.model';

import MaterialStockReconciliationService from './material-stock-reconciliation.service';

export default defineComponent({
  name: 'MaterialStockReconciliation',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const materialStockReconciliationService = inject('materialStockReconciliationService', () => new MaterialStockReconciliationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockReconciliations: Ref<IMaterialStockReconciliation[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaterialStockReconciliations = async () => {
      isFetching.value = true;
      try {
        const res = await materialStockReconciliationService().retrieve();
        materialStockReconciliations.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaterialStockReconciliations();
    };

    onMounted(async () => {
      await retrieveMaterialStockReconciliations();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaterialStockReconciliation) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaterialStockReconciliation = async () => {
      try {
        await materialStockReconciliationService().delete(removeId.value);
        const message = t$('ocmmsApp.materialStockReconciliation.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaterialStockReconciliations();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      materialStockReconciliations,
      handleSyncList,
      isFetching,
      retrieveMaterialStockReconciliations,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaterialStockReconciliation,
      t$,
    };
  },
});

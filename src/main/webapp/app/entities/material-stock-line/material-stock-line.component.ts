import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockLine } from '@/shared/model/material-stock-line.model';

import MaterialStockLineService from './material-stock-line.service';

export default defineComponent({
  name: 'MaterialStockLine',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const materialStockLineService = inject('materialStockLineService', () => new MaterialStockLineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockLines: Ref<IMaterialStockLine[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaterialStockLines = async () => {
      isFetching.value = true;
      try {
        const res = await materialStockLineService().retrieve();
        materialStockLines.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaterialStockLines();
    };

    onMounted(async () => {
      await retrieveMaterialStockLines();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaterialStockLine) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaterialStockLine = async () => {
      try {
        await materialStockLineService().delete(removeId.value);
        const message = t$('ocmmsApp.materialStockLine.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaterialStockLines();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      materialStockLines,
      handleSyncList,
      isFetching,
      retrieveMaterialStockLines,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaterialStockLine,
      t$,
    };
  },
});

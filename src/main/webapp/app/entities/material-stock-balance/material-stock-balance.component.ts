import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockBalance } from '@/shared/model/material-stock-balance.model';

import MaterialStockBalanceService from './material-stock-balance.service';

export default defineComponent({
  name: 'MaterialStockBalance',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const materialStockBalanceService = inject('materialStockBalanceService', () => new MaterialStockBalanceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockBalances: Ref<IMaterialStockBalance[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaterialStockBalances = async () => {
      isFetching.value = true;
      try {
        const res = await materialStockBalanceService().retrieve();
        materialStockBalances.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaterialStockBalances();
    };

    onMounted(async () => {
      await retrieveMaterialStockBalances();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaterialStockBalance) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaterialStockBalance = async () => {
      try {
        await materialStockBalanceService().delete(removeId.value);
        const message = t$('ocmmsApp.materialStockBalance.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaterialStockBalances();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      materialStockBalances,
      handleSyncList,
      isFetching,
      retrieveMaterialStockBalances,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaterialStockBalance,
      t$,
    };
  },
});

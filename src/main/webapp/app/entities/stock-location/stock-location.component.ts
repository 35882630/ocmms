import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IStockLocation } from '@/shared/model/stock-location.model';

import StockLocationService from './stock-location.service';

export default defineComponent({
  name: 'StockLocation',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const stockLocationService = inject('stockLocationService', () => new StockLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const stockLocations: Ref<IStockLocation[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveStockLocations = async () => {
      isFetching.value = true;
      try {
        const res = await stockLocationService().retrieve();
        stockLocations.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveStockLocations();
    };

    onMounted(async () => {
      await retrieveStockLocations();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IStockLocation) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeStockLocation = async () => {
      try {
        await stockLocationService().delete(removeId.value);
        const message = t$('ocmmsApp.stockLocation.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveStockLocations();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      stockLocations,
      handleSyncList,
      isFetching,
      retrieveStockLocations,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeStockLocation,
      t$,
    };
  },
});

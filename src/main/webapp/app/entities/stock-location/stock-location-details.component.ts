import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IStockLocation } from '@/shared/model/stock-location.model';

import StockLocationService from './stock-location.service';

export default defineComponent({
  name: 'StockLocationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const stockLocationService = inject('stockLocationService', () => new StockLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const stockLocation: Ref<IStockLocation> = ref({});

    const retrieveStockLocation = async stockLocationId => {
      try {
        const res = await stockLocationService().find(stockLocationId);
        stockLocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.stockLocationId) {
      retrieveStockLocation(route.params.stockLocationId);
    }

    return {
      ...dateFormat,
      stockLocation,

      previousState,
      t$: useI18n().t,
    };
  },
});

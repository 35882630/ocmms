import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockBalance } from '@/shared/model/material-stock-balance.model';

import MaterialStockBalanceService from './material-stock-balance.service';

export default defineComponent({
  name: 'MaterialStockBalanceDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialStockBalanceService = inject('materialStockBalanceService', () => new MaterialStockBalanceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialStockBalance: Ref<IMaterialStockBalance> = ref({});

    const retrieveMaterialStockBalance = async materialStockBalanceId => {
      try {
        const res = await materialStockBalanceService().find(materialStockBalanceId);
        materialStockBalance.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockBalanceId) {
      retrieveMaterialStockBalance(route.params.materialStockBalanceId);
    }

    return {
      ...dateFormat,
      materialStockBalance,

      previousState,
      t$: useI18n().t,
    };
  },
});

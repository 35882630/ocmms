import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockReconciliation } from '@/shared/model/material-stock-reconciliation.model';

import MaterialStockReconciliationService from './material-stock-reconciliation.service';

export default defineComponent({
  name: 'MaterialStockReconciliationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialStockReconciliationService = inject('materialStockReconciliationService', () => new MaterialStockReconciliationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialStockReconciliation: Ref<IMaterialStockReconciliation> = ref({});

    const retrieveMaterialStockReconciliation = async materialStockReconciliationId => {
      try {
        const res = await materialStockReconciliationService().find(materialStockReconciliationId);
        materialStockReconciliation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockReconciliationId) {
      retrieveMaterialStockReconciliation(route.params.materialStockReconciliationId);
    }

    return {
      ...dateFormat,
      materialStockReconciliation,

      previousState,
      t$: useI18n().t,
    };
  },
});

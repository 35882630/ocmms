import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockLine } from '@/shared/model/material-stock-line.model';

import MaterialStockLineService from './material-stock-line.service';

export default defineComponent({
  name: 'MaterialStockLineDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialStockLineService = inject('materialStockLineService', () => new MaterialStockLineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialStockLine: Ref<IMaterialStockLine> = ref({});

    const retrieveMaterialStockLine = async materialStockLineId => {
      try {
        const res = await materialStockLineService().find(materialStockLineId);
        materialStockLine.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockLineId) {
      retrieveMaterialStockLine(route.params.materialStockLineId);
    }

    return {
      ...dateFormat,
      materialStockLine,

      previousState,
      t$: useI18n().t,
    };
  },
});

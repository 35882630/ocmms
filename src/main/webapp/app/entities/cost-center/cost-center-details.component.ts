import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ICostCenter } from '@/shared/model/cost-center.model';

import CostCenterService from './cost-center.service';

export default defineComponent({
  name: 'CostCenterDetails',
  setup() {
    const dateFormat = useDateFormat();
    const costCenterService = inject('costCenterService', () => new CostCenterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const costCenter: Ref<ICostCenter> = ref({});

    const retrieveCostCenter = async costCenterId => {
      try {
        const res = await costCenterService().find(costCenterId);
        costCenter.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.costCenterId) {
      retrieveCostCenter(route.params.costCenterId);
    }

    return {
      ...dateFormat,
      costCenter,

      previousState,
      t$: useI18n().t,
    };
  },
});

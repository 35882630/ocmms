import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';

import ProductionShiftScheduleService from './production-shift-schedule.service';

export default defineComponent({
  name: 'ProductionShiftScheduleDetails',
  setup() {
    const dateFormat = useDateFormat();
    const productionShiftScheduleService = inject('productionShiftScheduleService', () => new ProductionShiftScheduleService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const productionShiftSchedule: Ref<IProductionShiftSchedule> = ref({});

    const retrieveProductionShiftSchedule = async productionShiftScheduleId => {
      try {
        const res = await productionShiftScheduleService().find(productionShiftScheduleId);
        productionShiftSchedule.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productionShiftScheduleId) {
      retrieveProductionShiftSchedule(route.params.productionShiftScheduleId);
    }

    return {
      ...dateFormat,
      productionShiftSchedule,

      previousState,
      t$: useI18n().t,
    };
  },
});

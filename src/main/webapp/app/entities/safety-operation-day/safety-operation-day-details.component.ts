import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISafetyOperationDay } from '@/shared/model/safety-operation-day.model';

import SafetyOperationDayService from './safety-operation-day.service';

export default defineComponent({
  name: 'SafetyOperationDayDetails',
  setup() {
    const dateFormat = useDateFormat();
    const safetyOperationDayService = inject('safetyOperationDayService', () => new SafetyOperationDayService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const safetyOperationDay: Ref<ISafetyOperationDay> = ref({});

    const retrieveSafetyOperationDay = async safetyOperationDayId => {
      try {
        const res = await safetyOperationDayService().find(safetyOperationDayId);
        safetyOperationDay.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.safetyOperationDayId) {
      retrieveSafetyOperationDay(route.params.safetyOperationDayId);
    }

    return {
      ...dateFormat,
      safetyOperationDay,

      previousState,
      t$: useI18n().t,
    };
  },
});

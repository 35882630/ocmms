import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkShift } from '@/shared/model/work-shift.model';

import WorkShiftService from './work-shift.service';

export default defineComponent({
  name: 'WorkShiftDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workShiftService = inject('workShiftService', () => new WorkShiftService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workShift: Ref<IWorkShift> = ref({});

    const retrieveWorkShift = async workShiftId => {
      try {
        const res = await workShiftService().find(workShiftId);
        workShift.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workShiftId) {
      retrieveWorkShift(route.params.workShiftId);
    }

    return {
      ...dateFormat,
      workShift,

      previousState,
      t$: useI18n().t,
    };
  },
});

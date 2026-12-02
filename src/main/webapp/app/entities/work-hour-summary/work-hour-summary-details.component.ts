import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkHourSummary } from '@/shared/model/work-hour-summary.model';

import WorkHourSummaryService from './work-hour-summary.service';

export default defineComponent({
  name: 'WorkHourSummaryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workHourSummaryService = inject('workHourSummaryService', () => new WorkHourSummaryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workHourSummary: Ref<IWorkHourSummary> = ref({});

    const retrieveWorkHourSummary = async workHourSummaryId => {
      try {
        const res = await workHourSummaryService().find(workHourSummaryId);
        workHourSummary.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workHourSummaryId) {
      retrieveWorkHourSummary(route.params.workHourSummaryId);
    }

    return {
      ...dateFormat,
      workHourSummary,

      previousState,
      t$: useI18n().t,
    };
  },
});

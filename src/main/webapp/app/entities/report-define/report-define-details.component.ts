import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IReportDefine } from '@/shared/model/report-define.model';

import ReportDefineService from './report-define.service';

export default defineComponent({
  name: 'ReportDefineDetails',
  setup() {
    const dateFormat = useDateFormat();
    const reportDefineService = inject('reportDefineService', () => new ReportDefineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const reportDefine: Ref<IReportDefine> = ref({});

    const retrieveReportDefine = async reportDefineId => {
      try {
        const res = await reportDefineService().find(reportDefineId);
        reportDefine.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.reportDefineId) {
      retrieveReportDefine(route.params.reportDefineId);
    }

    return {
      ...dateFormat,
      reportDefine,

      previousState,
      t$: useI18n().t,
    };
  },
});

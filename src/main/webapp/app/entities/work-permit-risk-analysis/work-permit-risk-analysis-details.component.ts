import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkPermitRiskAnalysis } from '@/shared/model/work-permit-risk-analysis.model';

import WorkPermitRiskAnalysisService from './work-permit-risk-analysis.service';

export default defineComponent({
  name: 'WorkPermitRiskAnalysisDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workPermitRiskAnalysisService = inject('workPermitRiskAnalysisService', () => new WorkPermitRiskAnalysisService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workPermitRiskAnalysis: Ref<IWorkPermitRiskAnalysis> = ref({});

    const retrieveWorkPermitRiskAnalysis = async workPermitRiskAnalysisId => {
      try {
        const res = await workPermitRiskAnalysisService().find(workPermitRiskAnalysisId);
        workPermitRiskAnalysis.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitRiskAnalysisId) {
      retrieveWorkPermitRiskAnalysis(route.params.workPermitRiskAnalysisId);
    }

    return {
      ...dateFormat,
      workPermitRiskAnalysis,

      previousState,
      t$: useI18n().t,
    };
  },
});

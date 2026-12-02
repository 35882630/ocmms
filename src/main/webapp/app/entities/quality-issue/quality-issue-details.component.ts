import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IQualityIssue } from '@/shared/model/quality-issue.model';

import QualityIssueService from './quality-issue.service';

export default defineComponent({
  name: 'QualityIssueDetails',
  setup() {
    const dateFormat = useDateFormat();
    const qualityIssueService = inject('qualityIssueService', () => new QualityIssueService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const qualityIssue: Ref<IQualityIssue> = ref({});

    const retrieveQualityIssue = async qualityIssueId => {
      try {
        const res = await qualityIssueService().find(qualityIssueId);
        qualityIssue.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.qualityIssueId) {
      retrieveQualityIssue(route.params.qualityIssueId);
    }

    return {
      ...dateFormat,
      qualityIssue,

      previousState,
      t$: useI18n().t,
    };
  },
});

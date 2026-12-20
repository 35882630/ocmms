import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IReportTemplate } from '@/shared/model/report-template.model';

import ReportTemplateService from './report-template.service';

export default defineComponent({
  name: 'ReportTemplateDetails',
  setup() {
    const dateFormat = useDateFormat();
    const reportTemplateService = inject('reportTemplateService', () => new ReportTemplateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const reportTemplate: Ref<IReportTemplate> = ref({});

    const retrieveReportTemplate = async reportTemplateId => {
      try {
        const res = await reportTemplateService().find(reportTemplateId);
        reportTemplate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.reportTemplateId) {
      retrieveReportTemplate(route.params.reportTemplateId);
    }

    return {
      ...dateFormat,
      reportTemplate,

      previousState,
      t$: useI18n().t,
    };
  },
});

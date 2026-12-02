import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IProjectSummary } from '@/shared/model/project-summary.model';

import ProjectSummaryService from './project-summary.service';

export default defineComponent({
  name: 'ProjectSummaryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const projectSummaryService = inject('projectSummaryService', () => new ProjectSummaryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const projectSummary: Ref<IProjectSummary> = ref({});

    const retrieveProjectSummary = async projectSummaryId => {
      try {
        const res = await projectSummaryService().find(projectSummaryId);
        projectSummary.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectSummaryId) {
      retrieveProjectSummary(route.params.projectSummaryId);
    }

    return {
      ...dateFormat,
      projectSummary,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

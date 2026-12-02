import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProjectPlan } from '@/shared/model/project-plan.model';

import ProjectPlanService from './project-plan.service';

export default defineComponent({
  name: 'ProjectPlanDetails',
  setup() {
    const dateFormat = useDateFormat();
    const projectPlanService = inject('projectPlanService', () => new ProjectPlanService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const projectPlan: Ref<IProjectPlan> = ref({});

    const retrieveProjectPlan = async projectPlanId => {
      try {
        const res = await projectPlanService().find(projectPlanId);
        projectPlan.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectPlanId) {
      retrieveProjectPlan(route.params.projectPlanId);
    }

    return {
      ...dateFormat,
      projectPlan,

      previousState,
      t$: useI18n().t,
    };
  },
});

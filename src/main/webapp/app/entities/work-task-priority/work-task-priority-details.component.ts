import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkTaskPriority } from '@/shared/model/work-task-priority.model';

import WorkTaskPriorityService from './work-task-priority.service';

export default defineComponent({
  name: 'WorkTaskPriorityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workTaskPriorityService = inject('workTaskPriorityService', () => new WorkTaskPriorityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workTaskPriority: Ref<IWorkTaskPriority> = ref({});

    const retrieveWorkTaskPriority = async workTaskPriorityId => {
      try {
        const res = await workTaskPriorityService().find(workTaskPriorityId);
        workTaskPriority.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workTaskPriorityId) {
      retrieveWorkTaskPriority(route.params.workTaskPriorityId);
    }

    return {
      ...dateFormat,
      workTaskPriority,

      previousState,
      t$: useI18n().t,
    };
  },
});

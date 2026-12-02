import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkTask } from '@/shared/model/work-task.model';

import WorkTaskService from './work-task.service';

export default defineComponent({
  name: 'WorkTaskDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workTaskService = inject('workTaskService', () => new WorkTaskService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workTask: Ref<IWorkTask> = ref({});

    const retrieveWorkTask = async workTaskId => {
      try {
        const res = await workTaskService().find(workTaskId);
        workTask.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workTaskId) {
      retrieveWorkTask(route.params.workTaskId);
    }

    return {
      ...dateFormat,
      workTask,

      previousState,
      t$: useI18n().t,
    };
  },
});

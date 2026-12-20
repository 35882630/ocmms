import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IProjectTask } from '@/shared/model/project-task.model';

import ProjectTaskService from './project-task.service';

export default defineComponent({
  name: 'ProjectTaskDetails',
  setup() {
    const dateFormat = useDateFormat();
    const projectTaskService = inject('projectTaskService', () => new ProjectTaskService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const projectTask: Ref<IProjectTask> = ref({});

    const retrieveProjectTask = async projectTaskId => {
      try {
        const res = await projectTaskService().find(projectTaskId);
        projectTask.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectTaskId) {
      retrieveProjectTask(route.params.projectTaskId);
    }

    return {
      ...dateFormat,
      projectTask,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

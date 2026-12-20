import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkTaskCategory } from '@/shared/model/work-task-category.model';

import WorkTaskCategoryService from './work-task-category.service';

export default defineComponent({
  name: 'WorkTaskCategoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workTaskCategoryService = inject('workTaskCategoryService', () => new WorkTaskCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workTaskCategory: Ref<IWorkTaskCategory> = ref({});

    const retrieveWorkTaskCategory = async workTaskCategoryId => {
      try {
        const res = await workTaskCategoryService().find(workTaskCategoryId);
        workTaskCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workTaskCategoryId) {
      retrieveWorkTaskCategory(route.params.workTaskCategoryId);
    }

    return {
      ...dateFormat,
      workTaskCategory,

      previousState,
      t$: useI18n().t,
    };
  },
});

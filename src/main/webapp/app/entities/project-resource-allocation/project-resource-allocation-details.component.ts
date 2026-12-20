import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProjectResourceAllocation } from '@/shared/model/project-resource-allocation.model';

import ProjectResourceAllocationService from './project-resource-allocation.service';

export default defineComponent({
  name: 'ProjectResourceAllocationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const projectResourceAllocationService = inject('projectResourceAllocationService', () => new ProjectResourceAllocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const projectResourceAllocation: Ref<IProjectResourceAllocation> = ref({});

    const retrieveProjectResourceAllocation = async projectResourceAllocationId => {
      try {
        const res = await projectResourceAllocationService().find(projectResourceAllocationId);
        projectResourceAllocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectResourceAllocationId) {
      retrieveProjectResourceAllocation(route.params.projectResourceAllocationId);
    }

    return {
      ...dateFormat,
      projectResourceAllocation,

      previousState,
      t$: useI18n().t,
    };
  },
});

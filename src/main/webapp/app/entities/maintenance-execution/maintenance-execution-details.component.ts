import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceExecution } from '@/shared/model/maintenance-execution.model';

import MaintenanceExecutionService from './maintenance-execution.service';

export default defineComponent({
  name: 'MaintenanceExecutionDetails',
  setup() {
    const dateFormat = useDateFormat();
    const maintenanceExecutionService = inject('maintenanceExecutionService', () => new MaintenanceExecutionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const maintenanceExecution: Ref<IMaintenanceExecution> = ref({});

    const retrieveMaintenanceExecution = async maintenanceExecutionId => {
      try {
        const res = await maintenanceExecutionService().find(maintenanceExecutionId);
        maintenanceExecution.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceExecutionId) {
      retrieveMaintenanceExecution(route.params.maintenanceExecutionId);
    }

    return {
      ...dateFormat,
      maintenanceExecution,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

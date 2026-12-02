import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceExecution } from '@/shared/model/maintenance-execution.model';

import MaintenanceExecutionService from './maintenance-execution.service';

export default defineComponent({
  name: 'MaintenanceExecution',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const maintenanceExecutionService = inject('maintenanceExecutionService', () => new MaintenanceExecutionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceExecutions: Ref<IMaintenanceExecution[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaintenanceExecutions = async () => {
      isFetching.value = true;
      try {
        const res = await maintenanceExecutionService().retrieve();
        maintenanceExecutions.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaintenanceExecutions();
    };

    onMounted(async () => {
      await retrieveMaintenanceExecutions();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaintenanceExecution) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaintenanceExecution = async () => {
      try {
        await maintenanceExecutionService().delete(removeId.value);
        const message = t$('ocmmsApp.maintenanceExecution.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaintenanceExecutions();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      maintenanceExecutions,
      handleSyncList,
      isFetching,
      retrieveMaintenanceExecutions,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaintenanceExecution,
      t$,
      ...dataUtils,
    };
  },
});

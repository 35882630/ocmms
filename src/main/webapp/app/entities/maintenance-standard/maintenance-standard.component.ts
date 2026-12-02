import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';

import MaintenanceStandardService from './maintenance-standard.service';

export default defineComponent({
  name: 'MaintenanceStandard',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const maintenanceStandardService = inject('maintenanceStandardService', () => new MaintenanceStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceStandards: Ref<IMaintenanceStandard[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaintenanceStandards = async () => {
      isFetching.value = true;
      try {
        const res = await maintenanceStandardService().retrieve();
        maintenanceStandards.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaintenanceStandards();
    };

    onMounted(async () => {
      await retrieveMaintenanceStandards();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaintenanceStandard) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaintenanceStandard = async () => {
      try {
        await maintenanceStandardService().delete(removeId.value);
        const message = t$('ocmmsApp.maintenanceStandard.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaintenanceStandards();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      maintenanceStandards,
      handleSyncList,
      isFetching,
      retrieveMaintenanceStandards,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaintenanceStandard,
      t$,
      ...dataUtils,
    };
  },
});

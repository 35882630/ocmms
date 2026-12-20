import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceStandardItem } from '@/shared/model/maintenance-standard-item.model';

import MaintenanceStandardItemService from './maintenance-standard-item.service';

export default defineComponent({
  name: 'MaintenanceStandardItem',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const maintenanceStandardItemService = inject('maintenanceStandardItemService', () => new MaintenanceStandardItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceStandardItems: Ref<IMaintenanceStandardItem[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaintenanceStandardItems = async () => {
      isFetching.value = true;
      try {
        const res = await maintenanceStandardItemService().retrieve();
        maintenanceStandardItems.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaintenanceStandardItems();
    };

    onMounted(async () => {
      await retrieveMaintenanceStandardItems();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaintenanceStandardItem) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaintenanceStandardItem = async () => {
      try {
        await maintenanceStandardItemService().delete(removeId.value);
        const message = t$('ocmmsApp.maintenanceStandardItem.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaintenanceStandardItems();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      maintenanceStandardItems,
      handleSyncList,
      isFetching,
      retrieveMaintenanceStandardItems,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaintenanceStandardItem,
      t$,
      ...dataUtils,
    };
  },
});

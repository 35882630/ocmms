import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceExecutionItem } from '@/shared/model/maintenance-execution-item.model';

import MaintenanceExecutionItemService from './maintenance-execution-item.service';

export default defineComponent({
  name: 'MaintenanceExecutionItem',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const maintenanceExecutionItemService = inject('maintenanceExecutionItemService', () => new MaintenanceExecutionItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceExecutionItems: Ref<IMaintenanceExecutionItem[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaintenanceExecutionItems = async () => {
      isFetching.value = true;
      try {
        const res = await maintenanceExecutionItemService().retrieve();
        maintenanceExecutionItems.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaintenanceExecutionItems();
    };

    onMounted(async () => {
      await retrieveMaintenanceExecutionItems();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaintenanceExecutionItem) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaintenanceExecutionItem = async () => {
      try {
        await maintenanceExecutionItemService().delete(removeId.value);
        const message = t$('ocmmsApp.maintenanceExecutionItem.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaintenanceExecutionItems();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      maintenanceExecutionItems,
      handleSyncList,
      isFetching,
      retrieveMaintenanceExecutionItems,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaintenanceExecutionItem,
      t$,
      ...dataUtils,
    };
  },
});

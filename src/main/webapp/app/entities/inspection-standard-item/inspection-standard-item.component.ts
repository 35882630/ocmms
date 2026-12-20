import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IInspectionStandardItem } from '@/shared/model/inspection-standard-item.model';

import InspectionStandardItemService from './inspection-standard-item.service';

export default defineComponent({
  name: 'InspectionStandardItem',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const inspectionStandardItemService = inject('inspectionStandardItemService', () => new InspectionStandardItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const inspectionStandardItems: Ref<IInspectionStandardItem[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveInspectionStandardItems = async () => {
      isFetching.value = true;
      try {
        const res = await inspectionStandardItemService().retrieve();
        inspectionStandardItems.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveInspectionStandardItems();
    };

    onMounted(async () => {
      await retrieveInspectionStandardItems();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IInspectionStandardItem) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeInspectionStandardItem = async () => {
      try {
        await inspectionStandardItemService().delete(removeId.value);
        const message = t$('ocmmsApp.inspectionStandardItem.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveInspectionStandardItems();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      inspectionStandardItems,
      handleSyncList,
      isFetching,
      retrieveInspectionStandardItems,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeInspectionStandardItem,
      t$,
      ...dataUtils,
    };
  },
});

import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IFixedAssetInventoryItem } from '@/shared/model/fixed-asset-inventory-item.model';

import FixedAssetInventoryItemService from './fixed-asset-inventory-item.service';

export default defineComponent({
  name: 'FixedAssetInventoryItem',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const fixedAssetInventoryItemService = inject('fixedAssetInventoryItemService', () => new FixedAssetInventoryItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const fixedAssetInventoryItems: Ref<IFixedAssetInventoryItem[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveFixedAssetInventoryItems = async () => {
      isFetching.value = true;
      try {
        const res = await fixedAssetInventoryItemService().retrieve();
        fixedAssetInventoryItems.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveFixedAssetInventoryItems();
    };

    onMounted(async () => {
      await retrieveFixedAssetInventoryItems();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IFixedAssetInventoryItem) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeFixedAssetInventoryItem = async () => {
      try {
        await fixedAssetInventoryItemService().delete(removeId.value);
        const message = t$('ocmmsApp.fixedAssetInventoryItem.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveFixedAssetInventoryItems();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      fixedAssetInventoryItems,
      handleSyncList,
      isFetching,
      retrieveFixedAssetInventoryItems,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeFixedAssetInventoryItem,
      t$,
      ...dataUtils,
    };
  },
});

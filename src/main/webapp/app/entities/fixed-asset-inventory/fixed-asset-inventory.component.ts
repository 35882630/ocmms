import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IFixedAssetInventory } from '@/shared/model/fixed-asset-inventory.model';

import FixedAssetInventoryService from './fixed-asset-inventory.service';

export default defineComponent({
  name: 'FixedAssetInventory',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const fixedAssetInventoryService = inject('fixedAssetInventoryService', () => new FixedAssetInventoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const fixedAssetInventories: Ref<IFixedAssetInventory[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveFixedAssetInventorys = async () => {
      isFetching.value = true;
      try {
        const res = await fixedAssetInventoryService().retrieve();
        fixedAssetInventories.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveFixedAssetInventorys();
    };

    onMounted(async () => {
      await retrieveFixedAssetInventorys();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IFixedAssetInventory) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeFixedAssetInventory = async () => {
      try {
        await fixedAssetInventoryService().delete(removeId.value);
        const message = t$('ocmmsApp.fixedAssetInventory.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveFixedAssetInventorys();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      fixedAssetInventories,
      handleSyncList,
      isFetching,
      retrieveFixedAssetInventorys,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeFixedAssetInventory,
      t$,
      ...dataUtils,
    };
  },
});

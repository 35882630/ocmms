import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IFixedAssetInventoryItem } from '@/shared/model/fixed-asset-inventory-item.model';

import FixedAssetInventoryItemService from './fixed-asset-inventory-item.service';

export default defineComponent({
  name: 'FixedAssetInventoryItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const fixedAssetInventoryItemService = inject('fixedAssetInventoryItemService', () => new FixedAssetInventoryItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const fixedAssetInventoryItem: Ref<IFixedAssetInventoryItem> = ref({});

    const retrieveFixedAssetInventoryItem = async fixedAssetInventoryItemId => {
      try {
        const res = await fixedAssetInventoryItemService().find(fixedAssetInventoryItemId);
        fixedAssetInventoryItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.fixedAssetInventoryItemId) {
      retrieveFixedAssetInventoryItem(route.params.fixedAssetInventoryItemId);
    }

    return {
      ...dateFormat,
      fixedAssetInventoryItem,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

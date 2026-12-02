import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IFixedAssetInventory } from '@/shared/model/fixed-asset-inventory.model';

import FixedAssetInventoryService from './fixed-asset-inventory.service';

export default defineComponent({
  name: 'FixedAssetInventoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const fixedAssetInventoryService = inject('fixedAssetInventoryService', () => new FixedAssetInventoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const fixedAssetInventory: Ref<IFixedAssetInventory> = ref({});

    const retrieveFixedAssetInventory = async fixedAssetInventoryId => {
      try {
        const res = await fixedAssetInventoryService().find(fixedAssetInventoryId);
        fixedAssetInventory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.fixedAssetInventoryId) {
      retrieveFixedAssetInventory(route.params.fixedAssetInventoryId);
    }

    return {
      ...dateFormat,
      fixedAssetInventory,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialInventoryCountItem } from '@/shared/model/material-inventory-count-item.model';

import MaterialInventoryCountItemService from './material-inventory-count-item.service';

export default defineComponent({
  name: 'MaterialInventoryCountItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialInventoryCountItemService = inject('materialInventoryCountItemService', () => new MaterialInventoryCountItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialInventoryCountItem: Ref<IMaterialInventoryCountItem> = ref({});

    const retrieveMaterialInventoryCountItem = async materialInventoryCountItemId => {
      try {
        const res = await materialInventoryCountItemService().find(materialInventoryCountItemId);
        materialInventoryCountItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInventoryCountItemId) {
      retrieveMaterialInventoryCountItem(route.params.materialInventoryCountItemId);
    }

    return {
      ...dateFormat,
      materialInventoryCountItem,

      previousState,
      t$: useI18n().t,
    };
  },
});

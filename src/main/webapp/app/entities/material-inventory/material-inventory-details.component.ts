import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';

import MaterialInventoryService from './material-inventory.service';

export default defineComponent({
  name: 'MaterialInventoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialInventory: Ref<IMaterialInventory> = ref({});

    const retrieveMaterialInventory = async materialInventoryId => {
      try {
        const res = await materialInventoryService().find(materialInventoryId);
        materialInventory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInventoryId) {
      retrieveMaterialInventory(route.params.materialInventoryId);
    }

    return {
      ...dateFormat,
      materialInventory,

      previousState,
      t$: useI18n().t,
    };
  },
});

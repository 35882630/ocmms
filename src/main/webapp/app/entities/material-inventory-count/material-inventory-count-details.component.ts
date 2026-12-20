import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialInventoryCount } from '@/shared/model/material-inventory-count.model';

import MaterialInventoryCountService from './material-inventory-count.service';

export default defineComponent({
  name: 'MaterialInventoryCountDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialInventoryCountService = inject('materialInventoryCountService', () => new MaterialInventoryCountService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialInventoryCount: Ref<IMaterialInventoryCount> = ref({});

    const retrieveMaterialInventoryCount = async materialInventoryCountId => {
      try {
        const res = await materialInventoryCountService().find(materialInventoryCountId);
        materialInventoryCount.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInventoryCountId) {
      retrieveMaterialInventoryCount(route.params.materialInventoryCountId);
    }

    return {
      ...dateFormat,
      materialInventoryCount,

      previousState,
      t$: useI18n().t,
    };
  },
});

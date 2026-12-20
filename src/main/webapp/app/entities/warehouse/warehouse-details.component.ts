import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWarehouse } from '@/shared/model/warehouse.model';

import WarehouseService from './warehouse.service';

export default defineComponent({
  name: 'WarehouseDetails',
  setup() {
    const dateFormat = useDateFormat();
    const warehouseService = inject('warehouseService', () => new WarehouseService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const warehouse: Ref<IWarehouse> = ref({});

    const retrieveWarehouse = async warehouseId => {
      try {
        const res = await warehouseService().find(warehouseId);
        warehouse.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.warehouseId) {
      retrieveWarehouse(route.params.warehouseId);
    }

    return {
      ...dateFormat,
      warehouse,

      previousState,
      t$: useI18n().t,
    };
  },
});

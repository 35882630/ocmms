import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceStandardItem } from '@/shared/model/maintenance-standard-item.model';

import MaintenanceStandardItemService from './maintenance-standard-item.service';

export default defineComponent({
  name: 'MaintenanceStandardItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const maintenanceStandardItemService = inject('maintenanceStandardItemService', () => new MaintenanceStandardItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const maintenanceStandardItem: Ref<IMaintenanceStandardItem> = ref({});

    const retrieveMaintenanceStandardItem = async maintenanceStandardItemId => {
      try {
        const res = await maintenanceStandardItemService().find(maintenanceStandardItemId);
        maintenanceStandardItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceStandardItemId) {
      retrieveMaintenanceStandardItem(route.params.maintenanceStandardItemId);
    }

    return {
      ...dateFormat,
      maintenanceStandardItem,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

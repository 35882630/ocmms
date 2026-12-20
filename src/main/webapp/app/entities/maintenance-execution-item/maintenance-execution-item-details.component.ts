import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceExecutionItem } from '@/shared/model/maintenance-execution-item.model';

import MaintenanceExecutionItemService from './maintenance-execution-item.service';

export default defineComponent({
  name: 'MaintenanceExecutionItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const maintenanceExecutionItemService = inject('maintenanceExecutionItemService', () => new MaintenanceExecutionItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const maintenanceExecutionItem: Ref<IMaintenanceExecutionItem> = ref({});

    const retrieveMaintenanceExecutionItem = async maintenanceExecutionItemId => {
      try {
        const res = await maintenanceExecutionItemService().find(maintenanceExecutionItemId);
        maintenanceExecutionItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceExecutionItemId) {
      retrieveMaintenanceExecutionItem(route.params.maintenanceExecutionItemId);
    }

    return {
      ...dateFormat,
      maintenanceExecutionItem,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

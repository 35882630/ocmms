import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';

import MaintenanceStandardService from './maintenance-standard.service';

export default defineComponent({
  name: 'MaintenanceStandardDetails',
  setup() {
    const dateFormat = useDateFormat();
    const maintenanceStandardService = inject('maintenanceStandardService', () => new MaintenanceStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const maintenanceStandard: Ref<IMaintenanceStandard> = ref({});

    const retrieveMaintenanceStandard = async maintenanceStandardId => {
      try {
        const res = await maintenanceStandardService().find(maintenanceStandardId);
        maintenanceStandard.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceStandardId) {
      retrieveMaintenanceStandard(route.params.maintenanceStandardId);
    }

    return {
      ...dateFormat,
      maintenanceStandard,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

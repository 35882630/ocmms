import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';

import UtilityMeterService from './utility-meter.service';

export default defineComponent({
  name: 'UtilityMeterDetails',
  setup() {
    const dateFormat = useDateFormat();
    const utilityMeterService = inject('utilityMeterService', () => new UtilityMeterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const utilityMeter: Ref<IUtilityMeter> = ref({});

    const retrieveUtilityMeter = async utilityMeterId => {
      try {
        const res = await utilityMeterService().find(utilityMeterId);
        utilityMeter.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.utilityMeterId) {
      retrieveUtilityMeter(route.params.utilityMeterId);
    }

    return {
      ...dateFormat,
      utilityMeter,

      previousState,
      t$: useI18n().t,
    };
  },
});

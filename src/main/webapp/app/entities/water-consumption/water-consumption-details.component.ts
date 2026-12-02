import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWaterConsumption } from '@/shared/model/water-consumption.model';

import WaterConsumptionService from './water-consumption.service';

export default defineComponent({
  name: 'WaterConsumptionDetails',
  setup() {
    const dateFormat = useDateFormat();
    const waterConsumptionService = inject('waterConsumptionService', () => new WaterConsumptionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const waterConsumption: Ref<IWaterConsumption> = ref({});

    const retrieveWaterConsumption = async waterConsumptionId => {
      try {
        const res = await waterConsumptionService().find(waterConsumptionId);
        waterConsumption.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.waterConsumptionId) {
      retrieveWaterConsumption(route.params.waterConsumptionId);
    }

    return {
      ...dateFormat,
      waterConsumption,

      previousState,
      t$: useI18n().t,
    };
  },
});

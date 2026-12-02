import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IElectricityConsumption } from '@/shared/model/electricity-consumption.model';

import ElectricityConsumptionService from './electricity-consumption.service';

export default defineComponent({
  name: 'ElectricityConsumptionDetails',
  setup() {
    const dateFormat = useDateFormat();
    const electricityConsumptionService = inject('electricityConsumptionService', () => new ElectricityConsumptionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const electricityConsumption: Ref<IElectricityConsumption> = ref({});

    const retrieveElectricityConsumption = async electricityConsumptionId => {
      try {
        const res = await electricityConsumptionService().find(electricityConsumptionId);
        electricityConsumption.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.electricityConsumptionId) {
      retrieveElectricityConsumption(route.params.electricityConsumptionId);
    }

    return {
      ...dateFormat,
      electricityConsumption,

      previousState,
      t$: useI18n().t,
    };
  },
});

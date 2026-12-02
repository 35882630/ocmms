import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IElectricityIntensity } from '@/shared/model/electricity-intensity.model';

import ElectricityIntensityService from './electricity-intensity.service';

export default defineComponent({
  name: 'ElectricityIntensityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const electricityIntensityService = inject('electricityIntensityService', () => new ElectricityIntensityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const electricityIntensity: Ref<IElectricityIntensity> = ref({});

    const retrieveElectricityIntensity = async electricityIntensityId => {
      try {
        const res = await electricityIntensityService().find(electricityIntensityId);
        electricityIntensity.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.electricityIntensityId) {
      retrieveElectricityIntensity(route.params.electricityIntensityId);
    }

    return {
      ...dateFormat,
      electricityIntensity,

      previousState,
      t$: useI18n().t,
    };
  },
});

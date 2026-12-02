import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWaterIntensity } from '@/shared/model/water-intensity.model';

import WaterIntensityService from './water-intensity.service';

export default defineComponent({
  name: 'WaterIntensityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const waterIntensityService = inject('waterIntensityService', () => new WaterIntensityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const waterIntensity: Ref<IWaterIntensity> = ref({});

    const retrieveWaterIntensity = async waterIntensityId => {
      try {
        const res = await waterIntensityService().find(waterIntensityId);
        waterIntensity.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.waterIntensityId) {
      retrieveWaterIntensity(route.params.waterIntensityId);
    }

    return {
      ...dateFormat,
      waterIntensity,

      previousState,
      t$: useI18n().t,
    };
  },
});

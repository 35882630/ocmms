import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';

import SolarInverterService from './solar-inverter.service';

export default defineComponent({
  name: 'SolarInverterDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarInverterService = inject('solarInverterService', () => new SolarInverterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarInverter: Ref<ISolarInverter> = ref({});

    const retrieveSolarInverter = async solarInverterId => {
      try {
        const res = await solarInverterService().find(solarInverterId);
        solarInverter.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarInverterId) {
      retrieveSolarInverter(route.params.solarInverterId);
    }

    return {
      ...dateFormat,
      solarInverter,

      previousState,
      t$: useI18n().t,
    };
  },
});

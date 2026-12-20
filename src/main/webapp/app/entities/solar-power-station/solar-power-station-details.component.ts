import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarPowerStation } from '@/shared/model/solar-power-station.model';

import SolarPowerStationService from './solar-power-station.service';

export default defineComponent({
  name: 'SolarPowerStationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarPowerStationService = inject('solarPowerStationService', () => new SolarPowerStationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarPowerStation: Ref<ISolarPowerStation> = ref({});

    const retrieveSolarPowerStation = async solarPowerStationId => {
      try {
        const res = await solarPowerStationService().find(solarPowerStationId);
        solarPowerStation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarPowerStationId) {
      retrieveSolarPowerStation(route.params.solarPowerStationId);
    }

    return {
      ...dateFormat,
      solarPowerStation,

      previousState,
      t$: useI18n().t,
    };
  },
});

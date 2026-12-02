import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarInverterRealtimeData } from '@/shared/model/solar-inverter-realtime-data.model';

import SolarInverterRealtimeDataService from './solar-inverter-realtime-data.service';

export default defineComponent({
  name: 'SolarInverterRealtimeDataDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarInverterRealtimeDataService = inject('solarInverterRealtimeDataService', () => new SolarInverterRealtimeDataService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarInverterRealtimeData: Ref<ISolarInverterRealtimeData> = ref({});

    const retrieveSolarInverterRealtimeData = async solarInverterRealtimeDataId => {
      try {
        const res = await solarInverterRealtimeDataService().find(solarInverterRealtimeDataId);
        solarInverterRealtimeData.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarInverterRealtimeDataId) {
      retrieveSolarInverterRealtimeData(route.params.solarInverterRealtimeDataId);
    }

    return {
      ...dateFormat,
      solarInverterRealtimeData,

      previousState,
      t$: useI18n().t,
    };
  },
});

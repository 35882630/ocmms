import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarDcArrayRealtimeData } from '@/shared/model/solar-dc-array-realtime-data.model';

import SolarDcArrayRealtimeDataService from './solar-dc-array-realtime-data.service';

export default defineComponent({
  name: 'SolarDcArrayRealtimeDataDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarDcArrayRealtimeDataService = inject('solarDcArrayRealtimeDataService', () => new SolarDcArrayRealtimeDataService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarDcArrayRealtimeData: Ref<ISolarDcArrayRealtimeData> = ref({});

    const retrieveSolarDcArrayRealtimeData = async solarDcArrayRealtimeDataId => {
      try {
        const res = await solarDcArrayRealtimeDataService().find(solarDcArrayRealtimeDataId);
        solarDcArrayRealtimeData.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarDcArrayRealtimeDataId) {
      retrieveSolarDcArrayRealtimeData(route.params.solarDcArrayRealtimeDataId);
    }

    return {
      ...dateFormat,
      solarDcArrayRealtimeData,

      previousState,
      t$: useI18n().t,
    };
  },
});

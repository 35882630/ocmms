import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarGenerationHistory } from '@/shared/model/solar-generation-history.model';

import SolarGenerationHistoryService from './solar-generation-history.service';

export default defineComponent({
  name: 'SolarGenerationHistoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarGenerationHistoryService = inject('solarGenerationHistoryService', () => new SolarGenerationHistoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarGenerationHistory: Ref<ISolarGenerationHistory> = ref({});

    const retrieveSolarGenerationHistory = async solarGenerationHistoryId => {
      try {
        const res = await solarGenerationHistoryService().find(solarGenerationHistoryId);
        solarGenerationHistory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarGenerationHistoryId) {
      retrieveSolarGenerationHistory(route.params.solarGenerationHistoryId);
    }

    return {
      ...dateFormat,
      solarGenerationHistory,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILowTemperatureWorkPermit } from '@/shared/model/low-temperature-work-permit.model';

import LowTemperatureWorkPermitService from './low-temperature-work-permit.service';

export default defineComponent({
  name: 'LowTemperatureWorkPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const lowTemperatureWorkPermitService = inject('lowTemperatureWorkPermitService', () => new LowTemperatureWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const lowTemperatureWorkPermit: Ref<ILowTemperatureWorkPermit> = ref({});

    const retrieveLowTemperatureWorkPermit = async lowTemperatureWorkPermitId => {
      try {
        const res = await lowTemperatureWorkPermitService().find(lowTemperatureWorkPermitId);
        lowTemperatureWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lowTemperatureWorkPermitId) {
      retrieveLowTemperatureWorkPermit(route.params.lowTemperatureWorkPermitId);
    }

    return {
      ...dateFormat,
      lowTemperatureWorkPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

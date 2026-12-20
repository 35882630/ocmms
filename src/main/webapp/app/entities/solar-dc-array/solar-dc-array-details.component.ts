import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarDcArray } from '@/shared/model/solar-dc-array.model';

import SolarDcArrayService from './solar-dc-array.service';

export default defineComponent({
  name: 'SolarDcArrayDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarDcArrayService = inject('solarDcArrayService', () => new SolarDcArrayService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarDcArray: Ref<ISolarDcArray> = ref({});

    const retrieveSolarDcArray = async solarDcArrayId => {
      try {
        const res = await solarDcArrayService().find(solarDcArrayId);
        solarDcArray.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarDcArrayId) {
      retrieveSolarDcArray(route.params.solarDcArrayId);
    }

    return {
      ...dateFormat,
      solarDcArray,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IObservationHazardous } from '@/shared/model/observation-hazardous.model';

import ObservationHazardousService from './observation-hazardous.service';

export default defineComponent({
  name: 'ObservationHazardousDetails',
  setup() {
    const dateFormat = useDateFormat();
    const observationHazardousService = inject('observationHazardousService', () => new ObservationHazardousService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const observationHazardous: Ref<IObservationHazardous> = ref({});

    const retrieveObservationHazardous = async observationHazardousId => {
      try {
        const res = await observationHazardousService().find(observationHazardousId);
        observationHazardous.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.observationHazardousId) {
      retrieveObservationHazardous(route.params.observationHazardousId);
    }

    return {
      ...dateFormat,
      observationHazardous,

      previousState,
      t$: useI18n().t,
    };
  },
});

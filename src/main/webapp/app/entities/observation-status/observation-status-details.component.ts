import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IObservationStatus } from '@/shared/model/observation-status.model';

import ObservationStatusService from './observation-status.service';

export default defineComponent({
  name: 'ObservationStatusDetails',
  setup() {
    const dateFormat = useDateFormat();
    const observationStatusService = inject('observationStatusService', () => new ObservationStatusService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const observationStatus: Ref<IObservationStatus> = ref({});

    const retrieveObservationStatus = async observationStatusId => {
      try {
        const res = await observationStatusService().find(observationStatusId);
        observationStatus.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.observationStatusId) {
      retrieveObservationStatus(route.params.observationStatusId);
    }

    return {
      ...dateFormat,
      observationStatus,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';

import FunctionalLocationService from './functional-location.service';

export default defineComponent({
  name: 'FunctionalLocationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const functionalLocation: Ref<IFunctionalLocation> = ref({});

    const retrieveFunctionalLocation = async functionalLocationId => {
      try {
        const res = await functionalLocationService().find(functionalLocationId);
        functionalLocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.functionalLocationId) {
      retrieveFunctionalLocation(route.params.functionalLocationId);
    }

    return {
      ...dateFormat,
      functionalLocation,

      previousState,
      t$: useI18n().t,
    };
  },
});

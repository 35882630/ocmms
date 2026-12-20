import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IVisitorRegistration } from '@/shared/model/visitor-registration.model';

import VisitorRegistrationService from './visitor-registration.service';

export default defineComponent({
  name: 'VisitorRegistrationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const visitorRegistrationService = inject('visitorRegistrationService', () => new VisitorRegistrationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const visitorRegistration: Ref<IVisitorRegistration> = ref({});

    const retrieveVisitorRegistration = async visitorRegistrationId => {
      try {
        const res = await visitorRegistrationService().find(visitorRegistrationId);
        visitorRegistration.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.visitorRegistrationId) {
      retrieveVisitorRegistration(route.params.visitorRegistrationId);
    }

    return {
      ...dateFormat,
      visitorRegistration,

      previousState,
      t$: useI18n().t,
    };
  },
});

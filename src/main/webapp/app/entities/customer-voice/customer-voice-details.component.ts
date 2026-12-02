import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ICustomerVoice } from '@/shared/model/customer-voice.model';

import CustomerVoiceService from './customer-voice.service';

export default defineComponent({
  name: 'CustomerVoiceDetails',
  setup() {
    const dateFormat = useDateFormat();
    const customerVoiceService = inject('customerVoiceService', () => new CustomerVoiceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const customerVoice: Ref<ICustomerVoice> = ref({});

    const retrieveCustomerVoice = async customerVoiceId => {
      try {
        const res = await customerVoiceService().find(customerVoiceId);
        customerVoice.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.customerVoiceId) {
      retrieveCustomerVoice(route.params.customerVoiceId);
    }

    return {
      ...dateFormat,
      customerVoice,

      previousState,
      t$: useI18n().t,
    };
  },
});

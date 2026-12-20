import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOtDevice } from '@/shared/model/ot-device.model';

import OtDeviceService from './ot-device.service';

export default defineComponent({
  name: 'OtDeviceDetails',
  setup() {
    const dateFormat = useDateFormat();
    const otDeviceService = inject('otDeviceService', () => new OtDeviceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const otDevice: Ref<IOtDevice> = ref({});

    const retrieveOtDevice = async otDeviceId => {
      try {
        const res = await otDeviceService().find(otDeviceId);
        otDevice.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.otDeviceId) {
      retrieveOtDevice(route.params.otDeviceId);
    }

    return {
      ...dateFormat,
      otDevice,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IRfidReaderTerminal } from '@/shared/model/rfid-reader-terminal.model';

import RfidReaderTerminalService from './rfid-reader-terminal.service';

export default defineComponent({
  name: 'RfidReaderTerminalDetails',
  setup() {
    const dateFormat = useDateFormat();
    const rfidReaderTerminalService = inject('rfidReaderTerminalService', () => new RfidReaderTerminalService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const rfidReaderTerminal: Ref<IRfidReaderTerminal> = ref({});

    const retrieveRfidReaderTerminal = async rfidReaderTerminalId => {
      try {
        const res = await rfidReaderTerminalService().find(rfidReaderTerminalId);
        rfidReaderTerminal.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rfidReaderTerminalId) {
      retrieveRfidReaderTerminal(route.params.rfidReaderTerminalId);
    }

    return {
      ...dateFormat,
      rfidReaderTerminal,

      previousState,
      t$: useI18n().t,
    };
  },
});

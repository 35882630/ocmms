import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IRfidReadRecord } from '@/shared/model/rfid-read-record.model';

import RfidReadRecordService from './rfid-read-record.service';

export default defineComponent({
  name: 'RfidReadRecordDetails',
  setup() {
    const dateFormat = useDateFormat();
    const rfidReadRecordService = inject('rfidReadRecordService', () => new RfidReadRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const rfidReadRecord: Ref<IRfidReadRecord> = ref({});

    const retrieveRfidReadRecord = async rfidReadRecordId => {
      try {
        const res = await rfidReadRecordService().find(rfidReadRecordId);
        rfidReadRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rfidReadRecordId) {
      retrieveRfidReadRecord(route.params.rfidReadRecordId);
    }

    return {
      ...dateFormat,
      rfidReadRecord,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

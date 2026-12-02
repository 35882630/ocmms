import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IUtilityCostRecord } from '@/shared/model/utility-cost-record.model';

import UtilityCostRecordService from './utility-cost-record.service';

export default defineComponent({
  name: 'UtilityCostRecordDetails',
  setup() {
    const dateFormat = useDateFormat();
    const utilityCostRecordService = inject('utilityCostRecordService', () => new UtilityCostRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const utilityCostRecord: Ref<IUtilityCostRecord> = ref({});

    const retrieveUtilityCostRecord = async utilityCostRecordId => {
      try {
        const res = await utilityCostRecordService().find(utilityCostRecordId);
        utilityCostRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.utilityCostRecordId) {
      retrieveUtilityCostRecord(route.params.utilityCostRecordId);
    }

    return {
      ...dateFormat,
      utilityCostRecord,

      previousState,
      t$: useI18n().t,
    };
  },
});

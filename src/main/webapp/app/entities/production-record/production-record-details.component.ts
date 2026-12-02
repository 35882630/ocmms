import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProductionRecord } from '@/shared/model/production-record.model';

import ProductionRecordService from './production-record.service';

export default defineComponent({
  name: 'ProductionRecordDetails',
  setup() {
    const dateFormat = useDateFormat();
    const productionRecordService = inject('productionRecordService', () => new ProductionRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const productionRecord: Ref<IProductionRecord> = ref({});

    const retrieveProductionRecord = async productionRecordId => {
      try {
        const res = await productionRecordService().find(productionRecordId);
        productionRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productionRecordId) {
      retrieveProductionRecord(route.params.productionRecordId);
    }

    return {
      ...dateFormat,
      productionRecord,

      previousState,
      t$: useI18n().t,
    };
  },
});

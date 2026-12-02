import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IQualityRate } from '@/shared/model/quality-rate.model';

import QualityRateService from './quality-rate.service';

export default defineComponent({
  name: 'QualityRateDetails',
  setup() {
    const dateFormat = useDateFormat();
    const qualityRateService = inject('qualityRateService', () => new QualityRateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const qualityRate: Ref<IQualityRate> = ref({});

    const retrieveQualityRate = async qualityRateId => {
      try {
        const res = await qualityRateService().find(qualityRateId);
        qualityRate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.qualityRateId) {
      retrieveQualityRate(route.params.qualityRateId);
    }

    return {
      ...dateFormat,
      qualityRate,

      previousState,
      t$: useI18n().t,
    };
  },
});

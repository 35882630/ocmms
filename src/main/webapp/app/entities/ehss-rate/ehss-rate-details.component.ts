import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEhssRate } from '@/shared/model/ehss-rate.model';

import EhssRateService from './ehss-rate.service';

export default defineComponent({
  name: 'EhssRateDetails',
  setup() {
    const dateFormat = useDateFormat();
    const ehssRateService = inject('ehssRateService', () => new EhssRateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const ehssRate: Ref<IEhssRate> = ref({});

    const retrieveEhssRate = async ehssRateId => {
      try {
        const res = await ehssRateService().find(ehssRateId);
        ehssRate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.ehssRateId) {
      retrieveEhssRate(route.params.ehssRateId);
    }

    return {
      ...dateFormat,
      ehssRate,

      previousState,
      t$: useI18n().t,
    };
  },
});

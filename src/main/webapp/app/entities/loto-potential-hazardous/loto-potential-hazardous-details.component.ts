import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILotoPotentialHazardous } from '@/shared/model/loto-potential-hazardous.model';

import LotoPotentialHazardousService from './loto-potential-hazardous.service';

export default defineComponent({
  name: 'LotoPotentialHazardousDetails',
  setup() {
    const dateFormat = useDateFormat();
    const lotoPotentialHazardousService = inject('lotoPotentialHazardousService', () => new LotoPotentialHazardousService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const lotoPotentialHazardous: Ref<ILotoPotentialHazardous> = ref({});

    const retrieveLotoPotentialHazardous = async lotoPotentialHazardousId => {
      try {
        const res = await lotoPotentialHazardousService().find(lotoPotentialHazardousId);
        lotoPotentialHazardous.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoPotentialHazardousId) {
      retrieveLotoPotentialHazardous(route.params.lotoPotentialHazardousId);
    }

    return {
      ...dateFormat,
      lotoPotentialHazardous,

      previousState,
      t$: useI18n().t,
    };
  },
});

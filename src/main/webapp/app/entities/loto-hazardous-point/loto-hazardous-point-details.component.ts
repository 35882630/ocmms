import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILotoHazardousPoint } from '@/shared/model/loto-hazardous-point.model';

import LotoHazardousPointService from './loto-hazardous-point.service';

export default defineComponent({
  name: 'LotoHazardousPointDetails',
  setup() {
    const dateFormat = useDateFormat();
    const lotoHazardousPointService = inject('lotoHazardousPointService', () => new LotoHazardousPointService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const lotoHazardousPoint: Ref<ILotoHazardousPoint> = ref({});

    const retrieveLotoHazardousPoint = async lotoHazardousPointId => {
      try {
        const res = await lotoHazardousPointService().find(lotoHazardousPointId);
        lotoHazardousPoint.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoHazardousPointId) {
      retrieveLotoHazardousPoint(route.params.lotoHazardousPointId);
    }

    return {
      ...dateFormat,
      lotoHazardousPoint,

      previousState,
      t$: useI18n().t,
    };
  },
});

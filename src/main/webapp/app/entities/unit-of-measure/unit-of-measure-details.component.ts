import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import UnitOfMeasureService from './unit-of-measure.service';

export default defineComponent({
  name: 'UnitOfMeasureDetails',
  setup() {
    const dateFormat = useDateFormat();
    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const unitOfMeasure: Ref<IUnitOfMeasure> = ref({});

    const retrieveUnitOfMeasure = async unitOfMeasureId => {
      try {
        const res = await unitOfMeasureService().find(unitOfMeasureId);
        unitOfMeasure.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.unitOfMeasureId) {
      retrieveUnitOfMeasure(route.params.unitOfMeasureId);
    }

    return {
      ...dateFormat,
      unitOfMeasure,

      previousState,
      t$: useI18n().t,
    };
  },
});

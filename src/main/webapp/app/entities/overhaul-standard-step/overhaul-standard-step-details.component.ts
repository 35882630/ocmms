import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IOverhaulStandardStep } from '@/shared/model/overhaul-standard-step.model';

import OverhaulStandardStepService from './overhaul-standard-step.service';

export default defineComponent({
  name: 'OverhaulStandardStepDetails',
  setup() {
    const dateFormat = useDateFormat();
    const overhaulStandardStepService = inject('overhaulStandardStepService', () => new OverhaulStandardStepService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const overhaulStandardStep: Ref<IOverhaulStandardStep> = ref({});

    const retrieveOverhaulStandardStep = async overhaulStandardStepId => {
      try {
        const res = await overhaulStandardStepService().find(overhaulStandardStepId);
        overhaulStandardStep.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.overhaulStandardStepId) {
      retrieveOverhaulStandardStep(route.params.overhaulStandardStepId);
    }

    return {
      ...dateFormat,
      overhaulStandardStep,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

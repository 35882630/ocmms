import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IInspectionStandard } from '@/shared/model/inspection-standard.model';

import InspectionStandardService from './inspection-standard.service';

export default defineComponent({
  name: 'InspectionStandardDetails',
  setup() {
    const dateFormat = useDateFormat();
    const inspectionStandardService = inject('inspectionStandardService', () => new InspectionStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const inspectionStandard: Ref<IInspectionStandard> = ref({});

    const retrieveInspectionStandard = async inspectionStandardId => {
      try {
        const res = await inspectionStandardService().find(inspectionStandardId);
        inspectionStandard.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.inspectionStandardId) {
      retrieveInspectionStandard(route.params.inspectionStandardId);
    }

    return {
      ...dateFormat,
      inspectionStandard,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type ISolarFaultDiagnosis } from '@/shared/model/solar-fault-diagnosis.model';

import SolarFaultDiagnosisService from './solar-fault-diagnosis.service';

export default defineComponent({
  name: 'SolarFaultDiagnosisDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarFaultDiagnosisService = inject('solarFaultDiagnosisService', () => new SolarFaultDiagnosisService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarFaultDiagnosis: Ref<ISolarFaultDiagnosis> = ref({});

    const retrieveSolarFaultDiagnosis = async solarFaultDiagnosisId => {
      try {
        const res = await solarFaultDiagnosisService().find(solarFaultDiagnosisId);
        solarFaultDiagnosis.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarFaultDiagnosisId) {
      retrieveSolarFaultDiagnosis(route.params.solarFaultDiagnosisId);
    }

    return {
      ...dateFormat,
      solarFaultDiagnosis,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

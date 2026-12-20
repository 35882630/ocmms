import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';

import ProcurementInformationService from './procurement-information.service';

export default defineComponent({
  name: 'ProcurementInformationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const procurementInformation: Ref<IProcurementInformation> = ref({});

    const retrieveProcurementInformation = async procurementInformationId => {
      try {
        const res = await procurementInformationService().find(procurementInformationId);
        procurementInformation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.procurementInformationId) {
      retrieveProcurementInformation(route.params.procurementInformationId);
    }

    return {
      ...dateFormat,
      procurementInformation,

      previousState,
      t$: useI18n().t,
    };
  },
});

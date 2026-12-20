import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILotoGeneralInformation } from '@/shared/model/loto-general-information.model';

import LotoGeneralInformationService from './loto-general-information.service';

export default defineComponent({
  name: 'LotoGeneralInformationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const lotoGeneralInformationService = inject('lotoGeneralInformationService', () => new LotoGeneralInformationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const lotoGeneralInformation: Ref<ILotoGeneralInformation> = ref({});

    const retrieveLotoGeneralInformation = async lotoGeneralInformationId => {
      try {
        const res = await lotoGeneralInformationService().find(lotoGeneralInformationId);
        lotoGeneralInformation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoGeneralInformationId) {
      retrieveLotoGeneralInformation(route.params.lotoGeneralInformationId);
    }

    return {
      ...dateFormat,
      lotoGeneralInformation,

      previousState,
      t$: useI18n().t,
    };
  },
});

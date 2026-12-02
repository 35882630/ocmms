import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILotoLabelInformation } from '@/shared/model/loto-label-information.model';

import LotoLabelInformationService from './loto-label-information.service';

export default defineComponent({
  name: 'LotoLabelInformationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const lotoLabelInformationService = inject('lotoLabelInformationService', () => new LotoLabelInformationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const lotoLabelInformation: Ref<ILotoLabelInformation> = ref({});

    const retrieveLotoLabelInformation = async lotoLabelInformationId => {
      try {
        const res = await lotoLabelInformationService().find(lotoLabelInformationId);
        lotoLabelInformation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoLabelInformationId) {
      retrieveLotoLabelInformation(route.params.lotoLabelInformationId);
    }

    return {
      ...dateFormat,
      lotoLabelInformation,

      previousState,
      t$: useI18n().t,
    };
  },
});

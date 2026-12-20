import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IElectricalWorkPermit } from '@/shared/model/electrical-work-permit.model';

import ElectricalWorkPermitService from './electrical-work-permit.service';

export default defineComponent({
  name: 'ElectricalWorkPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const electricalWorkPermitService = inject('electricalWorkPermitService', () => new ElectricalWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const electricalWorkPermit: Ref<IElectricalWorkPermit> = ref({});

    const retrieveElectricalWorkPermit = async electricalWorkPermitId => {
      try {
        const res = await electricalWorkPermitService().find(electricalWorkPermitId);
        electricalWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.electricalWorkPermitId) {
      retrieveElectricalWorkPermit(route.params.electricalWorkPermitId);
    }

    return {
      ...dateFormat,
      electricalWorkPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

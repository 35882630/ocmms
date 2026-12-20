import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IRadiationWorkPermit } from '@/shared/model/radiation-work-permit.model';

import RadiationWorkPermitService from './radiation-work-permit.service';

export default defineComponent({
  name: 'RadiationWorkPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const radiationWorkPermitService = inject('radiationWorkPermitService', () => new RadiationWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const radiationWorkPermit: Ref<IRadiationWorkPermit> = ref({});

    const retrieveRadiationWorkPermit = async radiationWorkPermitId => {
      try {
        const res = await radiationWorkPermitService().find(radiationWorkPermitId);
        radiationWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.radiationWorkPermitId) {
      retrieveRadiationWorkPermit(route.params.radiationWorkPermitId);
    }

    return {
      ...dateFormat,
      radiationWorkPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

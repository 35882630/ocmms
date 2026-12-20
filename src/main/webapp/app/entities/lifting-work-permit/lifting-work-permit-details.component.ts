import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILiftingWorkPermit } from '@/shared/model/lifting-work-permit.model';

import LiftingWorkPermitService from './lifting-work-permit.service';

export default defineComponent({
  name: 'LiftingWorkPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const liftingWorkPermitService = inject('liftingWorkPermitService', () => new LiftingWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const liftingWorkPermit: Ref<ILiftingWorkPermit> = ref({});

    const retrieveLiftingWorkPermit = async liftingWorkPermitId => {
      try {
        const res = await liftingWorkPermitService().find(liftingWorkPermitId);
        liftingWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.liftingWorkPermitId) {
      retrieveLiftingWorkPermit(route.params.liftingWorkPermitId);
    }

    return {
      ...dateFormat,
      liftingWorkPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

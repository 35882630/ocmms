import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IConfinedSpacePermit } from '@/shared/model/confined-space-permit.model';

import ConfinedSpacePermitService from './confined-space-permit.service';

export default defineComponent({
  name: 'ConfinedSpacePermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const confinedSpacePermitService = inject('confinedSpacePermitService', () => new ConfinedSpacePermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const confinedSpacePermit: Ref<IConfinedSpacePermit> = ref({});

    const retrieveConfinedSpacePermit = async confinedSpacePermitId => {
      try {
        const res = await confinedSpacePermitService().find(confinedSpacePermitId);
        confinedSpacePermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.confinedSpacePermitId) {
      retrieveConfinedSpacePermit(route.params.confinedSpacePermitId);
    }

    return {
      ...dateFormat,
      confinedSpacePermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

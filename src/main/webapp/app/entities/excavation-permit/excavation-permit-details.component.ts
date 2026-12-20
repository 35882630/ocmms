import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IExcavationPermit } from '@/shared/model/excavation-permit.model';

import ExcavationPermitService from './excavation-permit.service';

export default defineComponent({
  name: 'ExcavationPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const excavationPermitService = inject('excavationPermitService', () => new ExcavationPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const excavationPermit: Ref<IExcavationPermit> = ref({});

    const retrieveExcavationPermit = async excavationPermitId => {
      try {
        const res = await excavationPermitService().find(excavationPermitId);
        excavationPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.excavationPermitId) {
      retrieveExcavationPermit(route.params.excavationPermitId);
    }

    return {
      ...dateFormat,
      excavationPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

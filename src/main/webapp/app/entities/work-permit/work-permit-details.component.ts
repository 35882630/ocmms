import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import WorkPermitService from './work-permit.service';

export default defineComponent({
  name: 'WorkPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workPermitService = inject('workPermitService', () => new WorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workPermit: Ref<IWorkPermit> = ref({});

    const retrieveWorkPermit = async workPermitId => {
      try {
        const res = await workPermitService().find(workPermitId);
        workPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitId) {
      retrieveWorkPermit(route.params.workPermitId);
    }

    return {
      ...dateFormat,
      workPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

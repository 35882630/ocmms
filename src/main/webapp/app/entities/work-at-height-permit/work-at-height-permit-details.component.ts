import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type IWorkAtHeightPermit } from '@/shared/model/work-at-height-permit.model';

import WorkAtHeightPermitService from './work-at-height-permit.service';

export default defineComponent({
  name: 'WorkAtHeightPermitDetails',
  setup() {
    const workAtHeightPermitService = inject('workAtHeightPermitService', () => new WorkAtHeightPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workAtHeightPermit: Ref<IWorkAtHeightPermit> = ref({});

    const retrieveWorkAtHeightPermit = async workAtHeightPermitId => {
      try {
        const res = await workAtHeightPermitService().find(workAtHeightPermitId);
        workAtHeightPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workAtHeightPermitId) {
      retrieveWorkAtHeightPermit(route.params.workAtHeightPermitId);
    }

    return {
      workAtHeightPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkPermitPpe } from '@/shared/model/work-permit-ppe.model';

import WorkPermitPpeService from './work-permit-ppe.service';

export default defineComponent({
  name: 'WorkPermitPpeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workPermitPpeService = inject('workPermitPpeService', () => new WorkPermitPpeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workPermitPpe: Ref<IWorkPermitPpe> = ref({});

    const retrieveWorkPermitPpe = async workPermitPpeId => {
      try {
        const res = await workPermitPpeService().find(workPermitPpeId);
        workPermitPpe.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitPpeId) {
      retrieveWorkPermitPpe(route.params.workPermitPpeId);
    }

    return {
      ...dateFormat,
      workPermitPpe,

      previousState,
      t$: useI18n().t,
    };
  },
});

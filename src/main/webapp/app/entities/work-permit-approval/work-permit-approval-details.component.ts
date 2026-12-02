import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkPermitApproval } from '@/shared/model/work-permit-approval.model';

import WorkPermitApprovalService from './work-permit-approval.service';

export default defineComponent({
  name: 'WorkPermitApprovalDetails',
  setup() {
    const dateFormat = useDateFormat();
    const workPermitApprovalService = inject('workPermitApprovalService', () => new WorkPermitApprovalService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const workPermitApproval: Ref<IWorkPermitApproval> = ref({});

    const retrieveWorkPermitApproval = async workPermitApprovalId => {
      try {
        const res = await workPermitApprovalService().find(workPermitApprovalId);
        workPermitApproval.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitApprovalId) {
      retrieveWorkPermitApproval(route.params.workPermitApprovalId);
    }

    return {
      ...dateFormat,
      workPermitApproval,

      previousState,
      t$: useI18n().t,
    };
  },
});

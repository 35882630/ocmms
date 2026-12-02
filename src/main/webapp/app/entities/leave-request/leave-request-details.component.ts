import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILeaveRequest } from '@/shared/model/leave-request.model';

import LeaveRequestService from './leave-request.service';

export default defineComponent({
  name: 'LeaveRequestDetails',
  setup() {
    const dateFormat = useDateFormat();
    const leaveRequestService = inject('leaveRequestService', () => new LeaveRequestService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const leaveRequest: Ref<ILeaveRequest> = ref({});

    const retrieveLeaveRequest = async leaveRequestId => {
      try {
        const res = await leaveRequestService().find(leaveRequestId);
        leaveRequest.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.leaveRequestId) {
      retrieveLeaveRequest(route.params.leaveRequestId);
    }

    return {
      ...dateFormat,
      leaveRequest,

      previousState,
      t$: useI18n().t,
    };
  },
});

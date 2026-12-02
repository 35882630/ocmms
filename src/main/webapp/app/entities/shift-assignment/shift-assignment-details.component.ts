import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IShiftAssignment } from '@/shared/model/shift-assignment.model';

import ShiftAssignmentService from './shift-assignment.service';

export default defineComponent({
  name: 'ShiftAssignmentDetails',
  setup() {
    const dateFormat = useDateFormat();
    const shiftAssignmentService = inject('shiftAssignmentService', () => new ShiftAssignmentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const shiftAssignment: Ref<IShiftAssignment> = ref({});

    const retrieveShiftAssignment = async shiftAssignmentId => {
      try {
        const res = await shiftAssignmentService().find(shiftAssignmentId);
        shiftAssignment.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.shiftAssignmentId) {
      retrieveShiftAssignment(route.params.shiftAssignmentId);
    }

    return {
      ...dateFormat,
      shiftAssignment,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAttendanceRecord } from '@/shared/model/attendance-record.model';

import AttendanceRecordService from './attendance-record.service';

export default defineComponent({
  name: 'AttendanceRecordDetails',
  setup() {
    const dateFormat = useDateFormat();
    const attendanceRecordService = inject('attendanceRecordService', () => new AttendanceRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const attendanceRecord: Ref<IAttendanceRecord> = ref({});

    const retrieveAttendanceRecord = async attendanceRecordId => {
      try {
        const res = await attendanceRecordService().find(attendanceRecordId);
        attendanceRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.attendanceRecordId) {
      retrieveAttendanceRecord(route.params.attendanceRecordId);
    }

    return {
      ...dateFormat,
      attendanceRecord,

      previousState,
      t$: useI18n().t,
    };
  },
});

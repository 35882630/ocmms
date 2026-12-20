import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import LeaveRequestService from '@/entities/leave-request/leave-request.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import RfidReadRecordService from '@/entities/rfid-read-record/rfid-read-record.service';
import ShiftAssignmentService from '@/entities/shift-assignment/shift-assignment.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { AttendanceRecord, type IAttendanceRecord } from '@/shared/model/attendance-record.model';
import { AttendanceSource } from '@/shared/model/enumerations/attendance-source.model';
import { AttendanceStatus } from '@/shared/model/enumerations/attendance-status.model';
import { type ILeaveRequest } from '@/shared/model/leave-request.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IRfidReadRecord } from '@/shared/model/rfid-read-record.model';
import { type IShiftAssignment } from '@/shared/model/shift-assignment.model';

import AttendanceRecordService from './attendance-record.service';

export default defineComponent({
  name: 'AttendanceRecordUpdate',
  setup() {
    const attendanceRecordService = inject('attendanceRecordService', () => new AttendanceRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const attendanceRecord: Ref<IAttendanceRecord> = ref(new AttendanceRecord());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const shiftAssignmentService = inject('shiftAssignmentService', () => new ShiftAssignmentService());

    const shiftAssignments: Ref<IShiftAssignment[]> = ref([]);

    const leaveRequestService = inject('leaveRequestService', () => new LeaveRequestService());

    const leaveRequests: Ref<ILeaveRequest[]> = ref([]);

    const rfidReadRecordService = inject('rfidReadRecordService', () => new RfidReadRecordService());

    const rfidReadRecords: Ref<IRfidReadRecord[]> = ref([]);
    const attendanceStatusValues: Ref<string[]> = ref(Object.keys(AttendanceStatus));
    const attendanceSourceValues: Ref<string[]> = ref(Object.keys(AttendanceSource));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveAttendanceRecord = async attendanceRecordId => {
      try {
        const res = await attendanceRecordService().find(attendanceRecordId);
        res.checkInAt = new Date(res.checkInAt);
        res.checkOutAt = new Date(res.checkOutAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        attendanceRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.attendanceRecordId) {
      retrieveAttendanceRecord(route.params.attendanceRecordId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      shiftAssignmentService()
        .retrieve()
        .then(res => {
          shiftAssignments.value = res.data;
        });
      leaveRequestService()
        .retrieve()
        .then(res => {
          leaveRequests.value = res.data;
        });
      rfidReadRecordService()
        .retrieve()
        .then(res => {
          rfidReadRecords.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      recordCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      workDate: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      checkInAt: {},
      checkOutAt: {},
      breakMinutes: {},
      workedMinutes: {},
      overtimeMinutes: {},
      lateMinutes: {},
      earlyLeaveMinutes: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      source: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      correctionReason: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      member: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      shiftAssignment: {},
      leaveRequest: {},
      checkInRead: {},
      checkOutRead: {},
    };
    const v$ = useVuelidate(validationRules, attendanceRecord as any);
    v$.value.$validate();

    return {
      attendanceRecordService,
      alertService,
      attendanceRecord,
      previousState,
      attendanceStatusValues,
      attendanceSourceValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      shiftAssignments,
      leaveRequests,
      rfidReadRecords,
      v$,
      ...useDateFormat({ entityRef: attendanceRecord }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.attendanceRecord.id) {
        this.attendanceRecordService()
          .update(this.attendanceRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.attendanceRecord.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.attendanceRecordService()
          .create(this.attendanceRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.attendanceRecord.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

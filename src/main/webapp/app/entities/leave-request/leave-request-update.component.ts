import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { LeaveRequestStatus } from '@/shared/model/enumerations/leave-request-status.model';
import { LeaveType } from '@/shared/model/enumerations/leave-type.model';
import { type ILeaveRequest, LeaveRequest } from '@/shared/model/leave-request.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import LeaveRequestService from './leave-request.service';

export default defineComponent({
  name: 'LeaveRequestUpdate',
  setup() {
    const leaveRequestService = inject('leaveRequestService', () => new LeaveRequestService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const leaveRequest: Ref<ILeaveRequest> = ref(new LeaveRequest());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const leaveTypeValues: Ref<string[]> = ref(Object.keys(LeaveType));
    const leaveRequestStatusValues: Ref<string[]> = ref(Object.keys(LeaveRequestStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLeaveRequest = async leaveRequestId => {
      try {
        const res = await leaveRequestService().find(leaveRequestId);
        res.startDateTime = new Date(res.startDateTime);
        res.endDateTime = new Date(res.endDateTime);
        res.approveDateTime = new Date(res.approveDateTime);
        res.submittedAt = new Date(res.submittedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        leaveRequest.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.leaveRequestId) {
      retrieveLeaveRequest(route.params.leaveRequestId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      requestCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      leaveType: {},
      startDateTime: {},
      endDateTime: {},
      approveDateTime: {},
      requestDate: {},
      durationHours: {},
      description: {},
      attachments: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      submittedAt: {},
      decisionComment: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      requestor: {},
      approver: {},
    };
    const v$ = useVuelidate(validationRules, leaveRequest as any);
    v$.value.$validate();

    return {
      leaveRequestService,
      alertService,
      leaveRequest,
      previousState,
      leaveTypeValues,
      leaveRequestStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: leaveRequest }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.leaveRequest.id) {
        this.leaveRequestService()
          .update(this.leaveRequest)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.leaveRequest.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.leaveRequestService()
          .create(this.leaveRequest)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.leaveRequest.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

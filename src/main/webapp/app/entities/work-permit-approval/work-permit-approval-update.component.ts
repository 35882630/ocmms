import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { PermitApprovalStage } from '@/shared/model/enumerations/permit-approval-stage.model';
import { PermitApprovalStatus } from '@/shared/model/enumerations/permit-approval-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermitApproval, WorkPermitApproval } from '@/shared/model/work-permit-approval.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import WorkPermitApprovalService from './work-permit-approval.service';

export default defineComponent({
  name: 'WorkPermitApprovalUpdate',
  setup() {
    const workPermitApprovalService = inject('workPermitApprovalService', () => new WorkPermitApprovalService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workPermitApproval: Ref<IWorkPermitApproval> = ref(new WorkPermitApproval());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const permitApprovalStageValues: Ref<string[]> = ref(Object.keys(PermitApprovalStage));
    const permitApprovalStatusValues: Ref<string[]> = ref(Object.keys(PermitApprovalStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkPermitApproval = async workPermitApprovalId => {
      try {
        const res = await workPermitApprovalService().find(workPermitApprovalId);
        res.assignedAt = new Date(res.assignedAt);
        res.decidedAt = new Date(res.decidedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workPermitApproval.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitApprovalId) {
      retrieveWorkPermitApproval(route.params.workPermitApprovalId);
    }

    const initRelationships = () => {
      workPermitService()
        .retrieve()
        .then(res => {
          workPermits.value = res.data;
        });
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
      stepNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      stage: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      comment: {},
      assignedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      decidedAt: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workPermit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      reviewer: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      actionBy: {},
    };
    const v$ = useVuelidate(validationRules, workPermitApproval as any);
    v$.value.$validate();

    return {
      workPermitApprovalService,
      alertService,
      workPermitApproval,
      previousState,
      permitApprovalStageValues,
      permitApprovalStatusValues,
      isSaving,
      currentLanguage,
      workPermits,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: workPermitApproval }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workPermitApproval.id) {
        this.workPermitApprovalService()
          .update(this.workPermitApproval)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workPermitApproval.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workPermitApprovalService()
          .create(this.workPermitApproval)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workPermitApproval.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

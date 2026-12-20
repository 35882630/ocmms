import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { CompensationType } from '@/shared/model/enumerations/compensation-type.model';
import { OvertimeRate } from '@/shared/model/enumerations/overtime-rate.model';
import { OvertimeRequestStatus } from '@/shared/model/enumerations/overtime-request-status.model';
import { OvertimeType } from '@/shared/model/enumerations/overtime-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOvertimeRegister, OvertimeRegister } from '@/shared/model/overtime-register.model';

import OvertimeRegisterService from './overtime-register.service';

export default defineComponent({
  name: 'OvertimeRegisterUpdate',
  setup() {
    const overtimeRegisterService = inject('overtimeRegisterService', () => new OvertimeRegisterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const overtimeRegister: Ref<IOvertimeRegister> = ref(new OvertimeRegister());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const overtimeRateValues: Ref<string[]> = ref(Object.keys(OvertimeRate));
    const overtimeTypeValues: Ref<string[]> = ref(Object.keys(OvertimeType));
    const compensationTypeValues: Ref<string[]> = ref(Object.keys(CompensationType));
    const overtimeRequestStatusValues: Ref<string[]> = ref(Object.keys(OvertimeRequestStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOvertimeRegister = async overtimeRegisterId => {
      try {
        const res = await overtimeRegisterService().find(overtimeRegisterId);
        res.startDateTime = new Date(res.startDateTime);
        res.endDateTime = new Date(res.endDateTime);
        res.submittedAt = new Date(res.submittedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        overtimeRegister.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.overtimeRegisterId) {
      retrieveOvertimeRegister(route.params.overtimeRegisterId);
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
      startDateTime: {},
      endDateTime: {},
      description: {},
      overtimeHours: {},
      approvedHours: {},
      confirmedHours: {},
      payroll: {},
      overtimeType: {},
      compensationType: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      submittedAt: {},
      requestDate: {},
      requestApproveDate: {},
      confirmApproveDate: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      requester: {},
      approvedBy: {},
      confirmedBy: {},
    };
    const v$ = useVuelidate(validationRules, overtimeRegister as any);
    v$.value.$validate();

    return {
      overtimeRegisterService,
      alertService,
      overtimeRegister,
      previousState,
      overtimeRateValues,
      overtimeTypeValues,
      compensationTypeValues,
      overtimeRequestStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: overtimeRegister }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.overtimeRegister.id) {
        this.overtimeRegisterService()
          .update(this.overtimeRegister)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.overtimeRegister.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.overtimeRegisterService()
          .create(this.overtimeRegister)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.overtimeRegister.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

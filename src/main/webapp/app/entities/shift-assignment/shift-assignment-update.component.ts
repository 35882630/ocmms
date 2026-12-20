import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProductionShiftScheduleService from '@/entities/production-shift-schedule/production-shift-schedule.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ShiftAssignmentStatus } from '@/shared/model/enumerations/shift-assignment-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';
import { type IShiftAssignment, ShiftAssignment } from '@/shared/model/shift-assignment.model';

import ShiftAssignmentService from './shift-assignment.service';

export default defineComponent({
  name: 'ShiftAssignmentUpdate',
  setup() {
    const shiftAssignmentService = inject('shiftAssignmentService', () => new ShiftAssignmentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const shiftAssignment: Ref<IShiftAssignment> = ref(new ShiftAssignment());

    const productionShiftScheduleService = inject('productionShiftScheduleService', () => new ProductionShiftScheduleService());

    const productionShiftSchedules: Ref<IProductionShiftSchedule[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const shiftAssignmentStatusValues: Ref<string[]> = ref(Object.keys(ShiftAssignmentStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveShiftAssignment = async shiftAssignmentId => {
      try {
        const res = await shiftAssignmentService().find(shiftAssignmentId);
        res.assignedAt = new Date(res.assignedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        shiftAssignment.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.shiftAssignmentId) {
      retrieveShiftAssignment(route.params.shiftAssignmentId);
    }

    const initRelationships = () => {
      productionShiftScheduleService()
        .retrieve()
        .then(res => {
          productionShiftSchedules.value = res.data;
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
      assignmentCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      assignmentRole: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      assignedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      schedule: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      member: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, shiftAssignment as any);
    v$.value.$validate();

    return {
      shiftAssignmentService,
      alertService,
      shiftAssignment,
      previousState,
      shiftAssignmentStatusValues,
      isSaving,
      currentLanguage,
      productionShiftSchedules,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: shiftAssignment }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.shiftAssignment.id) {
        this.shiftAssignmentService()
          .update(this.shiftAssignment)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.shiftAssignment.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.shiftAssignmentService()
          .create(this.shiftAssignment)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.shiftAssignment.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

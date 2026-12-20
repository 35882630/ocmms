import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import PlantSectionService from '@/entities/plant-section/plant-section.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { WorkHourPeriodType } from '@/shared/model/enumerations/work-hour-period-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IWorkHourSummary, WorkHourSummary } from '@/shared/model/work-hour-summary.model';

import WorkHourSummaryService from './work-hour-summary.service';

export default defineComponent({
  name: 'WorkHourSummaryUpdate',
  setup() {
    const workHourSummaryService = inject('workHourSummaryService', () => new WorkHourSummaryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workHourSummary: Ref<IWorkHourSummary> = ref(new WorkHourSummary());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);
    const workHourPeriodTypeValues: Ref<string[]> = ref(Object.keys(WorkHourPeriodType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkHourSummary = async workHourSummaryId => {
      try {
        const res = await workHourSummaryService().find(workHourSummaryId);
        res.calculatedAt = new Date(res.calculatedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workHourSummary.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workHourSummaryId) {
      retrieveWorkHourSummary(route.params.workHourSummaryId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      plantSectionService()
        .retrieve()
        .then(res => {
          plantSections.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      periodType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      scheduledHours: {},
      actualHours: {},
      regularHours: {},
      overtimeHours: {},
      approvedOvertimeHours: {},
      leaveHours: {},
      absenceHours: {},
      lateCount: {},
      calculatedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      member: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plantSection: {},
    };
    const v$ = useVuelidate(validationRules, workHourSummary as any);
    v$.value.$validate();

    return {
      workHourSummaryService,
      alertService,
      workHourSummary,
      previousState,
      workHourPeriodTypeValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      plantSections,
      v$,
      ...useDateFormat({ entityRef: workHourSummary }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workHourSummary.id) {
        this.workHourSummaryService()
          .update(this.workHourSummary)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workHourSummary.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workHourSummaryService()
          .create(this.workHourSummary)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workHourSummary.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

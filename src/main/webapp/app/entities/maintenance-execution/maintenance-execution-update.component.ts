import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import EquipmentMaintenancePlanService from '@/entities/equipment-maintenance-plan/equipment-maintenance-plan.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { MaintenanceExecutionStatus } from '@/shared/model/enumerations/maintenance-execution-status.model';
import { MaintenanceResultStatus } from '@/shared/model/enumerations/maintenance-result-status.model';
import { type IEquipmentMaintenancePlan } from '@/shared/model/equipment-maintenance-plan.model';
import { type IMaintenanceExecution, MaintenanceExecution } from '@/shared/model/maintenance-execution.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import MaintenanceExecutionService from './maintenance-execution.service';

export default defineComponent({
  name: 'MaintenanceExecutionUpdate',
  setup() {
    const maintenanceExecutionService = inject('maintenanceExecutionService', () => new MaintenanceExecutionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceExecution: Ref<IMaintenanceExecution> = ref(new MaintenanceExecution());

    const equipmentMaintenancePlanService = inject('equipmentMaintenancePlanService', () => new EquipmentMaintenancePlanService());

    const equipmentMaintenancePlans: Ref<IEquipmentMaintenancePlan[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const maintenanceExecutionStatusValues: Ref<string[]> = ref(Object.keys(MaintenanceExecutionStatus));
    const maintenanceResultStatusValues: Ref<string[]> = ref(Object.keys(MaintenanceResultStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaintenanceExecution = async maintenanceExecutionId => {
      try {
        const res = await maintenanceExecutionService().find(maintenanceExecutionId);
        res.actualStart = new Date(res.actualStart);
        res.actualFinish = new Date(res.actualFinish);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        maintenanceExecution.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceExecutionId) {
      retrieveMaintenanceExecution(route.params.maintenanceExecutionId);
    }

    const initRelationships = () => {
      equipmentMaintenancePlanService()
        .retrieve()
        .then(res => {
          equipmentMaintenancePlans.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      executionCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      result: {},
      actualStart: {},
      actualFinish: {},
      findings: {},
      workPerformed: {},
      downtimeMinutes: {},
      laborHours: {},
      totalCost: {},
      followUpRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      followUpDescription: {},
      signoffNotes: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      plan: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      executedBy: {},
    };
    const v$ = useVuelidate(validationRules, maintenanceExecution as any);
    v$.value.$validate();

    return {
      maintenanceExecutionService,
      alertService,
      maintenanceExecution,
      previousState,
      maintenanceExecutionStatusValues,
      maintenanceResultStatusValues,
      isSaving,
      currentLanguage,
      equipmentMaintenancePlans,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: maintenanceExecution }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.maintenanceExecution.id) {
        this.maintenanceExecutionService()
          .update(this.maintenanceExecution)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.maintenanceExecution.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.maintenanceExecutionService()
          .create(this.maintenanceExecution)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.maintenanceExecution.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

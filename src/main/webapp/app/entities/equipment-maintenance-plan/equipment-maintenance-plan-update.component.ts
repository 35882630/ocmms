import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import EquipmentService from '@/entities/equipment/equipment.service';
import InspectionStandardService from '@/entities/inspection-standard/inspection-standard.service';
import MaintenanceConditionRuleService from '@/entities/maintenance-condition-rule/maintenance-condition-rule.service';
import MaintenanceStandardService from '@/entities/maintenance-standard/maintenance-standard.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import OverhaulStandardService from '@/entities/overhaul-standard/overhaul-standard.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { EquipmentMaintenanceType } from '@/shared/model/enumerations/equipment-maintenance-type.model';
import { MaintenanceIntervalUnit } from '@/shared/model/enumerations/maintenance-interval-unit.model';
import { MaintenancePlanStatus } from '@/shared/model/enumerations/maintenance-plan-status.model';
import { MaintenanceTriggerSource } from '@/shared/model/enumerations/maintenance-trigger-source.model';
import { type IEquipmentMaintenancePlan, EquipmentMaintenancePlan } from '@/shared/model/equipment-maintenance-plan.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IInspectionStandard } from '@/shared/model/inspection-standard.model';
import { type IMaintenanceConditionRule } from '@/shared/model/maintenance-condition-rule.model';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOverhaulStandard } from '@/shared/model/overhaul-standard.model';

import EquipmentMaintenancePlanService from './equipment-maintenance-plan.service';
import { ProjectPriority } from '@/shared/model/enumerations/project-priority.model';

export default defineComponent({
  name: 'EquipmentMaintenancePlanUpdate',
  setup() {
    const equipmentMaintenancePlanService = inject('equipmentMaintenancePlanService', () => new EquipmentMaintenancePlanService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const equipmentMaintenancePlan: Ref<IEquipmentMaintenancePlan> = ref(new EquipmentMaintenancePlan());

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const inspectionStandardService = inject('inspectionStandardService', () => new InspectionStandardService());

    const inspectionStandards: Ref<IInspectionStandard[]> = ref([]);

    const maintenanceStandardService = inject('maintenanceStandardService', () => new MaintenanceStandardService());

    const maintenanceStandards: Ref<IMaintenanceStandard[]> = ref([]);

    const maintenanceConditionRuleService = inject('maintenanceConditionRuleService', () => new MaintenanceConditionRuleService());

    const maintenanceConditionRules: Ref<IMaintenanceConditionRule[]> = ref([]);

    const overhaulStandardService = inject('overhaulStandardService', () => new OverhaulStandardService());

    const overhaulStandards: Ref<IOverhaulStandard[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const equipmentMaintenanceTypeValues: Ref<string[]> = ref(Object.keys(EquipmentMaintenanceType));
    const maintenancePlanStatusValues: Ref<string[]> = ref(Object.keys(MaintenancePlanStatus));
    const maintenanceTriggerSourceValues: Ref<string[]> = ref(Object.keys(MaintenanceTriggerSource));
    const projectPriorityValues: Ref<string[]> = ref(Object.keys(ProjectPriority));
    const maintenanceIntervalUnitValues: Ref<string[]> = ref(Object.keys(MaintenanceIntervalUnit));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEquipmentMaintenancePlan = async equipmentMaintenancePlanId => {
      try {
        const res = await equipmentMaintenancePlanService().find(equipmentMaintenancePlanId);
        res.plannedStart = new Date(res.plannedStart);
        res.plannedFinish = new Date(res.plannedFinish);
        res.triggeredAt = new Date(res.triggeredAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        equipmentMaintenancePlan.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentMaintenancePlanId) {
      retrieveEquipmentMaintenancePlan(route.params.equipmentMaintenancePlanId);
    }

    const initRelationships = () => {
      equipmentService()
        .retrieve()
        .then(res => {
          equipments.value = res.data;
        });
      inspectionStandardService()
        .retrieve()
        .then(res => {
          inspectionStandards.value = res.data;
        });
      maintenanceStandardService()
        .retrieve()
        .then(res => {
          maintenanceStandards.value = res.data;
        });
      maintenanceConditionRuleService()
        .retrieve()
        .then(res => {
          maintenanceConditionRules.value = res.data;
        });
      overhaulStandardService()
        .retrieve()
        .then(res => {
          overhaulStandards.value = res.data;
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
      planCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      title: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      planType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      triggerSource: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      priority: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedFinish: {},
      triggeredAt: {},
      triggerDescription: {},
      triggerValue: {},
      estimatedDurationHours: {},
      recurrenceValue: {},
      recurrenceUnit: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      equipment: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      inspectionStandard: {},
      maintenanceStandard: {},
      conditionRule: {},
      overhaulStandard: {},
      assignedTo: {},
    };
    const v$ = useVuelidate(validationRules, equipmentMaintenancePlan as any);
    v$.value.$validate();

    return {
      equipmentMaintenancePlanService,
      alertService,
      equipmentMaintenancePlan,
      previousState,
      equipmentMaintenanceTypeValues,
      maintenancePlanStatusValues,
      maintenanceTriggerSourceValues,
      projectPriorityValues,
      maintenanceIntervalUnitValues,
      isSaving,
      currentLanguage,
      equipments,
      inspectionStandards,
      maintenanceStandards,
      maintenanceConditionRules,
      overhaulStandards,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: equipmentMaintenancePlan }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.equipmentMaintenancePlan.id) {
        this.equipmentMaintenancePlanService()
          .update(this.equipmentMaintenancePlan)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.equipmentMaintenancePlan.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.equipmentMaintenancePlanService()
          .create(this.equipmentMaintenancePlan)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.equipmentMaintenancePlan.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

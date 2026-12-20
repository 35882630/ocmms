import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import PlantLocationService from '@/entities/plant-location/plant-location.service';
import { type IPlantLocation } from '@/shared/model/plant-location.model';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import ProcurementInformationService from '@/entities/procurement-information/procurement-information.service';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import EhssCriticalTypeService from '@/entities/ehss-critical-type/ehss-critical-type.service';
import EquipmentCategoryService from '@/entities/equipment-category/equipment-category.service';
import { type IEhssCriticalType } from '@/shared/model/ehss-critical-type.model';
import { type IRegulatoryType } from '@/shared/model/regulatory-type.model';
import EquipmentStatusService from '@/entities/equipment-status/equipment-status.service';
import EquipmentTypeService from '@/entities/equipment-type/equipment-type.service';
import { type IEquipmentStatus } from '@/shared/model/equipment-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import FixedAssetService from '@/entities/fixed-asset/fixed-asset.service';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';
import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import OrganizationService from '@/entities/organization/organization.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import PlantSectionService from '@/entities/plant-section/plant-section.service';
import RegulatoryTypeService from '@/entities/regulatory-type/regulatory-type.service';
import WorkTaskService from '@/entities/work-task/work-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IEquipmentCategory } from '@/shared/model/equipment-category.model';
import { type IEquipmentType } from '@/shared/model/equipment-type.model';
import { Equipment, type IEquipment } from '@/shared/model/equipment.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IWorkTask } from '@/shared/model/work-task.model';

import EquipmentService from './equipment.service';

export default defineComponent({
  name: 'EquipmentUpdate',
  setup() {
    const equipmentService = inject('equipmentService', () => new EquipmentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const equipment: Ref<IEquipment> = ref(new Equipment());

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const equipmentCategoryService = inject('equipmentCategoryService', () => new EquipmentCategoryService());

    const equipmentCategories: Ref<IEquipmentCategory[]> = ref([]);

    const equipmentTypeService = inject('equipmentTypeService', () => new EquipmentTypeService());

    const equipmentTypes: Ref<IEquipmentType[]> = ref([]);

    const plantLocationService = inject('plantLocationService', () => new PlantLocationService());

    const plantLocations: Ref<IPlantLocation[]> = ref([]);

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());

    const procurementInformations: Ref<IProcurementInformation[]> = ref([]);

    const ehssCriticalTypeService = inject('ehssCriticalTypeService', () => new EhssCriticalTypeService());

    const ehssCriticalTypes: Ref<IEhssCriticalType[]> = ref([]);

    const regulatoryTypeService = inject('regulatoryTypeService', () => new RegulatoryTypeService());

    const regulatoryTypes: Ref<IRegulatoryType[]> = ref([]);

    const equipmentStatusService = inject('equipmentStatusService', () => new EquipmentStatusService());

    const equipmentStatuses: Ref<IEquipmentStatus[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const fixedAssetService = inject('fixedAssetService', () => new FixedAssetService());

    const fixedAssets: Ref<IFixedAsset[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const workTaskService = inject('workTaskService', () => new WorkTaskService());

    const workTasks: Ref<IWorkTask[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEquipment = async equipmentId => {
      try {
        const res = await equipmentService().find(equipmentId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        equipment.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentId) {
      retrieveEquipment(route.params.equipmentId);
    }

    const initRelationships = () => {
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
      plantSectionService()
        .retrieve()
        .then(res => {
          plantSections.value = res.data;
        });
      equipmentCategoryService()
        .retrieve()
        .then(res => {
          equipmentCategories.value = res.data;
        });
      equipmentTypeService()
        .retrieve()
        .then(res => {
          equipmentTypes.value = res.data;
        });
      plantLocationService()
        .retrieve()
        .then(res => {
          plantLocations.value = res.data;
        });
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      procurementInformationService()
        .retrieve()
        .then(res => {
          procurementInformations.value = res.data;
        });
      ehssCriticalTypeService()
        .retrieve()
        .then(res => {
          ehssCriticalTypes.value = res.data;
        });
      regulatoryTypeService()
        .retrieve()
        .then(res => {
          regulatoryTypes.value = res.data;
        });
      equipmentStatusService()
        .retrieve()
        .then(res => {
          equipmentStatuses.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      fixedAssetService()
        .retrieve()
        .then(res => {
          fixedAssets.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
        });
      workTaskService()
        .retrieve()
        .then(res => {
          workTasks.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      tag: {},
      description: {},
      modelNumber: {},
      serialNumber: {},
      memo: {},
      manufactureDate: {},
      dimension: {},
      grossWeight: {},
      onServiceDate: {},
      ehssCritical: {},
      regulatory: {},
      warrantyStartDate: {},
      warrantyEndDate: {},
      disposedDate: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      manufacturer: {},
      plantSection: {},
      equipmentCategory: {},
      equipmentType: {},
      plantLocation: {},
      weightUom: {},
      procurementInformation: {},
      ehssCriticalType: {},
      regulatoryType: {},
      equipmentStatus: {},
      owner: {},
      fixedAsset: {},
      materialInventory: {},
      workTasks: {},
    };
    const v$ = useVuelidate(validationRules, equipment as any);
    v$.value.$validate();

    return {
      equipmentService,
      alertService,
      equipment,
      previousState,
      isSaving,
      currentLanguage,
      organizations,
      plantSections,
      equipmentCategories,
      equipmentTypes,
      plantLocations,
      unitOfMeasures,
      procurementInformations,
      ehssCriticalTypes,
      regulatoryTypes,
      equipmentStatuses,
      organizationMembers,
      fixedAssets,
      materialInventories,
      workTasks,
      v$,
      ...useDateFormat({ entityRef: equipment }),
      t$,
    };
  },
  created(): void {
    this.equipment.workTasks = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.equipment.id) {
        this.equipmentService()
          .update(this.equipment)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.equipment.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.equipmentService()
          .create(this.equipment)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.equipment.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },

    getSelected(selectedVals, option, pkField = 'id'): any {
      if (selectedVals) {
        return selectedVals.find(value => option[pkField] === value[pkField]) ?? option;
      }
      return option;
    },
  },
});

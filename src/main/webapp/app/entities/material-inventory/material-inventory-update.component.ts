import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import AbcIndicatorService from '@/entities/abc-indicator/abc-indicator.service';
import InstockTypeService from '@/entities/instock-type/instock-type.service';
import MaterialCategoryService from '@/entities/material-category/material-category.service';
import MaterialDisciplineService from '@/entities/material-discipline/material-discipline.service';
import MaterialTypeService from '@/entities/material-type/material-type.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import UnspscCodeService from '@/entities/unspsc-code/unspsc-code.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';
import { type IMaterialDiscipline } from '@/shared/model/material-discipline.model';
import { type IMaterialType } from '@/shared/model/material-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IMaterialCategory } from '@/shared/model/material-category.model';
import { type IInstockType } from '@/shared/model/instock-type.model';
import { type IUnspscCode } from '@/shared/model/unspsc-code.model';
import { type IMaterialInventory, MaterialInventory } from '@/shared/model/material-inventory.model';

import MaterialInventoryService from './material-inventory.service';
import { MaterialStatus } from '@/shared/model/enumerations/material-status.model';

export default defineComponent({
  name: 'MaterialInventoryUpdate',
  setup() {
    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialInventory: Ref<IMaterialInventory> = ref(new MaterialInventory());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const abcIndicatorService = inject('abcIndicatorService', () => new AbcIndicatorService());

    const abcIndicators: Ref<IAbcIndicator[]> = ref([]);

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const materialTypeService = inject('materialTypeService', () => new MaterialTypeService());

    const materialTypes: Ref<IMaterialType[]> = ref([]);

    const materialDisciplineService = inject('materialDisciplineService', () => new MaterialDisciplineService());

    const materialDisciplines: Ref<IMaterialDiscipline[]> = ref([]);

    const materialCategoryService = inject('materialCategoryService', () => new MaterialCategoryService());

    const materialCategories: Ref<IMaterialCategory[]> = ref([]);

    const instockTypeService = inject('instockTypeService', () => new InstockTypeService());

    const instockTypes: Ref<IInstockType[]> = ref([]);

    const unspscCodeService = inject('unspscCodeService', () => new UnspscCodeService());

    const unspscCodes: Ref<IUnspscCode[]> = ref([]);
    const materialStatusValues: Ref<string[]> = ref(Object.keys(MaterialStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialInventory = async materialInventoryId => {
      try {
        const res = await materialInventoryService().find(materialInventoryId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialInventory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInventoryId) {
      retrieveMaterialInventory(route.params.materialInventoryId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      abcIndicatorService()
        .retrieve()
        .then(res => {
          abcIndicators.value = res.data;
        });
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      materialTypeService()
        .retrieve()
        .then(res => {
          materialTypes.value = res.data;
        });
      materialDisciplineService()
        .retrieve()
        .then(res => {
          materialDisciplines.value = res.data;
        });
      materialCategoryService()
        .retrieve()
        .then(res => {
          materialCategories.value = res.data;
        });
      instockTypeService()
        .retrieve()
        .then(res => {
          instockTypes.value = res.data;
        });
      unspscCodeService()
        .retrieve()
        .then(res => {
          unspscCodes.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      availableStock: {},
      reorderStock: {},
      shelfLifeDay: {},
      useLife: {},
      code: {},
      name: {},
      criticalPart: {},
      shortDescription: {},
      longDescription: {},
      hazardousMaterial: {},
      instockRequirement: {},
      safetyStock: {},
      materialStatus: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      owner: {},
      abcIndicator: {},
      unitOfMeasure: {},
      materialType: {},
      materialDiscipline: {},
      materialCategory: {},
      instockType: {},
      unspscCode: {},
      materialInstocks: {},
    };
    const v$ = useVuelidate(validationRules, materialInventory as any);
    v$.value.$validate();

    return {
      materialInventoryService,
      alertService,
      materialInventory,
      previousState,
      materialStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      abcIndicators,
      unitOfMeasures,
      materialTypes,
      materialDisciplines,
      materialCategories,
      instockTypes,
      unspscCodes,
      v$,
      ...useDateFormat({ entityRef: materialInventory }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialInventory.id) {
        this.materialInventoryService()
          .update(this.materialInventory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialInventory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialInventoryService()
          .create(this.materialInventory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialInventory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

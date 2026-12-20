import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import MaterialInventoryCountService from '@/entities/material-inventory-count/material-inventory-count.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { FixedAssetInventoryMethod } from '@/shared/model/enumerations/fixed-asset-inventory-method.model';
import { FixedAssetInventoryResult } from '@/shared/model/enumerations/fixed-asset-inventory-result.model';
import { FixedAssetObservedCondition } from '@/shared/model/enumerations/fixed-asset-observed-condition.model';
import { type IMaterialInventoryCountItem, MaterialInventoryCountItem } from '@/shared/model/material-inventory-count-item.model';
import { type IMaterialInventoryCount } from '@/shared/model/material-inventory-count.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import MaterialInventoryCountItemService from './material-inventory-count-item.service';

export default defineComponent({
  name: 'MaterialInventoryCountItemUpdate',
  setup() {
    const materialInventoryCountItemService = inject('materialInventoryCountItemService', () => new MaterialInventoryCountItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialInventoryCountItem: Ref<IMaterialInventoryCountItem> = ref(new MaterialInventoryCountItem());

    const materialInventoryCountService = inject('materialInventoryCountService', () => new MaterialInventoryCountService());

    const materialInventoryCounts: Ref<IMaterialInventoryCount[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const fixedAssetInventoryResultValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryResult));
    const fixedAssetInventoryMethodValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryMethod));
    const fixedAssetObservedConditionValues: Ref<string[]> = ref(Object.keys(FixedAssetObservedCondition));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialInventoryCountItem = async materialInventoryCountItemId => {
      try {
        const res = await materialInventoryCountItemService().find(materialInventoryCountItemId);
        res.countedAt = new Date(res.countedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialInventoryCountItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInventoryCountItemId) {
      retrieveMaterialInventoryCountItem(route.params.materialInventoryCountItemId);
    }

    const initRelationships = () => {
      materialInventoryCountService()
        .retrieve()
        .then(res => {
          materialInventoryCounts.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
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
      lineNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      resultStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      inventoryMethod: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      expectedDepartment: {},
      actualDepartment: {},
      expectedLocation: {},
      actualLocation: {},
      expectedRoom: {},
      actualRoom: {},
      expectedCustodian: {},
      actualCustodian: {},
      expectedMaterialStatus: {},
      observedMaterialCode: {},
      observedDescription: {},
      observedSerialNumber: {},
      observedCondition: {},
      locationMatches: {},
      custodianMatches: {},
      conditionMatches: {},
      tagVerified: {},
      countedAt: {},
      notes: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      materialInventoryCount: {},
      materialInventory: {},
      countedBy: {},
      confirmedBy: {},
    };
    const v$ = useVuelidate(validationRules, materialInventoryCountItem as any);
    v$.value.$validate();

    return {
      materialInventoryCountItemService,
      alertService,
      materialInventoryCountItem,
      previousState,
      fixedAssetInventoryResultValues,
      fixedAssetInventoryMethodValues,
      fixedAssetObservedConditionValues,
      isSaving,
      currentLanguage,
      materialInventoryCounts,
      materialInventories,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: materialInventoryCountItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialInventoryCountItem.id) {
        this.materialInventoryCountItemService()
          .update(this.materialInventoryCountItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialInventoryCountItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialInventoryCountItemService()
          .create(this.materialInventoryCountItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialInventoryCountItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

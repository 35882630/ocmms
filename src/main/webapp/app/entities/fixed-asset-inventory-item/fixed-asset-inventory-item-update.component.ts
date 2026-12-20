import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import FixedAssetService from '@/entities/fixed-asset/fixed-asset.service';
import FixedAssetInventoryService from '@/entities/fixed-asset-inventory/fixed-asset-inventory.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import RfidTagService from '@/entities/rfid-tag/rfid-tag.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { FixedAssetInventoryMethod } from '@/shared/model/enumerations/fixed-asset-inventory-method.model';
import { FixedAssetInventoryResult } from '@/shared/model/enumerations/fixed-asset-inventory-result.model';
import { FixedAssetObservedCondition } from '@/shared/model/enumerations/fixed-asset-observed-condition.model';
import { FixedAssetInventoryItem, type IFixedAssetInventoryItem } from '@/shared/model/fixed-asset-inventory-item.model';
import { type IFixedAssetInventory } from '@/shared/model/fixed-asset-inventory.model';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IRfidTag } from '@/shared/model/rfid-tag.model';

import FixedAssetInventoryItemService from './fixed-asset-inventory-item.service';

export default defineComponent({
  name: 'FixedAssetInventoryItemUpdate',
  setup() {
    const fixedAssetInventoryItemService = inject('fixedAssetInventoryItemService', () => new FixedAssetInventoryItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const fixedAssetInventoryItem: Ref<IFixedAssetInventoryItem> = ref(new FixedAssetInventoryItem());

    const fixedAssetInventoryService = inject('fixedAssetInventoryService', () => new FixedAssetInventoryService());

    const fixedAssetInventories: Ref<IFixedAssetInventory[]> = ref([]);

    const fixedAssetService = inject('fixedAssetService', () => new FixedAssetService());

    const fixedAssets: Ref<IFixedAsset[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const rfidTagService = inject('rfidTagService', () => new RfidTagService());

    const rfidTags: Ref<IRfidTag[]> = ref([]);
    const fixedAssetInventoryResultValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryResult));
    const fixedAssetInventoryMethodValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryMethod));
    const fixedAssetObservedConditionValues: Ref<string[]> = ref(Object.keys(FixedAssetObservedCondition));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveFixedAssetInventoryItem = async fixedAssetInventoryItemId => {
      try {
        const res = await fixedAssetInventoryItemService().find(fixedAssetInventoryItemId);
        res.countedAt = new Date(res.countedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        fixedAssetInventoryItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.fixedAssetInventoryItemId) {
      retrieveFixedAssetInventoryItem(route.params.fixedAssetInventoryItemId);
    }

    const initRelationships = () => {
      fixedAssetInventoryService()
        .retrieve()
        .then(res => {
          fixedAssetInventories.value = res.data;
        });
      fixedAssetService()
        .retrieve()
        .then(res => {
          fixedAssets.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      rfidTagService()
        .retrieve()
        .then(res => {
          rfidTags.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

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
      expectedAssetStatus: {},
      observedAssetCode: {},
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
      inventory: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      fixedAsset: {},
      countedBy: {},
      rfidTag: {},
    };
    const v$ = useVuelidate(validationRules, fixedAssetInventoryItem as any);
    v$.value.$validate();

    return {
      fixedAssetInventoryItemService,
      alertService,
      fixedAssetInventoryItem,
      previousState,
      fixedAssetInventoryResultValues,
      fixedAssetInventoryMethodValues,
      fixedAssetObservedConditionValues,
      isSaving,
      currentLanguage,
      fixedAssetInventories,
      fixedAssets,
      organizationMembers,
      rfidTags,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: fixedAssetInventoryItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.fixedAssetInventoryItem.id) {
        this.fixedAssetInventoryItemService()
          .update(this.fixedAssetInventoryItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.fixedAssetInventoryItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.fixedAssetInventoryItemService()
          .create(this.fixedAssetInventoryItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.fixedAssetInventoryItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { FixedAssetInventoryStatus } from '@/shared/model/enumerations/fixed-asset-inventory-status.model';
import { FixedAssetInventoryType } from '@/shared/model/enumerations/fixed-asset-inventory-type.model';
import { FixedAssetInventory, type IFixedAssetInventory } from '@/shared/model/fixed-asset-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import FixedAssetInventoryService from './fixed-asset-inventory.service';

export default defineComponent({
  name: 'FixedAssetInventoryUpdate',
  setup() {
    const fixedAssetInventoryService = inject('fixedAssetInventoryService', () => new FixedAssetInventoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const fixedAssetInventory: Ref<IFixedAssetInventory> = ref(new FixedAssetInventory());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const fixedAssetInventoryTypeValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryType));
    const fixedAssetInventoryStatusValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveFixedAssetInventory = async fixedAssetInventoryId => {
      try {
        const res = await fixedAssetInventoryService().find(fixedAssetInventoryId);
        res.plannedStart = new Date(res.plannedStart);
        res.plannedFinish = new Date(res.plannedFinish);
        res.startedAt = new Date(res.startedAt);
        res.submittedAt = new Date(res.submittedAt);
        res.approvedAt = new Date(res.approvedAt);
        res.closedAt = new Date(res.closedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        fixedAssetInventory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.fixedAssetInventoryId) {
      retrieveFixedAssetInventory(route.params.fixedAssetInventoryId);
    }

    const initRelationships = () => {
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
      inventoryCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      inventoryType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      scopeDescription: {},
      inventoryDate: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedStart: {},
      plannedFinish: {},
      startedAt: {},
      submittedAt: {},
      approvedAt: {},
      closedAt: {},
      includeDisposedAssets: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      coordinator: {},
      approvedBy: {},
    };
    const v$ = useVuelidate(validationRules, fixedAssetInventory as any);
    v$.value.$validate();

    return {
      fixedAssetInventoryService,
      alertService,
      fixedAssetInventory,
      previousState,
      fixedAssetInventoryTypeValues,
      fixedAssetInventoryStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: fixedAssetInventory }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.fixedAssetInventory.id) {
        this.fixedAssetInventoryService()
          .update(this.fixedAssetInventory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.fixedAssetInventory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.fixedAssetInventoryService()
          .create(this.fixedAssetInventory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.fixedAssetInventory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

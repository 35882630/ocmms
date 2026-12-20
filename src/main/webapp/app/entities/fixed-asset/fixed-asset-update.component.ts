import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import AssetStatusService from '@/entities/asset-status/asset-status.service';
import AssetTypeService from '@/entities/asset-type/asset-type.service';
import CostCenterService from '@/entities/cost-center/cost-center.service';
import CurrencyService from '@/entities/currency/currency.service';
import OrganizationService from '@/entities/organization/organization.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IAssetStatus } from '@/shared/model/asset-status.model';
import { type IAssetType } from '@/shared/model/asset-type.model';
import { type ICostCenter } from '@/shared/model/cost-center.model';
import { type ICurrency } from '@/shared/model/currency.model';
import { FixedAsset, type IFixedAsset } from '@/shared/model/fixed-asset.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';

import FixedAssetService from './fixed-asset.service';

export default defineComponent({
  name: 'FixedAssetUpdate',
  setup() {
    const fixedAssetService = inject('fixedAssetService', () => new FixedAssetService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const fixedAsset: Ref<IFixedAsset> = ref(new FixedAsset());

    const assetStatusService = inject('assetStatusService', () => new AssetStatusService());

    const assetStatuses: Ref<IAssetStatus[]> = ref([]);

    const assetTypeService = inject('assetTypeService', () => new AssetTypeService());

    const assetTypes: Ref<IAssetType[]> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const currencyService = inject('currencyService', () => new CurrencyService());

    const currencies: Ref<ICurrency[]> = ref([]);

    const costCenterService = inject('costCenterService', () => new CostCenterService());

    const costCenters: Ref<ICostCenter[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveFixedAsset = async fixedAssetId => {
      try {
        const res = await fixedAssetService().find(fixedAssetId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        fixedAsset.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.fixedAssetId) {
      retrieveFixedAsset(route.params.fixedAssetId);
    }

    const initRelationships = () => {
      assetStatusService()
        .retrieve()
        .then(res => {
          assetStatuses.value = res.data;
        });
      assetTypeService()
        .retrieve()
        .then(res => {
          assetTypes.value = res.data;
        });
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      currencyService()
        .retrieve()
        .then(res => {
          currencies.value = res.data;
        });
      costCenterService()
        .retrieve()
        .then(res => {
          costCenters.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      assetCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      localDescription: {},
      acquiredDate: {},
      capitalizedDate: {},
      capitalizedValue: {},
      depreciationYear: {},
      projectNumber: {},
      contract: {},
      department: {},
      location: {},
      room: {},
      memo: {},
      disposedDate: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      assetStatus: {},
      assetType: {},
      organization: {},
      focalPoint: {},
      capitalizedCurrency: {},
      costCenter: {},
    };
    const v$ = useVuelidate(validationRules, fixedAsset as any);
    v$.value.$validate();

    return {
      fixedAssetService,
      alertService,
      fixedAsset,
      previousState,
      isSaving,
      currentLanguage,
      assetStatuses,
      assetTypes,
      organizations,
      organizationMembers,
      currencies,
      costCenters,
      v$,
      ...useDateFormat({ entityRef: fixedAsset }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.fixedAsset.id) {
        this.fixedAssetService()
          .update(this.fixedAsset)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.fixedAsset.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.fixedAssetService()
          .create(this.fixedAsset)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.fixedAsset.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

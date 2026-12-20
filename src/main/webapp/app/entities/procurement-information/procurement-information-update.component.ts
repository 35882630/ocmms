import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import CurrencyService from '@/entities/currency/currency.service';
import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import OrganizationService from '@/entities/organization/organization.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import PurchaseRequestCategoryService from '@/entities/purchase-request-category/purchase-request-category.service';
import PurchaseRequestPriorityService from '@/entities/purchase-request-priority/purchase-request-priority.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ICurrency } from '@/shared/model/currency.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IProcurementInformation, ProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IPurchaseRequestCategory } from '@/shared/model/purchase-request-category.model';
import { type IPurchaseRequestPriority } from '@/shared/model/purchase-request-priority.model';

import ProcurementInformationService from './procurement-information.service';

export default defineComponent({
  name: 'ProcurementInformationUpdate',
  setup() {
    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const procurementInformation: Ref<IProcurementInformation> = ref(new ProcurementInformation());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const currencyService = inject('currencyService', () => new CurrencyService());

    const currencies: Ref<ICurrency[]> = ref([]);

    const purchaseRequestPriorityService = inject('purchaseRequestPriorityService', () => new PurchaseRequestPriorityService());

    const purchaseRequestPriorities: Ref<IPurchaseRequestPriority[]> = ref([]);

    const purchaseRequestCategoryService = inject('purchaseRequestCategoryService', () => new PurchaseRequestCategoryService());

    const purchaseRequestCategories: Ref<IPurchaseRequestCategory[]> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProcurementInformation = async procurementInformationId => {
      try {
        const res = await procurementInformationService().find(procurementInformationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        procurementInformation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.procurementInformationId) {
      retrieveProcurementInformation(route.params.procurementInformationId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
        });
      currencyService()
        .retrieve()
        .then(res => {
          currencies.value = res.data;
        });
      purchaseRequestPriorityService()
        .retrieve()
        .then(res => {
          purchaseRequestPriorities.value = res.data;
        });
      purchaseRequestCategoryService()
        .retrieve()
        .then(res => {
          purchaseRequestCategories.value = res.data;
        });
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      requisitionDate: {},
      requisition: {},
      purchaseOrderDate: {},
      purchaseOrder: {},
      quantity: {},
      instocked: {},
      unitPrice: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      requester: {},
      materialInventory: {},
      currency: {},
      purchaseRequestPriority: {},
      purchaseRequestCategory: {},
      supplier: {},
      materialInstocks: {},
    };
    const v$ = useVuelidate(validationRules, procurementInformation as any);
    v$.value.$validate();

    return {
      procurementInformationService,
      alertService,
      procurementInformation,
      previousState,
      isSaving,
      currentLanguage,
      organizationMembers,
      materialInventories,
      currencies,
      purchaseRequestPriorities,
      purchaseRequestCategories,
      organizations,
      v$,
      ...useDateFormat({ entityRef: procurementInformation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.procurementInformation.id) {
        this.procurementInformationService()
          .update(this.procurementInformation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.procurementInformation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.procurementInformationService()
          .create(this.procurementInformation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.procurementInformation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

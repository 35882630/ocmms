import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProcurementInformationService from '@/entities/procurement-information/procurement-information.service';
import StockLocationService from '@/entities/stock-location/stock-location.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialInstock, MaterialInstock } from '@/shared/model/material-instock.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IStockLocation } from '@/shared/model/stock-location.model';

import MaterialInstockService from './material-instock.service';

export default defineComponent({
  name: 'MaterialInstockUpdate',
  setup() {
    const materialInstockService = inject('materialInstockService', () => new MaterialInstockService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialInstock: Ref<IMaterialInstock> = ref(new MaterialInstock());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());

    const procurementInformations: Ref<IProcurementInformation[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const stockLocationService = inject('stockLocationService', () => new StockLocationService());

    const stockLocations: Ref<IStockLocation[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialInstock = async materialInstockId => {
      try {
        const res = await materialInstockService().find(materialInstockId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialInstock.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInstockId) {
      retrieveMaterialInstock(route.params.materialInstockId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      procurementInformationService()
        .retrieve()
        .then(res => {
          procurementInformations.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
        });
      stockLocationService()
        .retrieve()
        .then(res => {
          stockLocations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      expirationDate: {},
      instockDate: {},
      quantity: {},
      unitPrice: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      receiver: {},
      procurementInformation: {},
      materialInventory: {},
      stockLocation: {},
    };
    const v$ = useVuelidate(validationRules, materialInstock as any);
    v$.value.$validate();

    return {
      materialInstockService,
      alertService,
      materialInstock,
      previousState,
      isSaving,
      currentLanguage,
      organizationMembers,
      procurementInformations,
      materialInventories,
      stockLocations,
      v$,
      ...useDateFormat({ entityRef: materialInstock }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialInstock.id) {
        this.materialInstockService()
          .update(this.materialInstock)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialInstock.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialInstockService()
          .create(this.materialInstock)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialInstock.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

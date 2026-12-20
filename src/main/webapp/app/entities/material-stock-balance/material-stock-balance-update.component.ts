import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import StockLocationService from '@/entities/stock-location/stock-location.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IMaterialStockBalance, MaterialStockBalance } from '@/shared/model/material-stock-balance.model';
import { type IStockLocation } from '@/shared/model/stock-location.model';

import MaterialStockBalanceService from './material-stock-balance.service';

export default defineComponent({
  name: 'MaterialStockBalanceUpdate',
  setup() {
    const materialStockBalanceService = inject('materialStockBalanceService', () => new MaterialStockBalanceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockBalance: Ref<IMaterialStockBalance> = ref(new MaterialStockBalance());

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const stockLocationService = inject('stockLocationService', () => new StockLocationService());

    const stockLocations: Ref<IStockLocation[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialStockBalance = async materialStockBalanceId => {
      try {
        const res = await materialStockBalanceService().find(materialStockBalanceId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialStockBalance.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockBalanceId) {
      retrieveMaterialStockBalance(route.params.materialStockBalanceId);
    }

    const initRelationships = () => {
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
      quantity: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      revision: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      material: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      location: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, materialStockBalance as any);
    v$.value.$validate();

    return {
      materialStockBalanceService,
      alertService,
      materialStockBalance,
      previousState,
      isSaving,
      currentLanguage,
      materialInventories,
      stockLocations,
      v$,
      ...useDateFormat({ entityRef: materialStockBalance }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialStockBalance.id) {
        this.materialStockBalanceService()
          .update(this.materialStockBalance)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialStockBalance.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialStockBalanceService()
          .create(this.materialStockBalance)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialStockBalance.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

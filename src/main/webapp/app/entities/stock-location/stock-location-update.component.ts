import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WarehouseService from '@/entities/warehouse/warehouse.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IStockLocation, StockLocation } from '@/shared/model/stock-location.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

import StockLocationService from './stock-location.service';

export default defineComponent({
  name: 'StockLocationUpdate',
  setup() {
    const stockLocationService = inject('stockLocationService', () => new StockLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const stockLocation: Ref<IStockLocation> = ref(new StockLocation());

    const warehouseService = inject('warehouseService', () => new WarehouseService());

    const warehouses: Ref<IWarehouse[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveStockLocation = async stockLocationId => {
      try {
        const res = await stockLocationService().find(stockLocationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        stockLocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.stockLocationId) {
      retrieveStockLocation(route.params.stockLocationId);
    }

    const initRelationships = () => {
      warehouseService()
        .retrieve()
        .then(res => {
          warehouses.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      warehouse: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, stockLocation as any);
    v$.value.$validate();

    return {
      stockLocationService,
      alertService,
      stockLocation,
      previousState,
      isSaving,
      currentLanguage,
      warehouses,
      v$,
      ...useDateFormat({ entityRef: stockLocation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.stockLocation.id) {
        this.stockLocationService()
          .update(this.stockLocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.stockLocation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.stockLocationService()
          .create(this.stockLocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.stockLocation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

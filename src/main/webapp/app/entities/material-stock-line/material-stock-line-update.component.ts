import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import MaterialStockDocumentService from '@/entities/material-stock-document/material-stock-document.service';
import ProcurementInformationService from '@/entities/procurement-information/procurement-information.service';
import StockLocationService from '@/entities/stock-location/stock-location.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IMaterialStockDocument } from '@/shared/model/material-stock-document.model';
import { type IMaterialStockLine, MaterialStockLine } from '@/shared/model/material-stock-line.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IStockLocation } from '@/shared/model/stock-location.model';

import MaterialStockLineService from './material-stock-line.service';

export default defineComponent({
  name: 'MaterialStockLineUpdate',
  setup() {
    const materialStockLineService = inject('materialStockLineService', () => new MaterialStockLineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockLine: Ref<IMaterialStockLine> = ref(new MaterialStockLine());

    const materialStockDocumentService = inject('materialStockDocumentService', () => new MaterialStockDocumentService());

    const materialStockDocuments: Ref<IMaterialStockDocument[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const stockLocationService = inject('stockLocationService', () => new StockLocationService());

    const stockLocations: Ref<IStockLocation[]> = ref([]);

    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());

    const procurementInformations: Ref<IProcurementInformation[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialStockLine = async materialStockLineId => {
      try {
        const res = await materialStockLineService().find(materialStockLineId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialStockLine.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockLineId) {
      retrieveMaterialStockLine(route.params.materialStockLineId);
    }

    const initRelationships = () => {
      materialStockDocumentService()
        .retrieve()
        .then(res => {
          materialStockDocuments.value = res.data;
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
      procurementInformationService()
        .retrieve()
        .then(res => {
          procurementInformations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      quantity: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      snapshotQuantity: {},
      snapshotRevision: {},
      postedDelta: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      document: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      material: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      location: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      procurement: {},
    };
    const v$ = useVuelidate(validationRules, materialStockLine as any);
    v$.value.$validate();

    return {
      materialStockLineService,
      alertService,
      materialStockLine,
      previousState,
      isSaving,
      currentLanguage,
      materialStockDocuments,
      materialInventories,
      stockLocations,
      procurementInformations,
      v$,
      ...useDateFormat({ entityRef: materialStockLine }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialStockLine.id) {
        this.materialStockLineService()
          .update(this.materialStockLine)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialStockLine.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialStockLineService()
          .create(this.materialStockLine)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialStockLine.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

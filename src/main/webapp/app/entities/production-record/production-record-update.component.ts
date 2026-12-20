import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import PlantSectionService from '@/entities/plant-section/plant-section.service';
import ProcessOrderService from '@/entities/process-order/process-order.service';
import ProductionShiftScheduleService from '@/entities/production-shift-schedule/production-shift-schedule.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ProductionRecordType } from '@/shared/model/enumerations/production-record-type.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IProcessOrder } from '@/shared/model/process-order.model';
import { type IProductionRecord, ProductionRecord } from '@/shared/model/production-record.model';
import { type IProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import ProductionRecordService from './production-record.service';

export default defineComponent({
  name: 'ProductionRecordUpdate',
  setup() {
    const productionRecordService = inject('productionRecordService', () => new ProductionRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const productionRecord: Ref<IProductionRecord> = ref(new ProductionRecord());

    const productionShiftScheduleService = inject('productionShiftScheduleService', () => new ProductionShiftScheduleService());

    const productionShiftSchedules: Ref<IProductionShiftSchedule[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const processOrderService = inject('processOrderService', () => new ProcessOrderService());

    const processOrders: Ref<IProcessOrder[]> = ref([]);
    const productionRecordTypeValues: Ref<string[]> = ref(Object.keys(ProductionRecordType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProductionRecord = async productionRecordId => {
      try {
        const res = await productionRecordService().find(productionRecordId);
        res.periodStart = new Date(res.periodStart);
        res.periodEnd = new Date(res.periodEnd);
        res.recordedAt = new Date(res.recordedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        productionRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productionRecordId) {
      retrieveProductionRecord(route.params.productionRecordId);
    }

    const initRelationships = () => {
      productionShiftScheduleService()
        .retrieve()
        .then(res => {
          productionShiftSchedules.value = res.data;
        });
      plantSectionService()
        .retrieve()
        .then(res => {
          plantSections.value = res.data;
        });
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      processOrderService()
        .retrieve()
        .then(res => {
          processOrders.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      recordCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      productionType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      productCode: {},
      productName: {},
      producedQuantity: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      goodQuantity: {},
      scrapQuantity: {},
      recordedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      productionShiftSchedule: {},
      plantSection: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      unit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      processOrder: {},
    };
    const v$ = useVuelidate(validationRules, productionRecord as any);
    v$.value.$validate();

    return {
      productionRecordService,
      alertService,
      productionRecord,
      previousState,
      productionRecordTypeValues,
      isSaving,
      currentLanguage,
      productionShiftSchedules,
      plantSections,
      unitOfMeasures,
      processOrders,
      v$,
      ...useDateFormat({ entityRef: productionRecord }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.productionRecord.id) {
        this.productionRecordService()
          .update(this.productionRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.productionRecord.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.productionRecordService()
          .create(this.productionRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.productionRecord.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

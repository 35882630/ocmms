import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import UtilityMeterService from '@/entities/utility-meter/utility-meter.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ConsumptionRecordQuality } from '@/shared/model/enumerations/consumption-record-quality.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';
import { type IWaterConsumption, WaterConsumption } from '@/shared/model/water-consumption.model';

import WaterConsumptionService from './water-consumption.service';

export default defineComponent({
  name: 'WaterConsumptionUpdate',
  setup() {
    const waterConsumptionService = inject('waterConsumptionService', () => new WaterConsumptionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const waterConsumption: Ref<IWaterConsumption> = ref(new WaterConsumption());

    const utilityMeterService = inject('utilityMeterService', () => new UtilityMeterService());

    const utilityMeters: Ref<IUtilityMeter[]> = ref([]);

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);
    const consumptionRecordQualityValues: Ref<string[]> = ref(Object.keys(ConsumptionRecordQuality));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWaterConsumption = async waterConsumptionId => {
      try {
        const res = await waterConsumptionService().find(waterConsumptionId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.periodStart = new Date(res.periodStart);
        res.periodEnd = new Date(res.periodEnd);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        waterConsumption.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.waterConsumptionId) {
      retrieveWaterConsumption(route.params.waterConsumptionId);
    }

    const initRelationships = () => {
      utilityMeterService()
        .retrieve()
        .then(res => {
          utilityMeters.value = res.data;
        });
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      dataRecordTime: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      previousReading: {},
      currentReading: {},
      consumptionM3: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      recordQuality: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      meter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      unit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, waterConsumption as any);
    v$.value.$validate();

    return {
      waterConsumptionService,
      alertService,
      waterConsumption,
      previousState,
      consumptionRecordQualityValues,
      isSaving,
      currentLanguage,
      utilityMeters,
      unitOfMeasures,
      v$,
      ...useDateFormat({ entityRef: waterConsumption }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.waterConsumption.id) {
        this.waterConsumptionService()
          .update(this.waterConsumption)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.waterConsumption.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.waterConsumptionService()
          .create(this.waterConsumption)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.waterConsumption.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

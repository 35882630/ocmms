import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import PlantSectionService from '@/entities/plant-section/plant-section.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { MeterReadingMode } from '@/shared/model/enumerations/meter-reading-mode.model';
import { UtilityType } from '@/shared/model/enumerations/utility-type.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IUtilityMeter, UtilityMeter } from '@/shared/model/utility-meter.model';

import UtilityMeterService from './utility-meter.service';

export default defineComponent({
  name: 'UtilityMeterUpdate',
  setup() {
    const utilityMeterService = inject('utilityMeterService', () => new UtilityMeterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const utilityMeter: Ref<IUtilityMeter> = ref(new UtilityMeter());

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);
    const utilityTypeValues: Ref<string[]> = ref(Object.keys(UtilityType));
    const meterReadingModeValues: Ref<string[]> = ref(Object.keys(MeterReadingMode));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveUtilityMeter = async utilityMeterId => {
      try {
        const res = await utilityMeterService().find(utilityMeterId);
        res.lastReadingAt = new Date(res.lastReadingAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        utilityMeter.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.utilityMeterId) {
      retrieveUtilityMeter(route.params.utilityMeterId);
    }

    const initRelationships = () => {
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      plantSectionService()
        .retrieve()
        .then(res => {
          plantSections.value = res.data;
        });
      functionalLocationService()
        .retrieve()
        .then(res => {
          functionalLocations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      meterCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      utilityType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      serialNumber: {},
      readingMode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      multiplier: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      installationDate: {},
      active: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      lastReadingAt: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      unit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plantSection: {},
      functionalLocation: {},
    };
    const v$ = useVuelidate(validationRules, utilityMeter as any);
    v$.value.$validate();

    return {
      utilityMeterService,
      alertService,
      utilityMeter,
      previousState,
      utilityTypeValues,
      meterReadingModeValues,
      isSaving,
      currentLanguage,
      unitOfMeasures,
      plantSections,
      functionalLocations,
      v$,
      ...useDateFormat({ entityRef: utilityMeter }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.utilityMeter.id) {
        this.utilityMeterService()
          .update(this.utilityMeter)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.utilityMeter.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.utilityMeterService()
          .create(this.utilityMeter)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.utilityMeter.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardSubTopicService from '@/entities/dashboard-sub-topic/dashboard-sub-topic.service';
import PlantSectionService from '@/entities/plant-section/plant-section.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import UtilityMeterService from '@/entities/utility-meter/utility-meter.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { ElectricityConsumption, type IElectricityConsumption } from '@/shared/model/electricity-consumption.model';
import { ConsumptionRecordQuality } from '@/shared/model/enumerations/consumption-record-quality.model';
import { ElectricityType } from '@/shared/model/enumerations/electricity-type.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';

import ElectricityConsumptionService from './electricity-consumption.service';

export default defineComponent({
  name: 'ElectricityConsumptionUpdate',
  setup() {
    const electricityConsumptionService = inject('electricityConsumptionService', () => new ElectricityConsumptionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const electricityConsumption: Ref<IElectricityConsumption> = ref(new ElectricityConsumption());

    const utilityMeterService = inject('utilityMeterService', () => new UtilityMeterService());

    const utilityMeters: Ref<IUtilityMeter[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());

    const dashboardSubTopics: Ref<IDashboardSubTopic[]> = ref([]);
    const electricityTypeValues: Ref<string[]> = ref(Object.keys(ElectricityType));
    const consumptionRecordQualityValues: Ref<string[]> = ref(Object.keys(ConsumptionRecordQuality));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveElectricityConsumption = async electricityConsumptionId => {
      try {
        const res = await electricityConsumptionService().find(electricityConsumptionId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.periodStart = new Date(res.periodStart);
        res.periodEnd = new Date(res.periodEnd);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        electricityConsumption.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.electricityConsumptionId) {
      retrieveElectricityConsumption(route.params.electricityConsumptionId);
    }

    const initRelationships = () => {
      utilityMeterService()
        .retrieve()
        .then(res => {
          utilityMeters.value = res.data;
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
      dashboardSubTopicService()
        .retrieve()
        .then(res => {
          dashboardSubTopics.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      dataRecordTime: {},
      resultValue: {},
      memo: {},
      electricityType: {},
      periodStart: {},
      periodEnd: {},
      previousReading: {},
      currentReading: {},
      consumptionKwh: {},
      recordQuality: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      meter: {},
      plantSection: {},
      uom: {},
      dashboardSubTopic: {},
    };
    const v$ = useVuelidate(validationRules, electricityConsumption as any);
    v$.value.$validate();

    return {
      electricityConsumptionService,
      alertService,
      electricityConsumption,
      previousState,
      electricityTypeValues,
      consumptionRecordQualityValues,
      isSaving,
      currentLanguage,
      utilityMeters,
      plantSections,
      unitOfMeasures,
      dashboardSubTopics,
      v$,
      ...useDateFormat({ entityRef: electricityConsumption }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.electricityConsumption.id) {
        this.electricityConsumptionService()
          .update(this.electricityConsumption)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.electricityConsumption.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.electricityConsumptionService()
          .create(this.electricityConsumption)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.electricityConsumption.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

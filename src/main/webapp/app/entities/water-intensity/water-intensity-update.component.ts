import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardSubTopicService from '@/entities/dashboard-sub-topic/dashboard-sub-topic.service';
import PlantSectionService from '@/entities/plant-section/plant-section.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IWaterIntensity, WaterIntensity } from '@/shared/model/water-intensity.model';

import WaterIntensityService from './water-intensity.service';

export default defineComponent({
  name: 'WaterIntensityUpdate',
  setup() {
    const waterIntensityService = inject('waterIntensityService', () => new WaterIntensityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const waterIntensity: Ref<IWaterIntensity> = ref(new WaterIntensity());

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());

    const dashboardSubTopics: Ref<IDashboardSubTopic[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWaterIntensity = async waterIntensityId => {
      try {
        const res = await waterIntensityService().find(waterIntensityId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.periodStart = new Date(res.periodStart);
        res.periodEnd = new Date(res.periodEnd);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        waterIntensity.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.waterIntensityId) {
      retrieveWaterIntensity(route.params.waterIntensityId);
    }

    const initRelationships = () => {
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
      resultValue: {},
      dataRecordTime: {},
      memo: {},
      periodStart: {},
      periodEnd: {},
      consumptionM3: {},
      productionQuantity: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      plantSection: {},
      uom: {},
      dashboardSubTopic: {},
    };
    const v$ = useVuelidate(validationRules, waterIntensity as any);
    v$.value.$validate();

    return {
      waterIntensityService,
      alertService,
      waterIntensity,
      previousState,
      isSaving,
      currentLanguage,
      plantSections,
      unitOfMeasures,
      dashboardSubTopics,
      v$,
      ...useDateFormat({ entityRef: waterIntensity }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.waterIntensity.id) {
        this.waterIntensityService()
          .update(this.waterIntensity)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.waterIntensity.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.waterIntensityService()
          .create(this.waterIntensity)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.waterIntensity.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

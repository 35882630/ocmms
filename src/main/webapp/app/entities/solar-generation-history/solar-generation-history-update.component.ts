import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import SolarInverterService from '@/entities/solar-inverter/solar-inverter.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { SolarGenerationPeriod } from '@/shared/model/enumerations/solar-generation-period.model';
import { type ISolarGenerationHistory, SolarGenerationHistory } from '@/shared/model/solar-generation-history.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';

import SolarGenerationHistoryService from './solar-generation-history.service';

export default defineComponent({
  name: 'SolarGenerationHistoryUpdate',
  setup() {
    const solarGenerationHistoryService = inject('solarGenerationHistoryService', () => new SolarGenerationHistoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarGenerationHistory: Ref<ISolarGenerationHistory> = ref(new SolarGenerationHistory());

    const solarInverterService = inject('solarInverterService', () => new SolarInverterService());

    const solarInverters: Ref<ISolarInverter[]> = ref([]);
    const solarGenerationPeriodValues: Ref<string[]> = ref(Object.keys(SolarGenerationPeriod));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarGenerationHistory = async solarGenerationHistoryId => {
      try {
        const res = await solarGenerationHistoryService().find(solarGenerationHistoryId);
        res.periodStart = new Date(res.periodStart);
        res.periodEnd = new Date(res.periodEnd);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarGenerationHistory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarGenerationHistoryId) {
      retrieveSolarGenerationHistory(route.params.solarGenerationHistoryId);
    }

    const initRelationships = () => {
      solarInverterService()
        .retrieve()
        .then(res => {
          solarInverters.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      periodType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      energyKwh: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      maxPowerKw: {},
      averagePowerKw: {},
      installedDcCapacityKwSnapshot: {},
      specificYieldKwhPerKw: {},
      performanceRatioPct: {},
      availabilityPct: {},
      faultCount: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      inverter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, solarGenerationHistory as any);
    v$.value.$validate();

    return {
      solarGenerationHistoryService,
      alertService,
      solarGenerationHistory,
      previousState,
      solarGenerationPeriodValues,
      isSaving,
      currentLanguage,
      solarInverters,
      v$,
      ...useDateFormat({ entityRef: solarGenerationHistory }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarGenerationHistory.id) {
        this.solarGenerationHistoryService()
          .update(this.solarGenerationHistory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarGenerationHistory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarGenerationHistoryService()
          .create(this.solarGenerationHistory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarGenerationHistory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

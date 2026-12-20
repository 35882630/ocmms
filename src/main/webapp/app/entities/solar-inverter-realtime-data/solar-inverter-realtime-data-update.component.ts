import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import SolarInverterService from '@/entities/solar-inverter/solar-inverter.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { SolarCommunicationStatus } from '@/shared/model/enumerations/solar-communication-status.model';
import { SolarOperationState } from '@/shared/model/enumerations/solar-operation-state.model';
import { type ISolarInverterRealtimeData, SolarInverterRealtimeData } from '@/shared/model/solar-inverter-realtime-data.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';

import SolarInverterRealtimeDataService from './solar-inverter-realtime-data.service';

export default defineComponent({
  name: 'SolarInverterRealtimeDataUpdate',
  setup() {
    const solarInverterRealtimeDataService = inject('solarInverterRealtimeDataService', () => new SolarInverterRealtimeDataService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarInverterRealtimeData: Ref<ISolarInverterRealtimeData> = ref(new SolarInverterRealtimeData());

    const solarInverterService = inject('solarInverterService', () => new SolarInverterService());

    const solarInverters: Ref<ISolarInverter[]> = ref([]);
    const solarOperationStateValues: Ref<string[]> = ref(Object.keys(SolarOperationState));
    const solarCommunicationStatusValues: Ref<string[]> = ref(Object.keys(SolarCommunicationStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarInverterRealtimeData = async solarInverterRealtimeDataId => {
      try {
        const res = await solarInverterRealtimeDataService().find(solarInverterRealtimeDataId);
        res.sampledAt = new Date(res.sampledAt);
        res.receivedAt = new Date(res.receivedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarInverterRealtimeData.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarInverterRealtimeDataId) {
      retrieveSolarInverterRealtimeData(route.params.solarInverterRealtimeDataId);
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
      sampledAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      receivedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      dcPowerKw: {},
      acPowerKw: {},
      dailyEnergyKwh: {},
      totalEnergyKwh: {},
      irradianceWm2: {},
      moduleTemperatureC: {},
      ambientTemperatureC: {},
      gridVoltageV: {},
      gridFrequencyHz: {},
      powerFactor: {},
      conversionEfficiencyPct: {},
      performanceRatioPct: {},
      installedDcCapacityKwSnapshot: {},
      operationState: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      communicationStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      faultCode: {},
      dataQuality: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      inverter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, solarInverterRealtimeData as any);
    v$.value.$validate();

    return {
      solarInverterRealtimeDataService,
      alertService,
      solarInverterRealtimeData,
      previousState,
      solarOperationStateValues,
      solarCommunicationStatusValues,
      isSaving,
      currentLanguage,
      solarInverters,
      v$,
      ...useDateFormat({ entityRef: solarInverterRealtimeData }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarInverterRealtimeData.id) {
        this.solarInverterRealtimeDataService()
          .update(this.solarInverterRealtimeData)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarInverterRealtimeData.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarInverterRealtimeDataService()
          .create(this.solarInverterRealtimeData)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarInverterRealtimeData.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

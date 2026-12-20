import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import SolarDcArrayService from '@/entities/solar-dc-array/solar-dc-array.service';
import SolarInverterService from '@/entities/solar-inverter/solar-inverter.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { SolarAlarmSeverity } from '@/shared/model/enumerations/solar-alarm-severity.model';
import { SolarDiagnosisStatus } from '@/shared/model/enumerations/solar-diagnosis-status.model';
import { SolarDiagnosisType } from '@/shared/model/enumerations/solar-diagnosis-type.model';
import { type ISolarDcArray } from '@/shared/model/solar-dc-array.model';
import { type ISolarFaultDiagnosis, SolarFaultDiagnosis } from '@/shared/model/solar-fault-diagnosis.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';

import SolarFaultDiagnosisService from './solar-fault-diagnosis.service';

export default defineComponent({
  name: 'SolarFaultDiagnosisUpdate',
  setup() {
    const solarFaultDiagnosisService = inject('solarFaultDiagnosisService', () => new SolarFaultDiagnosisService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarFaultDiagnosis: Ref<ISolarFaultDiagnosis> = ref(new SolarFaultDiagnosis());

    const solarInverterService = inject('solarInverterService', () => new SolarInverterService());

    const solarInverters: Ref<ISolarInverter[]> = ref([]);

    const solarDcArrayService = inject('solarDcArrayService', () => new SolarDcArrayService());

    const solarDcArrays: Ref<ISolarDcArray[]> = ref([]);
    const solarDiagnosisTypeValues: Ref<string[]> = ref(Object.keys(SolarDiagnosisType));
    const solarAlarmSeverityValues: Ref<string[]> = ref(Object.keys(SolarAlarmSeverity));
    const solarDiagnosisStatusValues: Ref<string[]> = ref(Object.keys(SolarDiagnosisStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarFaultDiagnosis = async solarFaultDiagnosisId => {
      try {
        const res = await solarFaultDiagnosisService().find(solarFaultDiagnosisId);
        res.detectedAt = new Date(res.detectedAt);
        res.lastDetectedAt = new Date(res.lastDetectedAt);
        res.resolvedAt = new Date(res.resolvedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarFaultDiagnosis.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarFaultDiagnosisId) {
      retrieveSolarFaultDiagnosis(route.params.solarFaultDiagnosisId);
    }

    const initRelationships = () => {
      solarInverterService()
        .retrieve()
        .then(res => {
          solarInverters.value = res.data;
        });
      solarDcArrayService()
        .retrieve()
        .then(res => {
          solarDcArrays.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      diagnosisType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      severity: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      detectedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      lastDetectedAt: {},
      resolvedAt: {},
      expectedPowerKw: {},
      measuredPowerKw: {},
      deviationPct: {},
      baselinePerformanceRatioPct: {},
      observedPerformanceRatioPct: {},
      confidencePct: {},
      summary: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      recommendation: {},
      evidence: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      inverter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      dcArray: {},
    };
    const v$ = useVuelidate(validationRules, solarFaultDiagnosis as any);
    v$.value.$validate();

    return {
      solarFaultDiagnosisService,
      alertService,
      solarFaultDiagnosis,
      previousState,
      solarDiagnosisTypeValues,
      solarAlarmSeverityValues,
      solarDiagnosisStatusValues,
      isSaving,
      currentLanguage,
      solarInverters,
      solarDcArrays,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: solarFaultDiagnosis }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarFaultDiagnosis.id) {
        this.solarFaultDiagnosisService()
          .update(this.solarFaultDiagnosis)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarFaultDiagnosis.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarFaultDiagnosisService()
          .create(this.solarFaultDiagnosis)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarFaultDiagnosis.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

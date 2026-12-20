import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import SolarDcArrayService from '@/entities/solar-dc-array/solar-dc-array.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ISolarDcArrayRealtimeData, SolarDcArrayRealtimeData } from '@/shared/model/solar-dc-array-realtime-data.model';
import { type ISolarDcArray } from '@/shared/model/solar-dc-array.model';

import SolarDcArrayRealtimeDataService from './solar-dc-array-realtime-data.service';

export default defineComponent({
  name: 'SolarDcArrayRealtimeDataUpdate',
  setup() {
    const solarDcArrayRealtimeDataService = inject('solarDcArrayRealtimeDataService', () => new SolarDcArrayRealtimeDataService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarDcArrayRealtimeData: Ref<ISolarDcArrayRealtimeData> = ref(new SolarDcArrayRealtimeData());

    const solarDcArrayService = inject('solarDcArrayService', () => new SolarDcArrayService());

    const solarDcArrays: Ref<ISolarDcArray[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarDcArrayRealtimeData = async solarDcArrayRealtimeDataId => {
      try {
        const res = await solarDcArrayRealtimeDataService().find(solarDcArrayRealtimeDataId);
        res.sampledAt = new Date(res.sampledAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarDcArrayRealtimeData.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarDcArrayRealtimeDataId) {
      retrieveSolarDcArrayRealtimeData(route.params.solarDcArrayRealtimeDataId);
    }

    const initRelationships = () => {
      solarDcArrayService()
        .retrieve()
        .then(res => {
          solarDcArrays.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      sampledAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      voltageV: {},
      currentA: {},
      powerKw: {},
      normalizedOutputPct: {},
      alarmCode: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      dcArray: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, solarDcArrayRealtimeData as any);
    v$.value.$validate();

    return {
      solarDcArrayRealtimeDataService,
      alertService,
      solarDcArrayRealtimeData,
      previousState,
      isSaving,
      currentLanguage,
      solarDcArrays,
      v$,
      ...useDateFormat({ entityRef: solarDcArrayRealtimeData }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarDcArrayRealtimeData.id) {
        this.solarDcArrayRealtimeDataService()
          .update(this.solarDcArrayRealtimeData)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarDcArrayRealtimeData.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarDcArrayRealtimeDataService()
          .create(this.solarDcArrayRealtimeData)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarDcArrayRealtimeData.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

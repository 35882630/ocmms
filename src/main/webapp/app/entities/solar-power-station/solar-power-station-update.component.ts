import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { SolarStationStatus } from '@/shared/model/enumerations/solar-station-status.model';
import { type ISolarPowerStation, SolarPowerStation } from '@/shared/model/solar-power-station.model';

import SolarPowerStationService from './solar-power-station.service';

export default defineComponent({
  name: 'SolarPowerStationUpdate',
  setup() {
    const solarPowerStationService = inject('solarPowerStationService', () => new SolarPowerStationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarPowerStation: Ref<ISolarPowerStation> = ref(new SolarPowerStation());
    const solarStationStatusValues: Ref<string[]> = ref(Object.keys(SolarStationStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarPowerStation = async solarPowerStationId => {
      try {
        const res = await solarPowerStationService().find(solarPowerStationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarPowerStation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarPowerStationId) {
      retrieveSolarPowerStation(route.params.solarPowerStationId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      stationCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      location: {},
      latitude: {},
      longitude: {},
      ratedAcCapacityKw: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      installedDcCapacityKw: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      commissionedAt: {},
      timezone: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, solarPowerStation as any);
    v$.value.$validate();

    return {
      solarPowerStationService,
      alertService,
      solarPowerStation,
      previousState,
      solarStationStatusValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: solarPowerStation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarPowerStation.id) {
        this.solarPowerStationService()
          .update(this.solarPowerStation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarPowerStation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarPowerStationService()
          .create(this.solarPowerStation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarPowerStation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

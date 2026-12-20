import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import SolarPowerStationService from '@/entities/solar-power-station/solar-power-station.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { SolarInverterStatus } from '@/shared/model/enumerations/solar-inverter-status.model';
import { type ISolarInverter, SolarInverter } from '@/shared/model/solar-inverter.model';
import { type ISolarPowerStation } from '@/shared/model/solar-power-station.model';

import SolarInverterService from './solar-inverter.service';

export default defineComponent({
  name: 'SolarInverterUpdate',
  setup() {
    const solarInverterService = inject('solarInverterService', () => new SolarInverterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarInverter: Ref<ISolarInverter> = ref(new SolarInverter());

    const solarPowerStationService = inject('solarPowerStationService', () => new SolarPowerStationService());

    const solarPowerStations: Ref<ISolarPowerStation[]> = ref([]);
    const solarInverterStatusValues: Ref<string[]> = ref(Object.keys(SolarInverterStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarInverter = async solarInverterId => {
      try {
        const res = await solarInverterService().find(solarInverterId);
        res.lastCommunicationAt = new Date(res.lastCommunicationAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarInverter.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarInverterId) {
      retrieveSolarInverter(route.params.solarInverterId);
    }

    const initRelationships = () => {
      solarPowerStationService()
        .retrieve()
        .then(res => {
          solarPowerStations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      inverterCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      serialNumber: {},
      manufacturer: {},
      model: {},
      ratedAcPowerKw: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      maxDcInputPowerKw: {},
      ratedEfficiencyPct: {},
      mpptCount: {},
      commissionedAt: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      lastCommunicationAt: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      station: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, solarInverter as any);
    v$.value.$validate();

    return {
      solarInverterService,
      alertService,
      solarInverter,
      previousState,
      solarInverterStatusValues,
      isSaving,
      currentLanguage,
      solarPowerStations,
      v$,
      ...useDateFormat({ entityRef: solarInverter }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarInverter.id) {
        this.solarInverterService()
          .update(this.solarInverter)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarInverter.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarInverterService()
          .create(this.solarInverter)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarInverter.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

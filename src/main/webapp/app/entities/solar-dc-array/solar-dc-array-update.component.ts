import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import SolarInverterService from '@/entities/solar-inverter/solar-inverter.service';
import SolarPanelModelService from '@/entities/solar-panel-model/solar-panel-model.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ISolarDcArray, SolarDcArray } from '@/shared/model/solar-dc-array.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';
import { type ISolarPanelModel } from '@/shared/model/solar-panel-model.model';

import SolarDcArrayService from './solar-dc-array.service';

export default defineComponent({
  name: 'SolarDcArrayUpdate',
  setup() {
    const solarDcArrayService = inject('solarDcArrayService', () => new SolarDcArrayService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarDcArray: Ref<ISolarDcArray> = ref(new SolarDcArray());

    const solarInverterService = inject('solarInverterService', () => new SolarInverterService());

    const solarInverters: Ref<ISolarInverter[]> = ref([]);

    const solarPanelModelService = inject('solarPanelModelService', () => new SolarPanelModelService());

    const solarPanelModels: Ref<ISolarPanelModel[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarDcArray = async solarDcArrayId => {
      try {
        const res = await solarDcArrayService().find(solarDcArrayId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarDcArray.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarDcArrayId) {
      retrieveSolarDcArray(route.params.solarDcArrayId);
    }

    const initRelationships = () => {
      solarInverterService()
        .retrieve()
        .then(res => {
          solarInverters.value = res.data;
        });
      solarPanelModelService()
        .retrieve()
        .then(res => {
          solarPanelModels.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      arrayCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      stringCount: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      modulesPerString: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      ratedDcCapacityKw: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      azimuthDegrees: {},
      tiltDegrees: {},
      validFrom: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      validTo: {},
      active: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      inverter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      panelModel: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, solarDcArray as any);
    v$.value.$validate();

    return {
      solarDcArrayService,
      alertService,
      solarDcArray,
      previousState,
      isSaving,
      currentLanguage,
      solarInverters,
      solarPanelModels,
      v$,
      ...useDateFormat({ entityRef: solarDcArray }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarDcArray.id) {
        this.solarDcArrayService()
          .update(this.solarDcArray)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarDcArray.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarDcArrayService()
          .create(this.solarDcArray)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarDcArray.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

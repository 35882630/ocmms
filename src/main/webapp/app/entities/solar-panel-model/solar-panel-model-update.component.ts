import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ISolarPanelModel, SolarPanelModel } from '@/shared/model/solar-panel-model.model';

import SolarPanelModelService from './solar-panel-model.service';

export default defineComponent({
  name: 'SolarPanelModelUpdate',
  setup() {
    const solarPanelModelService = inject('solarPanelModelService', () => new SolarPanelModelService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const solarPanelModel: Ref<ISolarPanelModel> = ref(new SolarPanelModel());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSolarPanelModel = async solarPanelModelId => {
      try {
        const res = await solarPanelModelService().find(solarPanelModelId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        solarPanelModel.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarPanelModelId) {
      retrieveSolarPanelModel(route.params.solarPanelModelId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      modelCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      manufacturer: {},
      model: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      ratedPowerW: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      moduleEfficiencyPct: {},
      openCircuitVoltageV: {},
      shortCircuitCurrentA: {},
      maxPowerVoltageV: {},
      maxPowerCurrentA: {},
      powerTemperatureCoefficientPctPerC: {},
      warrantyYears: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, solarPanelModel as any);
    v$.value.$validate();

    return {
      solarPanelModelService,
      alertService,
      solarPanelModel,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: solarPanelModel }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.solarPanelModel.id) {
        this.solarPanelModelService()
          .update(this.solarPanelModel)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.solarPanelModel.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.solarPanelModelService()
          .create(this.solarPanelModel)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.solarPanelModel.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

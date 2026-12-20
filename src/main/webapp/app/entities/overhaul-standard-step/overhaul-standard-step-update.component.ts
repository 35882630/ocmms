import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OverhaulStandardService from '@/entities/overhaul-standard/overhaul-standard.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IOverhaulStandardStep, OverhaulStandardStep } from '@/shared/model/overhaul-standard-step.model';
import { type IOverhaulStandard } from '@/shared/model/overhaul-standard.model';

import OverhaulStandardStepService from './overhaul-standard-step.service';

export default defineComponent({
  name: 'OverhaulStandardStepUpdate',
  setup() {
    const overhaulStandardStepService = inject('overhaulStandardStepService', () => new OverhaulStandardStepService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const overhaulStandardStep: Ref<IOverhaulStandardStep> = ref(new OverhaulStandardStep());

    const overhaulStandardService = inject('overhaulStandardService', () => new OverhaulStandardService());

    const overhaulStandards: Ref<IOverhaulStandard[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOverhaulStandardStep = async overhaulStandardStepId => {
      try {
        const res = await overhaulStandardStepService().find(overhaulStandardStepId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        overhaulStandardStep.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.overhaulStandardStepId) {
      retrieveOverhaulStandardStep(route.params.overhaulStandardStepId);
    }

    const initRelationships = () => {
      overhaulStandardService()
        .retrieve()
        .then(res => {
          overhaulStandards.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      stepCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      sequenceNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      acceptanceCriteria: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      mandatory: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      estimatedDurationHours: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      standard: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, overhaulStandardStep as any);
    v$.value.$validate();

    return {
      overhaulStandardStepService,
      alertService,
      overhaulStandardStep,
      previousState,
      isSaving,
      currentLanguage,
      overhaulStandards,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: overhaulStandardStep }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.overhaulStandardStep.id) {
        this.overhaulStandardStepService()
          .update(this.overhaulStandardStep)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.overhaulStandardStep.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.overhaulStandardStepService()
          .create(this.overhaulStandardStep)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.overhaulStandardStep.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

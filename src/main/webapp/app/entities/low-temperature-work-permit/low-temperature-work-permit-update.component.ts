import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ILowTemperatureWorkPermit, LowTemperatureWorkPermit } from '@/shared/model/low-temperature-work-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import LowTemperatureWorkPermitService from './low-temperature-work-permit.service';

export default defineComponent({
  name: 'LowTemperatureWorkPermitUpdate',
  setup() {
    const lowTemperatureWorkPermitService = inject('lowTemperatureWorkPermitService', () => new LowTemperatureWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const lowTemperatureWorkPermit: Ref<ILowTemperatureWorkPermit> = ref(new LowTemperatureWorkPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLowTemperatureWorkPermit = async lowTemperatureWorkPermitId => {
      try {
        const res = await lowTemperatureWorkPermitService().find(lowTemperatureWorkPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        lowTemperatureWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lowTemperatureWorkPermitId) {
      retrieveLowTemperatureWorkPermit(route.params.lowTemperatureWorkPermitId);
    }

    const initRelationships = () => {
      workPermitService()
        .retrieve()
        .then(res => {
          workPermits.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      workTemperatureCelsius: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      exposureDurationMinutes: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      thermalProtectionAvailable: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      warmUpBreakPlan: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      emergencyWarmingPlan: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      buddySystemRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      buddyAssigned: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workPermit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, lowTemperatureWorkPermit as any);
    v$.value.$validate();

    return {
      lowTemperatureWorkPermitService,
      alertService,
      lowTemperatureWorkPermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: lowTemperatureWorkPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.lowTemperatureWorkPermit.id) {
        this.lowTemperatureWorkPermitService()
          .update(this.lowTemperatureWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.lowTemperatureWorkPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.lowTemperatureWorkPermitService()
          .create(this.lowTemperatureWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.lowTemperatureWorkPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

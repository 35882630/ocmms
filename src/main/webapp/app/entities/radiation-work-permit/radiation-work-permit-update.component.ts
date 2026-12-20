import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { RadiationType } from '@/shared/model/enumerations/radiation-type.model';
import { type IRadiationWorkPermit, RadiationWorkPermit } from '@/shared/model/radiation-work-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import RadiationWorkPermitService from './radiation-work-permit.service';

export default defineComponent({
  name: 'RadiationWorkPermitUpdate',
  setup() {
    const radiationWorkPermitService = inject('radiationWorkPermitService', () => new RadiationWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const radiationWorkPermit: Ref<IRadiationWorkPermit> = ref(new RadiationWorkPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const radiationTypeValues: Ref<string[]> = ref(Object.keys(RadiationType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveRadiationWorkPermit = async radiationWorkPermitId => {
      try {
        const res = await radiationWorkPermitService().find(radiationWorkPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        radiationWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.radiationWorkPermitId) {
      retrieveRadiationWorkPermit(route.params.radiationWorkPermitId);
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
      radiationSource: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      radiationType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      doseRateMicrosievertPerHour: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      dosimeterRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      dosimeterAvailable: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      radiationSurveyCompleted: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      controlledAreaEstablished: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      radiationSafetyOfficer: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      emergencyPlan: {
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
    const v$ = useVuelidate(validationRules, radiationWorkPermit as any);
    v$.value.$validate();

    return {
      radiationWorkPermitService,
      alertService,
      radiationWorkPermit,
      previousState,
      radiationTypeValues,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: radiationWorkPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.radiationWorkPermit.id) {
        this.radiationWorkPermitService()
          .update(this.radiationWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.radiationWorkPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.radiationWorkPermitService()
          .create(this.radiationWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.radiationWorkPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

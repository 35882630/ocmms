import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ILiftingWorkPermit, LiftingWorkPermit } from '@/shared/model/lifting-work-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import LiftingWorkPermitService from './lifting-work-permit.service';

export default defineComponent({
  name: 'LiftingWorkPermitUpdate',
  setup() {
    const liftingWorkPermitService = inject('liftingWorkPermitService', () => new LiftingWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const liftingWorkPermit: Ref<ILiftingWorkPermit> = ref(new LiftingWorkPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLiftingWorkPermit = async liftingWorkPermitId => {
      try {
        const res = await liftingWorkPermitService().find(liftingWorkPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        liftingWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.liftingWorkPermitId) {
      retrieveLiftingWorkPermit(route.params.liftingWorkPermitId);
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
      liftingPlanNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      loadDescription: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      loadWeightTons: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      liftingEquipment: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      equipmentInspectionValid: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      operatorQualified: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      riggingInspected: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      groundBearingChecked: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      exclusionZoneEstablished: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      signalPersonName: {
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
    const v$ = useVuelidate(validationRules, liftingWorkPermit as any);
    v$.value.$validate();

    return {
      liftingWorkPermitService,
      alertService,
      liftingWorkPermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: liftingWorkPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.liftingWorkPermit.id) {
        this.liftingWorkPermitService()
          .update(this.liftingWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.liftingWorkPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.liftingWorkPermitService()
          .create(this.liftingWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.liftingWorkPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

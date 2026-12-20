import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ConfinedSpacePermit, type IConfinedSpacePermit } from '@/shared/model/confined-space-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import ConfinedSpacePermitService from './confined-space-permit.service';

export default defineComponent({
  name: 'ConfinedSpacePermitUpdate',
  setup() {
    const confinedSpacePermitService = inject('confinedSpacePermitService', () => new ConfinedSpacePermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const confinedSpacePermit: Ref<IConfinedSpacePermit> = ref(new ConfinedSpacePermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveConfinedSpacePermit = async confinedSpacePermitId => {
      try {
        const res = await confinedSpacePermitService().find(confinedSpacePermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        confinedSpacePermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.confinedSpacePermitId) {
      retrieveConfinedSpacePermit(route.params.confinedSpacePermitId);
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
      spaceDescription: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      oxygenPercent: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      combustibleGasPercentLEL: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      toxicGasPpm: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      ventilationProvided: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      attendantName: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      rescuePlan: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      isolationVerified: {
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
    const v$ = useVuelidate(validationRules, confinedSpacePermit as any);
    v$.value.$validate();

    return {
      confinedSpacePermitService,
      alertService,
      confinedSpacePermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: confinedSpacePermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.confinedSpacePermit.id) {
        this.confinedSpacePermitService()
          .update(this.confinedSpacePermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.confinedSpacePermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.confinedSpacePermitService()
          .create(this.confinedSpacePermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.confinedSpacePermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

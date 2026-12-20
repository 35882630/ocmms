import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ExcavationPermit, type IExcavationPermit } from '@/shared/model/excavation-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import ExcavationPermitService from './excavation-permit.service';

export default defineComponent({
  name: 'ExcavationPermitUpdate',
  setup() {
    const excavationPermitService = inject('excavationPermitService', () => new ExcavationPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const excavationPermit: Ref<IExcavationPermit> = ref(new ExcavationPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveExcavationPermit = async excavationPermitId => {
      try {
        const res = await excavationPermitService().find(excavationPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        excavationPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.excavationPermitId) {
      retrieveExcavationPermit(route.params.excavationPermitId);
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
      depthMeters: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      soilType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      undergroundUtilitiesLocated: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      shoringRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      shoringInstalled: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      barricadesInstalled: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      permitToDigObtained: {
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
    const v$ = useVuelidate(validationRules, excavationPermit as any);
    v$.value.$validate();

    return {
      excavationPermitService,
      alertService,
      excavationPermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: excavationPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.excavationPermit.id) {
        this.excavationPermitService()
          .update(this.excavationPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.excavationPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.excavationPermitService()
          .create(this.excavationPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.excavationPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

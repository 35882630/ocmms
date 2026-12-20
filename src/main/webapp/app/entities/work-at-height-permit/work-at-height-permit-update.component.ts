import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IWorkAtHeightPermit, WorkAtHeightPermit } from '@/shared/model/work-at-height-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import WorkAtHeightPermitService from './work-at-height-permit.service';

export default defineComponent({
  name: 'WorkAtHeightPermitUpdate',
  setup() {
    const workAtHeightPermitService = inject('workAtHeightPermitService', () => new WorkAtHeightPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workAtHeightPermit: Ref<IWorkAtHeightPermit> = ref(new WorkAtHeightPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkAtHeightPermit = async workAtHeightPermitId => {
      try {
        const res = await workAtHeightPermitService().find(workAtHeightPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workAtHeightPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workAtHeightPermitId) {
      retrieveWorkAtHeightPermit(route.params.workAtHeightPermitId);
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
      workHeightMeters: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      fallProtectionRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      fallProtectionInspected: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      scaffoldUsed: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      scaffoldInspectionValid: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      rescuePlan: {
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
    const v$ = useVuelidate(validationRules, workAtHeightPermit as any);
    v$.value.$validate();

    return {
      workAtHeightPermitService,
      alertService,
      workAtHeightPermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: workAtHeightPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workAtHeightPermit.id) {
        this.workAtHeightPermitService()
          .update(this.workAtHeightPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workAtHeightPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workAtHeightPermitService()
          .create(this.workAtHeightPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workAtHeightPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

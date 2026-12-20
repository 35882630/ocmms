import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { HotWorkPermit, type IHotWorkPermit } from '@/shared/model/hot-work-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import HotWorkPermitService from './hot-work-permit.service';

export default defineComponent({
  name: 'HotWorkPermitUpdate',
  setup() {
    const hotWorkPermitService = inject('hotWorkPermitService', () => new HotWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const hotWorkPermit: Ref<IHotWorkPermit> = ref(new HotWorkPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveHotWorkPermit = async hotWorkPermitId => {
      try {
        const res = await hotWorkPermitService().find(hotWorkPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        hotWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.hotWorkPermitId) {
      retrieveHotWorkPermit(route.params.hotWorkPermitId);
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
      activityType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      fireWatchRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      fireWatchName: {},
      fireExtinguisherAvailable: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      combustibleMaterialsCleared: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      gasTestRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      gasTestResult: {},
      fireBlanketUsed: {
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
    const v$ = useVuelidate(validationRules, hotWorkPermit as any);
    v$.value.$validate();

    return {
      hotWorkPermitService,
      alertService,
      hotWorkPermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: hotWorkPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.hotWorkPermit.id) {
        this.hotWorkPermitService()
          .update(this.hotWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.hotWorkPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.hotWorkPermitService()
          .create(this.hotWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.hotWorkPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

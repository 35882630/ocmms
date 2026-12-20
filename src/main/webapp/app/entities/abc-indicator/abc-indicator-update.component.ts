import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { AbcIndicator, type IAbcIndicator } from '@/shared/model/abc-indicator.model';

import AbcIndicatorService from './abc-indicator.service';

export default defineComponent({
  name: 'AbcIndicatorUpdate',
  setup() {
    const abcIndicatorService = inject('abcIndicatorService', () => new AbcIndicatorService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const abcIndicator: Ref<IAbcIndicator> = ref(new AbcIndicator());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveAbcIndicator = async abcIndicatorId => {
      try {
        const res = await abcIndicatorService().find(abcIndicatorId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        abcIndicator.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.abcIndicatorId) {
      retrieveAbcIndicator(route.params.abcIndicatorId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      riskLevel: {},
      description: {},
      status: {},
      indicator: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, abcIndicator as any);
    v$.value.$validate();

    return {
      abcIndicatorService,
      alertService,
      abcIndicator,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: abcIndicator }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.abcIndicator.id) {
        this.abcIndicatorService()
          .update(this.abcIndicator)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.abcIndicator.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.abcIndicatorService()
          .create(this.abcIndicator)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.abcIndicator.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

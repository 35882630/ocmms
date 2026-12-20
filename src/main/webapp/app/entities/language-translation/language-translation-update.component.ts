import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ILanguageTranslation, LanguageTranslation } from '@/shared/model/language-translation.model';

import LanguageTranslationService from './language-translation.service';

export default defineComponent({
  name: 'LanguageTranslationUpdate',
  setup() {
    const languageTranslationService = inject('languageTranslationService', () => new LanguageTranslationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const languageTranslation: Ref<ILanguageTranslation> = ref(new LanguageTranslation());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLanguageTranslation = async languageTranslationId => {
      try {
        const res = await languageTranslationService().find(languageTranslationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        languageTranslation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.languageTranslationId) {
      retrieveLanguageTranslation(route.params.languageTranslationId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      ket: {},
      key: {},
      zh: {},
      en: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, languageTranslation as any);
    v$.value.$validate();

    return {
      languageTranslationService,
      alertService,
      languageTranslation,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: languageTranslation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.languageTranslation.id) {
        this.languageTranslationService()
          .update(this.languageTranslation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.languageTranslation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.languageTranslationService()
          .create(this.languageTranslation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.languageTranslation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

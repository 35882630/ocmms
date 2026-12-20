import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILanguageTranslation } from '@/shared/model/language-translation.model';

import LanguageTranslationService from './language-translation.service';

export default defineComponent({
  name: 'LanguageTranslationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const languageTranslationService = inject('languageTranslationService', () => new LanguageTranslationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const languageTranslation: Ref<ILanguageTranslation> = ref({});

    const retrieveLanguageTranslation = async languageTranslationId => {
      try {
        const res = await languageTranslationService().find(languageTranslationId);
        languageTranslation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.languageTranslationId) {
      retrieveLanguageTranslation(route.params.languageTranslationId);
    }

    return {
      ...dateFormat,
      languageTranslation,

      previousState,
      t$: useI18n().t,
    };
  },
});

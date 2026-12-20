import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOtTagConfiguration } from '@/shared/model/ot-tag-configuration.model';

import OtTagConfigurationService from './ot-tag-configuration.service';

export default defineComponent({
  name: 'OtTagConfigurationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const otTagConfigurationService = inject('otTagConfigurationService', () => new OtTagConfigurationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const otTagConfiguration: Ref<IOtTagConfiguration> = ref({});

    const retrieveOtTagConfiguration = async otTagConfigurationId => {
      try {
        const res = await otTagConfigurationService().find(otTagConfigurationId);
        otTagConfiguration.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.otTagConfigurationId) {
      retrieveOtTagConfiguration(route.params.otTagConfigurationId);
    }

    return {
      ...dateFormat,
      otTagConfiguration,

      previousState,
      t$: useI18n().t,
    };
  },
});

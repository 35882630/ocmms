import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IArtemisConfiguration } from '@/shared/model/artemis-configuration.model';

import ArtemisConfigurationService from './artemis-configuration.service';

export default defineComponent({
  name: 'ArtemisConfigurationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const artemisConfigurationService = inject('artemisConfigurationService', () => new ArtemisConfigurationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const artemisConfiguration: Ref<IArtemisConfiguration> = ref({});

    const retrieveArtemisConfiguration = async artemisConfigurationId => {
      try {
        const res = await artemisConfigurationService().find(artemisConfigurationId);
        artemisConfiguration.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.artemisConfigurationId) {
      retrieveArtemisConfiguration(route.params.artemisConfigurationId);
    }

    return {
      ...dateFormat,
      artemisConfiguration,

      previousState,
      t$: useI18n().t,
    };
  },
});

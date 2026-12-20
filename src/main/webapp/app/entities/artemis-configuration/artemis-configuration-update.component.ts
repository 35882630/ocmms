import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ArtemisConfiguration, type IArtemisConfiguration } from '@/shared/model/artemis-configuration.model';

import ArtemisConfigurationService from './artemis-configuration.service';

export default defineComponent({
  name: 'ArtemisConfigurationUpdate',
  setup() {
    const artemisConfigurationService = inject('artemisConfigurationService', () => new ArtemisConfigurationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const artemisConfiguration: Ref<IArtemisConfiguration> = ref(new ArtemisConfiguration());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveArtemisConfiguration = async artemisConfigurationId => {
      try {
        const res = await artemisConfigurationService().find(artemisConfigurationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        artemisConfiguration.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.artemisConfigurationId) {
      retrieveArtemisConfiguration(route.params.artemisConfigurationId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      path: {},
      host: {},
      appKey: {},
      appSecret: {},
      pageSize: {},
      enabled: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, artemisConfiguration as any);
    v$.value.$validate();

    return {
      artemisConfigurationService,
      alertService,
      artemisConfiguration,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: artemisConfiguration }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.artemisConfiguration.id) {
        this.artemisConfigurationService()
          .update(this.artemisConfiguration)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.artemisConfiguration.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.artemisConfigurationService()
          .create(this.artemisConfiguration)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.artemisConfiguration.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

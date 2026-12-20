import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OtDataSourceService from '@/entities/ot-data-source/ot-data-source.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { OtTagType } from '@/shared/model/enumerations/ot-tag-type.model';
import { type IOtDataSource } from '@/shared/model/ot-data-source.model';
import { type IOtTagConfiguration, OtTagConfiguration } from '@/shared/model/ot-tag-configuration.model';

import OtTagConfigurationService from './ot-tag-configuration.service';

export default defineComponent({
  name: 'OtTagConfigurationUpdate',
  setup() {
    const otTagConfigurationService = inject('otTagConfigurationService', () => new OtTagConfigurationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const otTagConfiguration: Ref<IOtTagConfiguration> = ref(new OtTagConfiguration());

    const otDataSourceService = inject('otDataSourceService', () => new OtDataSourceService());

    const otDataSources: Ref<IOtDataSource[]> = ref([]);
    const otTagTypeValues: Ref<string[]> = ref(Object.keys(OtTagType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOtTagConfiguration = async otTagConfigurationId => {
      try {
        const res = await otTagConfigurationService().find(otTagConfigurationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        otTagConfiguration.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.otTagConfigurationId) {
      retrieveOtTagConfiguration(route.params.otTagConfigurationId);
    }

    const initRelationships = () => {
      otDataSourceService()
        .retrieve()
        .then(res => {
          otDataSources.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      tagName: {},
      tagAddress: {},
      tagType: {},
      unit: {},
      gain: {},
      quantity: {},
      valueRange: {},
      description: {},
      singleValue: {},
      capacity: {},
      dataType: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      dataSource: {},
    };
    const v$ = useVuelidate(validationRules, otTagConfiguration as any);
    v$.value.$validate();

    return {
      otTagConfigurationService,
      alertService,
      otTagConfiguration,
      previousState,
      otTagTypeValues,
      isSaving,
      currentLanguage,
      otDataSources,
      v$,
      ...useDateFormat({ entityRef: otTagConfiguration }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.otTagConfiguration.id) {
        this.otTagConfigurationService()
          .update(this.otTagConfiguration)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.otTagConfiguration.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.otTagConfigurationService()
          .create(this.otTagConfiguration)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.otTagConfiguration.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

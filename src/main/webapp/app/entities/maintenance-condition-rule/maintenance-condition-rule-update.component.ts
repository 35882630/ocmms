import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaintenanceStandardService from '@/entities/maintenance-standard/maintenance-standard.service';
import OtTagConfigurationService from '@/entities/ot-tag-configuration/ot-tag-configuration.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { ConditionComparisonOperator } from '@/shared/model/enumerations/condition-comparison-operator.model';
import { type IMaintenanceConditionRule, MaintenanceConditionRule } from '@/shared/model/maintenance-condition-rule.model';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';
import { type IOtTagConfiguration } from '@/shared/model/ot-tag-configuration.model';

import MaintenanceConditionRuleService from './maintenance-condition-rule.service';

export default defineComponent({
  name: 'MaintenanceConditionRuleUpdate',
  setup() {
    const maintenanceConditionRuleService = inject('maintenanceConditionRuleService', () => new MaintenanceConditionRuleService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceConditionRule: Ref<IMaintenanceConditionRule> = ref(new MaintenanceConditionRule());

    const maintenanceStandardService = inject('maintenanceStandardService', () => new MaintenanceStandardService());

    const maintenanceStandards: Ref<IMaintenanceStandard[]> = ref([]);

    const otTagConfigurationService = inject('otTagConfigurationService', () => new OtTagConfigurationService());

    const otTagConfigurations: Ref<IOtTagConfiguration[]> = ref([]);
    const conditionComparisonOperatorValues: Ref<string[]> = ref(Object.keys(ConditionComparisonOperator));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaintenanceConditionRule = async maintenanceConditionRuleId => {
      try {
        const res = await maintenanceConditionRuleService().find(maintenanceConditionRuleId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        maintenanceConditionRule.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceConditionRuleId) {
      retrieveMaintenanceConditionRule(route.params.maintenanceConditionRuleId);
    }

    const initRelationships = () => {
      maintenanceStandardService()
        .retrieve()
        .then(res => {
          maintenanceStandards.value = res.data;
        });
      otTagConfigurationService()
        .retrieve()
        .then(res => {
          otTagConfigurations.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      ruleCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      monitoredParameter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      comparisonOperator: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      thresholdValue: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      upperThresholdValue: {},
      persistenceMinutes: {},
      enabled: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      standard: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      otTagConfiguration: {},
    };
    const v$ = useVuelidate(validationRules, maintenanceConditionRule as any);
    v$.value.$validate();

    return {
      maintenanceConditionRuleService,
      alertService,
      maintenanceConditionRule,
      previousState,
      conditionComparisonOperatorValues,
      isSaving,
      currentLanguage,
      maintenanceStandards,
      otTagConfigurations,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: maintenanceConditionRule }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.maintenanceConditionRule.id) {
        this.maintenanceConditionRuleService()
          .update(this.maintenanceConditionRule)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.maintenanceConditionRule.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.maintenanceConditionRuleService()
          .create(this.maintenanceConditionRule)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.maintenanceConditionRule.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

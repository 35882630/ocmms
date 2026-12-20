import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceConditionRule } from '@/shared/model/maintenance-condition-rule.model';

import MaintenanceConditionRuleService from './maintenance-condition-rule.service';

export default defineComponent({
  name: 'MaintenanceConditionRuleDetails',
  setup() {
    const dateFormat = useDateFormat();
    const maintenanceConditionRuleService = inject('maintenanceConditionRuleService', () => new MaintenanceConditionRuleService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const maintenanceConditionRule: Ref<IMaintenanceConditionRule> = ref({});

    const retrieveMaintenanceConditionRule = async maintenanceConditionRuleId => {
      try {
        const res = await maintenanceConditionRuleService().find(maintenanceConditionRuleId);
        maintenanceConditionRule.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceConditionRuleId) {
      retrieveMaintenanceConditionRule(route.params.maintenanceConditionRuleId);
    }

    return {
      ...dateFormat,
      maintenanceConditionRule,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

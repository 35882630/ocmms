import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceConditionRule } from '@/shared/model/maintenance-condition-rule.model';

import MaintenanceConditionRuleService from './maintenance-condition-rule.service';

export default defineComponent({
  name: 'MaintenanceConditionRule',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const maintenanceConditionRuleService = inject('maintenanceConditionRuleService', () => new MaintenanceConditionRuleService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceConditionRules: Ref<IMaintenanceConditionRule[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaintenanceConditionRules = async () => {
      isFetching.value = true;
      try {
        const res = await maintenanceConditionRuleService().retrieve();
        maintenanceConditionRules.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaintenanceConditionRules();
    };

    onMounted(async () => {
      await retrieveMaintenanceConditionRules();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaintenanceConditionRule) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaintenanceConditionRule = async () => {
      try {
        await maintenanceConditionRuleService().delete(removeId.value);
        const message = t$('ocmmsApp.maintenanceConditionRule.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaintenanceConditionRules();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      maintenanceConditionRules,
      handleSyncList,
      isFetching,
      retrieveMaintenanceConditionRules,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaintenanceConditionRule,
      t$,
      ...dataUtils,
    };
  },
});

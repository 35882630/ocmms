import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProcessAlarmDefinition } from '@/shared/model/process-alarm-definition.model';

import ProcessAlarmDefinitionService from './process-alarm-definition.service';

export default defineComponent({
  name: 'ProcessAlarmDefinitionDetails',
  setup() {
    const dateFormat = useDateFormat();
    const processAlarmDefinitionService = inject('processAlarmDefinitionService', () => new ProcessAlarmDefinitionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const processAlarmDefinition: Ref<IProcessAlarmDefinition> = ref({});

    const retrieveProcessAlarmDefinition = async processAlarmDefinitionId => {
      try {
        const res = await processAlarmDefinitionService().find(processAlarmDefinitionId);
        processAlarmDefinition.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.processAlarmDefinitionId) {
      retrieveProcessAlarmDefinition(route.params.processAlarmDefinitionId);
    }

    return {
      ...dateFormat,
      processAlarmDefinition,

      previousState,
      t$: useI18n().t,
    };
  },
});

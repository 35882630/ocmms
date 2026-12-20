import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProcessAlarmChangeLog } from '@/shared/model/process-alarm-change-log.model';

import ProcessAlarmChangeLogService from './process-alarm-change-log.service';

export default defineComponent({
  name: 'ProcessAlarmChangeLogDetails',
  setup() {
    const dateFormat = useDateFormat();
    const processAlarmChangeLogService = inject('processAlarmChangeLogService', () => new ProcessAlarmChangeLogService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const processAlarmChangeLog: Ref<IProcessAlarmChangeLog> = ref({});

    const retrieveProcessAlarmChangeLog = async processAlarmChangeLogId => {
      try {
        const res = await processAlarmChangeLogService().find(processAlarmChangeLogId);
        processAlarmChangeLog.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.processAlarmChangeLogId) {
      retrieveProcessAlarmChangeLog(route.params.processAlarmChangeLogId);
    }

    return {
      ...dateFormat,
      processAlarmChangeLog,

      previousState,
      t$: useI18n().t,
    };
  },
});

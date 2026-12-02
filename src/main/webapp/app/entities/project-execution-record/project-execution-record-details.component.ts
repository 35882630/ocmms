import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IProjectExecutionRecord } from '@/shared/model/project-execution-record.model';

import ProjectExecutionRecordService from './project-execution-record.service';

export default defineComponent({
  name: 'ProjectExecutionRecordDetails',
  setup() {
    const dateFormat = useDateFormat();
    const projectExecutionRecordService = inject('projectExecutionRecordService', () => new ProjectExecutionRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const projectExecutionRecord: Ref<IProjectExecutionRecord> = ref({});

    const retrieveProjectExecutionRecord = async projectExecutionRecordId => {
      try {
        const res = await projectExecutionRecordService().find(projectExecutionRecordId);
        projectExecutionRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectExecutionRecordId) {
      retrieveProjectExecutionRecord(route.params.projectExecutionRecordId);
    }

    return {
      ...dateFormat,
      projectExecutionRecord,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

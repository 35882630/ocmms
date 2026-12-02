import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProjectCostRecord } from '@/shared/model/project-cost-record.model';

import ProjectCostRecordService from './project-cost-record.service';

export default defineComponent({
  name: 'ProjectCostRecordDetails',
  setup() {
    const dateFormat = useDateFormat();
    const projectCostRecordService = inject('projectCostRecordService', () => new ProjectCostRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const projectCostRecord: Ref<IProjectCostRecord> = ref({});

    const retrieveProjectCostRecord = async projectCostRecordId => {
      try {
        const res = await projectCostRecordService().find(projectCostRecordId);
        projectCostRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectCostRecordId) {
      retrieveProjectCostRecord(route.params.projectCostRecordId);
    }

    return {
      ...dateFormat,
      projectCostRecord,

      previousState,
      t$: useI18n().t,
    };
  },
});

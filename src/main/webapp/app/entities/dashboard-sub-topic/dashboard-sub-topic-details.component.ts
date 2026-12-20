import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';

import DashboardSubTopicService from './dashboard-sub-topic.service';

export default defineComponent({
  name: 'DashboardSubTopicDetails',
  setup() {
    const dateFormat = useDateFormat();
    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const dashboardSubTopic: Ref<IDashboardSubTopic> = ref({});

    const retrieveDashboardSubTopic = async dashboardSubTopicId => {
      try {
        const res = await dashboardSubTopicService().find(dashboardSubTopicId);
        dashboardSubTopic.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardSubTopicId) {
      retrieveDashboardSubTopic(route.params.dashboardSubTopicId);
    }

    return {
      ...dateFormat,
      dashboardSubTopic,

      previousState,
      t$: useI18n().t,
    };
  },
});

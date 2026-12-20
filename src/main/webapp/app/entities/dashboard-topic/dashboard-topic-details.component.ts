import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDashboardTopic } from '@/shared/model/dashboard-topic.model';

import DashboardTopicService from './dashboard-topic.service';

export default defineComponent({
  name: 'DashboardTopicDetails',
  setup() {
    const dateFormat = useDateFormat();
    const dashboardTopicService = inject('dashboardTopicService', () => new DashboardTopicService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const dashboardTopic: Ref<IDashboardTopic> = ref({});

    const retrieveDashboardTopic = async dashboardTopicId => {
      try {
        const res = await dashboardTopicService().find(dashboardTopicId);
        dashboardTopic.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardTopicId) {
      retrieveDashboardTopic(route.params.dashboardTopicId);
    }

    return {
      ...dateFormat,
      dashboardTopic,

      previousState,
      t$: useI18n().t,
    };
  },
});

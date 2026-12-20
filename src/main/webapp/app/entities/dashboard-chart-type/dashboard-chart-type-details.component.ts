import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDashboardChartType } from '@/shared/model/dashboard-chart-type.model';

import DashboardChartTypeService from './dashboard-chart-type.service';

export default defineComponent({
  name: 'DashboardChartTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const dashboardChartTypeService = inject('dashboardChartTypeService', () => new DashboardChartTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const dashboardChartType: Ref<IDashboardChartType> = ref({});

    const retrieveDashboardChartType = async dashboardChartTypeId => {
      try {
        const res = await dashboardChartTypeService().find(dashboardChartTypeId);
        dashboardChartType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardChartTypeId) {
      retrieveDashboardChartType(route.params.dashboardChartTypeId);
    }

    return {
      ...dateFormat,
      dashboardChartType,

      previousState,
      t$: useI18n().t,
    };
  },
});

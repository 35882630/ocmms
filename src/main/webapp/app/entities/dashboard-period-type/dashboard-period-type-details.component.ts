import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDashboardPeriodType } from '@/shared/model/dashboard-period-type.model';

import DashboardPeriodTypeService from './dashboard-period-type.service';

export default defineComponent({
  name: 'DashboardPeriodTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const dashboardPeriodTypeService = inject('dashboardPeriodTypeService', () => new DashboardPeriodTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const dashboardPeriodType: Ref<IDashboardPeriodType> = ref({});

    const retrieveDashboardPeriodType = async dashboardPeriodTypeId => {
      try {
        const res = await dashboardPeriodTypeService().find(dashboardPeriodTypeId);
        dashboardPeriodType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardPeriodTypeId) {
      retrieveDashboardPeriodType(route.params.dashboardPeriodTypeId);
    }

    return {
      ...dateFormat,
      dashboardPeriodType,

      previousState,
      t$: useI18n().t,
    };
  },
});

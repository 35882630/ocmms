import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDashboardCarousel } from '@/shared/model/dashboard-carousel.model';

import DashboardCarouselService from './dashboard-carousel.service';

export default defineComponent({
  name: 'DashboardCarouselDetails',
  setup() {
    const dateFormat = useDateFormat();
    const dashboardCarouselService = inject('dashboardCarouselService', () => new DashboardCarouselService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const dashboardCarousel: Ref<IDashboardCarousel> = ref({});

    const retrieveDashboardCarousel = async dashboardCarouselId => {
      try {
        const res = await dashboardCarouselService().find(dashboardCarouselId);
        dashboardCarousel.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardCarouselId) {
      retrieveDashboardCarousel(route.params.dashboardCarouselId);
    }

    return {
      ...dateFormat,
      dashboardCarousel,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DashboardCarousel, type IDashboardCarousel } from '@/shared/model/dashboard-carousel.model';

import DashboardCarouselService from './dashboard-carousel.service';

export default defineComponent({
  name: 'DashboardCarouselUpdate',
  setup() {
    const dashboardCarouselService = inject('dashboardCarouselService', () => new DashboardCarouselService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dashboardCarousel: Ref<IDashboardCarousel> = ref(new DashboardCarousel());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDashboardCarousel = async dashboardCarouselId => {
      try {
        const res = await dashboardCarouselService().find(dashboardCarouselId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        dashboardCarousel.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardCarouselId) {
      retrieveDashboardCarousel(route.params.dashboardCarouselId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      intervalSeconds: {},
      itemOrder: {},
      route: {},
      cronExpression: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, dashboardCarousel as any);
    v$.value.$validate();

    return {
      dashboardCarouselService,
      alertService,
      dashboardCarousel,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: dashboardCarousel }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.dashboardCarousel.id) {
        this.dashboardCarouselService()
          .update(this.dashboardCarousel)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.dashboardCarousel.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.dashboardCarouselService()
          .create(this.dashboardCarousel)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.dashboardCarousel.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

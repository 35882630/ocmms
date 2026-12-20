import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DashboardChartType, type IDashboardChartType } from '@/shared/model/dashboard-chart-type.model';

import DashboardChartTypeService from './dashboard-chart-type.service';

export default defineComponent({
  name: 'DashboardChartTypeUpdate',
  setup() {
    const dashboardChartTypeService = inject('dashboardChartTypeService', () => new DashboardChartTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dashboardChartType: Ref<IDashboardChartType> = ref(new DashboardChartType());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDashboardChartType = async dashboardChartTypeId => {
      try {
        const res = await dashboardChartTypeService().find(dashboardChartTypeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        dashboardChartType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardChartTypeId) {
      retrieveDashboardChartType(route.params.dashboardChartTypeId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, dashboardChartType as any);
    v$.value.$validate();

    return {
      dashboardChartTypeService,
      alertService,
      dashboardChartType,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: dashboardChartType }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.dashboardChartType.id) {
        this.dashboardChartTypeService()
          .update(this.dashboardChartType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.dashboardChartType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.dashboardChartTypeService()
          .create(this.dashboardChartType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.dashboardChartType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

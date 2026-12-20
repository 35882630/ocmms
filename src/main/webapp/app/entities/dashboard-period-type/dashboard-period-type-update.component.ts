import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DashboardPeriodType, type IDashboardPeriodType } from '@/shared/model/dashboard-period-type.model';

import DashboardPeriodTypeService from './dashboard-period-type.service';

export default defineComponent({
  name: 'DashboardPeriodTypeUpdate',
  setup() {
    const dashboardPeriodTypeService = inject('dashboardPeriodTypeService', () => new DashboardPeriodTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dashboardPeriodType: Ref<IDashboardPeriodType> = ref(new DashboardPeriodType());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDashboardPeriodType = async dashboardPeriodTypeId => {
      try {
        const res = await dashboardPeriodTypeService().find(dashboardPeriodTypeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        dashboardPeriodType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardPeriodTypeId) {
      retrieveDashboardPeriodType(route.params.dashboardPeriodTypeId);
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
    const v$ = useVuelidate(validationRules, dashboardPeriodType as any);
    v$.value.$validate();

    return {
      dashboardPeriodTypeService,
      alertService,
      dashboardPeriodType,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: dashboardPeriodType }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.dashboardPeriodType.id) {
        this.dashboardPeriodTypeService()
          .update(this.dashboardPeriodType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.dashboardPeriodType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.dashboardPeriodTypeService()
          .create(this.dashboardPeriodType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.dashboardPeriodType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

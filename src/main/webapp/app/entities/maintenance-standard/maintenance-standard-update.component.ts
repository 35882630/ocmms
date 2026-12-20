import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { MaintenanceIntervalUnit } from '@/shared/model/enumerations/maintenance-interval-unit.model';
import { MaintenanceStandardStatus } from '@/shared/model/enumerations/maintenance-standard-status.model';
import { MaintenanceStrategy } from '@/shared/model/enumerations/maintenance-strategy.model';
import { type IMaintenanceStandard, MaintenanceStandard } from '@/shared/model/maintenance-standard.model';

import MaintenanceStandardService from './maintenance-standard.service';

export default defineComponent({
  name: 'MaintenanceStandardUpdate',
  setup() {
    const maintenanceStandardService = inject('maintenanceStandardService', () => new MaintenanceStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceStandard: Ref<IMaintenanceStandard> = ref(new MaintenanceStandard());
    const maintenanceStrategyValues: Ref<string[]> = ref(Object.keys(MaintenanceStrategy));
    const maintenanceStandardStatusValues: Ref<string[]> = ref(Object.keys(MaintenanceStandardStatus));
    const maintenanceIntervalUnitValues: Ref<string[]> = ref(Object.keys(MaintenanceIntervalUnit));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaintenanceStandard = async maintenanceStandardId => {
      try {
        const res = await maintenanceStandardService().find(maintenanceStandardId);
        res.approvedAt = new Date(res.approvedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        maintenanceStandard.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceStandardId) {
      retrieveMaintenanceStandard(route.params.maintenanceStandardId);
    }

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      standardCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      version: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      strategy: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      intervalValue: {},
      intervalUnit: {},
      recommendedAction: {},
      validFrom: {},
      validTo: {},
      approvedAt: {},
      notes: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, maintenanceStandard as any);
    v$.value.$validate();

    return {
      maintenanceStandardService,
      alertService,
      maintenanceStandard,
      previousState,
      maintenanceStrategyValues,
      maintenanceStandardStatusValues,
      maintenanceIntervalUnitValues,
      isSaving,
      currentLanguage,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: maintenanceStandard }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.maintenanceStandard.id) {
        this.maintenanceStandardService()
          .update(this.maintenanceStandard)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.maintenanceStandard.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.maintenanceStandardService()
          .create(this.maintenanceStandard)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.maintenanceStandard.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

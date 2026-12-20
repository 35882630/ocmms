import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { MaintenanceIntervalUnit } from '@/shared/model/enumerations/maintenance-interval-unit.model';
import { MaintenanceStandardStatus } from '@/shared/model/enumerations/maintenance-standard-status.model';
import { type IInspectionStandard, InspectionStandard } from '@/shared/model/inspection-standard.model';

import InspectionStandardService from './inspection-standard.service';

export default defineComponent({
  name: 'InspectionStandardUpdate',
  setup() {
    const inspectionStandardService = inject('inspectionStandardService', () => new InspectionStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const inspectionStandard: Ref<IInspectionStandard> = ref(new InspectionStandard());
    const maintenanceStandardStatusValues: Ref<string[]> = ref(Object.keys(MaintenanceStandardStatus));
    const maintenanceIntervalUnitValues: Ref<string[]> = ref(Object.keys(MaintenanceIntervalUnit));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveInspectionStandard = async inspectionStandardId => {
      try {
        const res = await inspectionStandardService().find(inspectionStandardId);
        res.approvedAt = new Date(res.approvedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        inspectionStandard.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.inspectionStandardId) {
      retrieveInspectionStandard(route.params.inspectionStandardId);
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
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      frequencyValue: {},
      frequencyUnit: {},
      validFrom: {},
      validTo: {},
      approvedAt: {},
      notes: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, inspectionStandard as any);
    v$.value.$validate();

    return {
      inspectionStandardService,
      alertService,
      inspectionStandard,
      previousState,
      maintenanceStandardStatusValues,
      maintenanceIntervalUnitValues,
      isSaving,
      currentLanguage,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: inspectionStandard }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.inspectionStandard.id) {
        this.inspectionStandardService()
          .update(this.inspectionStandard)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.inspectionStandard.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.inspectionStandardService()
          .create(this.inspectionStandard)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.inspectionStandard.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

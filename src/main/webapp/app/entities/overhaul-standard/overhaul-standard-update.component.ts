import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { MaintenanceStandardStatus } from '@/shared/model/enumerations/maintenance-standard-status.model';
import { type IOverhaulStandard, OverhaulStandard } from '@/shared/model/overhaul-standard.model';

import OverhaulStandardService from './overhaul-standard.service';

export default defineComponent({
  name: 'OverhaulStandardUpdate',
  setup() {
    const overhaulStandardService = inject('overhaulStandardService', () => new OverhaulStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const overhaulStandard: Ref<IOverhaulStandard> = ref(new OverhaulStandard());
    const maintenanceStandardStatusValues: Ref<string[]> = ref(Object.keys(MaintenanceStandardStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOverhaulStandard = async overhaulStandardId => {
      try {
        const res = await overhaulStandardService().find(overhaulStandardId);
        res.approvedAt = new Date(res.approvedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        overhaulStandard.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.overhaulStandardId) {
      retrieveOverhaulStandard(route.params.overhaulStandardId);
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
      scope: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      acceptanceCriteria: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      safetyRequirements: {},
      estimatedDurationHours: {},
      validFrom: {},
      validTo: {},
      approvedAt: {},
      notes: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, overhaulStandard as any);
    v$.value.$validate();

    return {
      overhaulStandardService,
      alertService,
      overhaulStandard,
      previousState,
      maintenanceStandardStatusValues,
      isSaving,
      currentLanguage,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: overhaulStandard }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.overhaulStandard.id) {
        this.overhaulStandardService()
          .update(this.overhaulStandard)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.overhaulStandard.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.overhaulStandardService()
          .create(this.overhaulStandard)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.overhaulStandard.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

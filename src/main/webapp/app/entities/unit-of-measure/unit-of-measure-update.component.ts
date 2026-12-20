import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IUnitOfMeasure, UnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import UnitOfMeasureService from './unit-of-measure.service';

export default defineComponent({
  name: 'UnitOfMeasureUpdate',
  setup() {
    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const unitOfMeasure: Ref<IUnitOfMeasure> = ref(new UnitOfMeasure());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveUnitOfMeasure = async unitOfMeasureId => {
      try {
        const res = await unitOfMeasureService().find(unitOfMeasureId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        unitOfMeasure.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.unitOfMeasureId) {
      retrieveUnitOfMeasure(route.params.unitOfMeasureId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      symbol: {},
      unit: {},
      system: {},
      type: {},
      description: {},
      measurement: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, unitOfMeasure as any);
    v$.value.$validate();

    return {
      unitOfMeasureService,
      alertService,
      unitOfMeasure,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: unitOfMeasure }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.unitOfMeasure.id) {
        this.unitOfMeasureService()
          .update(this.unitOfMeasure)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.unitOfMeasure.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.unitOfMeasureService()
          .create(this.unitOfMeasure)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.unitOfMeasure.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

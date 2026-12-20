import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialStockReconciliation, MaterialStockReconciliation } from '@/shared/model/material-stock-reconciliation.model';

import MaterialStockReconciliationService from './material-stock-reconciliation.service';

export default defineComponent({
  name: 'MaterialStockReconciliationUpdate',
  setup() {
    const materialStockReconciliationService = inject('materialStockReconciliationService', () => new MaterialStockReconciliationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockReconciliation: Ref<IMaterialStockReconciliation> = ref(new MaterialStockReconciliation());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialStockReconciliation = async materialStockReconciliationId => {
      try {
        const res = await materialStockReconciliationService().find(materialStockReconciliationId);
        res.reconciledAt = new Date(res.reconciledAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialStockReconciliation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockReconciliationId) {
      retrieveMaterialStockReconciliation(route.params.materialStockReconciliationId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      entityType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      entityId: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      previousValueKnown: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      previousQuantity: {},
      quantity: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      reconciledBy: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      reconciledAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, materialStockReconciliation as any);
    v$.value.$validate();

    return {
      materialStockReconciliationService,
      alertService,
      materialStockReconciliation,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: materialStockReconciliation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialStockReconciliation.id) {
        this.materialStockReconciliationService()
          .update(this.materialStockReconciliation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialStockReconciliation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialStockReconciliationService()
          .create(this.materialStockReconciliation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialStockReconciliation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

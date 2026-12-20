import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IPurchaseRequestCategory, PurchaseRequestCategory } from '@/shared/model/purchase-request-category.model';

import PurchaseRequestCategoryService from './purchase-request-category.service';

export default defineComponent({
  name: 'PurchaseRequestCategoryUpdate',
  setup() {
    const purchaseRequestCategoryService = inject('purchaseRequestCategoryService', () => new PurchaseRequestCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const purchaseRequestCategory: Ref<IPurchaseRequestCategory> = ref(new PurchaseRequestCategory());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrievePurchaseRequestCategory = async purchaseRequestCategoryId => {
      try {
        const res = await purchaseRequestCategoryService().find(purchaseRequestCategoryId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        purchaseRequestCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.purchaseRequestCategoryId) {
      retrievePurchaseRequestCategory(route.params.purchaseRequestCategoryId);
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
    const v$ = useVuelidate(validationRules, purchaseRequestCategory as any);
    v$.value.$validate();

    return {
      purchaseRequestCategoryService,
      alertService,
      purchaseRequestCategory,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: purchaseRequestCategory }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.purchaseRequestCategory.id) {
        this.purchaseRequestCategoryService()
          .update(this.purchaseRequestCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.purchaseRequestCategory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.purchaseRequestCategoryService()
          .create(this.purchaseRequestCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.purchaseRequestCategory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

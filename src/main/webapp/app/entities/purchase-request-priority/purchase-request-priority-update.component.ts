import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IPurchaseRequestPriority, PurchaseRequestPriority } from '@/shared/model/purchase-request-priority.model';

import PurchaseRequestPriorityService from './purchase-request-priority.service';

export default defineComponent({
  name: 'PurchaseRequestPriorityUpdate',
  setup() {
    const purchaseRequestPriorityService = inject('purchaseRequestPriorityService', () => new PurchaseRequestPriorityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const purchaseRequestPriority: Ref<IPurchaseRequestPriority> = ref(new PurchaseRequestPriority());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrievePurchaseRequestPriority = async purchaseRequestPriorityId => {
      try {
        const res = await purchaseRequestPriorityService().find(purchaseRequestPriorityId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        purchaseRequestPriority.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.purchaseRequestPriorityId) {
      retrievePurchaseRequestPriority(route.params.purchaseRequestPriorityId);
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
    const v$ = useVuelidate(validationRules, purchaseRequestPriority as any);
    v$.value.$validate();

    return {
      purchaseRequestPriorityService,
      alertService,
      purchaseRequestPriority,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: purchaseRequestPriority }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.purchaseRequestPriority.id) {
        this.purchaseRequestPriorityService()
          .update(this.purchaseRequestPriority)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.purchaseRequestPriority.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.purchaseRequestPriorityService()
          .create(this.purchaseRequestPriority)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.purchaseRequestPriority.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

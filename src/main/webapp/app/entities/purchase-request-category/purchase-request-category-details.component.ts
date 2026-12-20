import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IPurchaseRequestCategory } from '@/shared/model/purchase-request-category.model';

import PurchaseRequestCategoryService from './purchase-request-category.service';

export default defineComponent({
  name: 'PurchaseRequestCategoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const purchaseRequestCategoryService = inject('purchaseRequestCategoryService', () => new PurchaseRequestCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const purchaseRequestCategory: Ref<IPurchaseRequestCategory> = ref({});

    const retrievePurchaseRequestCategory = async purchaseRequestCategoryId => {
      try {
        const res = await purchaseRequestCategoryService().find(purchaseRequestCategoryId);
        purchaseRequestCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.purchaseRequestCategoryId) {
      retrievePurchaseRequestCategory(route.params.purchaseRequestCategoryId);
    }

    return {
      ...dateFormat,
      purchaseRequestCategory,

      previousState,
      t$: useI18n().t,
    };
  },
});

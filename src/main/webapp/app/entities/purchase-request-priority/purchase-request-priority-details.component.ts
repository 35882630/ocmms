import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IPurchaseRequestPriority } from '@/shared/model/purchase-request-priority.model';

import PurchaseRequestPriorityService from './purchase-request-priority.service';

export default defineComponent({
  name: 'PurchaseRequestPriorityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const purchaseRequestPriorityService = inject('purchaseRequestPriorityService', () => new PurchaseRequestPriorityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const purchaseRequestPriority: Ref<IPurchaseRequestPriority> = ref({});

    const retrievePurchaseRequestPriority = async purchaseRequestPriorityId => {
      try {
        const res = await purchaseRequestPriorityService().find(purchaseRequestPriorityId);
        purchaseRequestPriority.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.purchaseRequestPriorityId) {
      retrievePurchaseRequestPriority(route.params.purchaseRequestPriorityId);
    }

    return {
      ...dateFormat,
      purchaseRequestPriority,

      previousState,
      t$: useI18n().t,
    };
  },
});

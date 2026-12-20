import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProcessOrder } from '@/shared/model/process-order.model';

import ProcessOrderService from './process-order.service';

export default defineComponent({
  name: 'ProcessOrderDetails',
  setup() {
    const dateFormat = useDateFormat();
    const processOrderService = inject('processOrderService', () => new ProcessOrderService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const processOrder: Ref<IProcessOrder> = ref({});

    const retrieveProcessOrder = async processOrderId => {
      try {
        const res = await processOrderService().find(processOrderId);
        processOrder.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.processOrderId) {
      retrieveProcessOrder(route.params.processOrderId);
    }

    return {
      ...dateFormat,
      processOrder,

      previousState,
      t$: useI18n().t,
    };
  },
});

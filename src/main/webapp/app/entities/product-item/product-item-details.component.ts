import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProductItem } from '@/shared/model/product-item.model';

import ProductItemService from './product-item.service';

export default defineComponent({
  name: 'ProductItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const productItemService = inject('productItemService', () => new ProductItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const productItem: Ref<IProductItem> = ref({});

    const retrieveProductItem = async productItemId => {
      try {
        const res = await productItemService().find(productItemId);
        productItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productItemId) {
      retrieveProductItem(route.params.productItemId);
    }

    return {
      ...dateFormat,
      productItem,

      previousState,
      t$: useI18n().t,
    };
  },
});

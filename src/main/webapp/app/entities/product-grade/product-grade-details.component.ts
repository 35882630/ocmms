import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProductGrade } from '@/shared/model/product-grade.model';

import ProductGradeService from './product-grade.service';

export default defineComponent({
  name: 'ProductGradeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const productGradeService = inject('productGradeService', () => new ProductGradeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const productGrade: Ref<IProductGrade> = ref({});

    const retrieveProductGrade = async productGradeId => {
      try {
        const res = await productGradeService().find(productGradeId);
        productGrade.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productGradeId) {
      retrieveProductGrade(route.params.productGradeId);
    }

    return {
      ...dateFormat,
      productGrade,

      previousState,
      t$: useI18n().t,
    };
  },
});

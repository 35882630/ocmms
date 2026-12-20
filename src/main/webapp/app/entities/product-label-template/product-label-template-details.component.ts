import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IProductLabelTemplate } from '@/shared/model/product-label-template.model';

import ProductLabelTemplateService from './product-label-template.service';

export default defineComponent({
  name: 'ProductLabelTemplateDetails',
  setup() {
    const dateFormat = useDateFormat();
    const productLabelTemplateService = inject('productLabelTemplateService', () => new ProductLabelTemplateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const productLabelTemplate: Ref<IProductLabelTemplate> = ref({});

    const retrieveProductLabelTemplate = async productLabelTemplateId => {
      try {
        const res = await productLabelTemplateService().find(productLabelTemplateId);
        productLabelTemplate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productLabelTemplateId) {
      retrieveProductLabelTemplate(route.params.productLabelTemplateId);
    }

    return {
      ...dateFormat,
      productLabelTemplate,

      previousState,
      t$: useI18n().t,
    };
  },
});

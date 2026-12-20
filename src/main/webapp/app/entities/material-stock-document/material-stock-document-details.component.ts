import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockDocument } from '@/shared/model/material-stock-document.model';

import MaterialStockDocumentService from './material-stock-document.service';

export default defineComponent({
  name: 'MaterialStockDocumentDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialStockDocumentService = inject('materialStockDocumentService', () => new MaterialStockDocumentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialStockDocument: Ref<IMaterialStockDocument> = ref({});

    const retrieveMaterialStockDocument = async materialStockDocumentId => {
      try {
        const res = await materialStockDocumentService().find(materialStockDocumentId);
        materialStockDocument.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockDocumentId) {
      retrieveMaterialStockDocument(route.params.materialStockDocumentId);
    }

    return {
      ...dateFormat,
      materialStockDocument,

      previousState,
      t$: useI18n().t,
    };
  },
});

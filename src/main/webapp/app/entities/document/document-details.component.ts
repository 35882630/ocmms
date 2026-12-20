import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDocument } from '@/shared/model/document.model';

import DocumentService from './document.service';

export default defineComponent({
  name: 'DocumentDetails',
  setup() {
    const dateFormat = useDateFormat();
    const documentService = inject('documentService', () => new DocumentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const document: Ref<IDocument> = ref({});

    const retrieveDocument = async documentId => {
      try {
        const res = await documentService().find(documentId);
        document.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentId) {
      retrieveDocument(route.params.documentId);
    }

    return {
      ...dateFormat,
      document,

      previousState,
      t$: useI18n().t,
    };
  },
});

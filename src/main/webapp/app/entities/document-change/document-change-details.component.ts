import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IDocumentChange } from '@/shared/model/document-change.model';

import DocumentChangeService from './document-change.service';

export default defineComponent({
  name: 'DocumentChangeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const documentChangeService = inject('documentChangeService', () => new DocumentChangeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const documentChange: Ref<IDocumentChange> = ref({});

    const retrieveDocumentChange = async documentChangeId => {
      try {
        const res = await documentChangeService().find(documentChangeId);
        documentChange.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentChangeId) {
      retrieveDocumentChange(route.params.documentChangeId);
    }

    return {
      ...dateFormat,
      documentChange,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

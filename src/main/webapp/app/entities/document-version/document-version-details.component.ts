import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDocumentVersion } from '@/shared/model/document-version.model';

import DocumentVersionService from './document-version.service';

export default defineComponent({
  name: 'DocumentVersionDetails',
  setup() {
    const dateFormat = useDateFormat();
    const documentVersionService = inject('documentVersionService', () => new DocumentVersionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const documentVersion: Ref<IDocumentVersion> = ref({});

    const retrieveDocumentVersion = async documentVersionId => {
      try {
        const res = await documentVersionService().find(documentVersionId);
        documentVersion.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentVersionId) {
      retrieveDocumentVersion(route.params.documentVersionId);
    }

    return {
      ...dateFormat,
      documentVersion,

      previousState,
      t$: useI18n().t,
    };
  },
});

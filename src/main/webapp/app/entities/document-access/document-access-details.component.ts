import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDocumentAccess } from '@/shared/model/document-access.model';

import DocumentAccessService from './document-access.service';

export default defineComponent({
  name: 'DocumentAccessDetails',
  setup() {
    const dateFormat = useDateFormat();
    const documentAccessService = inject('documentAccessService', () => new DocumentAccessService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const documentAccess: Ref<IDocumentAccess> = ref({});

    const retrieveDocumentAccess = async documentAccessId => {
      try {
        const res = await documentAccessService().find(documentAccessId);
        documentAccess.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentAccessId) {
      retrieveDocumentAccess(route.params.documentAccessId);
    }

    return {
      ...dateFormat,
      documentAccess,

      previousState,
      t$: useI18n().t,
    };
  },
});

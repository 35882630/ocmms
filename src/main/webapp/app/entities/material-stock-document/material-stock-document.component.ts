import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialStockDocument } from '@/shared/model/material-stock-document.model';

import MaterialStockDocumentService from './material-stock-document.service';

export default defineComponent({
  name: 'MaterialStockDocument',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const materialStockDocumentService = inject('materialStockDocumentService', () => new MaterialStockDocumentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockDocuments: Ref<IMaterialStockDocument[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveMaterialStockDocuments = async () => {
      isFetching.value = true;
      try {
        const res = await materialStockDocumentService().retrieve();
        materialStockDocuments.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveMaterialStockDocuments();
    };

    onMounted(async () => {
      await retrieveMaterialStockDocuments();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IMaterialStockDocument) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeMaterialStockDocument = async () => {
      try {
        await materialStockDocumentService().delete(removeId.value);
        const message = t$('ocmmsApp.materialStockDocument.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveMaterialStockDocuments();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      materialStockDocuments,
      handleSyncList,
      isFetching,
      retrieveMaterialStockDocuments,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeMaterialStockDocument,
      t$,
    };
  },
});

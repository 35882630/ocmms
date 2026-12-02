import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IInspectionStandard } from '@/shared/model/inspection-standard.model';

import InspectionStandardService from './inspection-standard.service';

export default defineComponent({
  name: 'InspectionStandard',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const inspectionStandardService = inject('inspectionStandardService', () => new InspectionStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const inspectionStandards: Ref<IInspectionStandard[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveInspectionStandards = async () => {
      isFetching.value = true;
      try {
        const res = await inspectionStandardService().retrieve();
        inspectionStandards.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveInspectionStandards();
    };

    onMounted(async () => {
      await retrieveInspectionStandards();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IInspectionStandard) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeInspectionStandard = async () => {
      try {
        await inspectionStandardService().delete(removeId.value);
        const message = t$('ocmmsApp.inspectionStandard.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveInspectionStandards();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      inspectionStandards,
      handleSyncList,
      isFetching,
      retrieveInspectionStandards,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeInspectionStandard,
      t$,
      ...dataUtils,
    };
  },
});

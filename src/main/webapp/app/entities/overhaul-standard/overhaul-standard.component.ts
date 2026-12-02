import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IOverhaulStandard } from '@/shared/model/overhaul-standard.model';

import OverhaulStandardService from './overhaul-standard.service';

export default defineComponent({
  name: 'OverhaulStandard',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const overhaulStandardService = inject('overhaulStandardService', () => new OverhaulStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const overhaulStandards: Ref<IOverhaulStandard[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveOverhaulStandards = async () => {
      isFetching.value = true;
      try {
        const res = await overhaulStandardService().retrieve();
        overhaulStandards.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveOverhaulStandards();
    };

    onMounted(async () => {
      await retrieveOverhaulStandards();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IOverhaulStandard) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeOverhaulStandard = async () => {
      try {
        await overhaulStandardService().delete(removeId.value);
        const message = t$('ocmmsApp.overhaulStandard.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveOverhaulStandards();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      overhaulStandards,
      handleSyncList,
      isFetching,
      retrieveOverhaulStandards,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeOverhaulStandard,
      t$,
      ...dataUtils,
    };
  },
});

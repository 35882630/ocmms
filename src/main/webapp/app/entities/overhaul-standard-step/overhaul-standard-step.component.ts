import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IOverhaulStandardStep } from '@/shared/model/overhaul-standard-step.model';

import OverhaulStandardStepService from './overhaul-standard-step.service';

export default defineComponent({
  name: 'OverhaulStandardStep',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const overhaulStandardStepService = inject('overhaulStandardStepService', () => new OverhaulStandardStepService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const overhaulStandardSteps: Ref<IOverhaulStandardStep[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveOverhaulStandardSteps = async () => {
      isFetching.value = true;
      try {
        const res = await overhaulStandardStepService().retrieve();
        overhaulStandardSteps.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveOverhaulStandardSteps();
    };

    onMounted(async () => {
      await retrieveOverhaulStandardSteps();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IOverhaulStandardStep) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeOverhaulStandardStep = async () => {
      try {
        await overhaulStandardStepService().delete(removeId.value);
        const message = t$('ocmmsApp.overhaulStandardStep.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveOverhaulStandardSteps();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      overhaulStandardSteps,
      handleSyncList,
      isFetching,
      retrieveOverhaulStandardSteps,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeOverhaulStandardStep,
      t$,
      ...dataUtils,
    };
  },
});

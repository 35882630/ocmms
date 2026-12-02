import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IEquipmentMaintenancePlan } from '@/shared/model/equipment-maintenance-plan.model';

import EquipmentMaintenancePlanService from './equipment-maintenance-plan.service';

export default defineComponent({
  name: 'EquipmentMaintenancePlan',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const dataUtils = useDataUtils();
    const equipmentMaintenancePlanService = inject('equipmentMaintenancePlanService', () => new EquipmentMaintenancePlanService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const equipmentMaintenancePlans: Ref<IEquipmentMaintenancePlan[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {};

    const retrieveEquipmentMaintenancePlans = async () => {
      isFetching.value = true;
      try {
        const res = await equipmentMaintenancePlanService().retrieve();
        equipmentMaintenancePlans.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveEquipmentMaintenancePlans();
    };

    onMounted(async () => {
      await retrieveEquipmentMaintenancePlans();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IEquipmentMaintenancePlan) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeEquipmentMaintenancePlan = async () => {
      try {
        await equipmentMaintenancePlanService().delete(removeId.value);
        const message = t$('ocmmsApp.equipmentMaintenancePlan.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveEquipmentMaintenancePlans();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    return {
      equipmentMaintenancePlans,
      handleSyncList,
      isFetching,
      retrieveEquipmentMaintenancePlans,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeEquipmentMaintenancePlan,
      t$,
      ...dataUtils,
    };
  },
});

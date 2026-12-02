import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IEquipmentMaintenancePlan } from '@/shared/model/equipment-maintenance-plan.model';

import EquipmentMaintenancePlanService from './equipment-maintenance-plan.service';

export default defineComponent({
  name: 'EquipmentMaintenancePlanDetails',
  setup() {
    const dateFormat = useDateFormat();
    const equipmentMaintenancePlanService = inject('equipmentMaintenancePlanService', () => new EquipmentMaintenancePlanService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const equipmentMaintenancePlan: Ref<IEquipmentMaintenancePlan> = ref({});

    const retrieveEquipmentMaintenancePlan = async equipmentMaintenancePlanId => {
      try {
        const res = await equipmentMaintenancePlanService().find(equipmentMaintenancePlanId);
        equipmentMaintenancePlan.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentMaintenancePlanId) {
      retrieveEquipmentMaintenancePlan(route.params.equipmentMaintenancePlanId);
    }

    return {
      ...dateFormat,
      equipmentMaintenancePlan,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

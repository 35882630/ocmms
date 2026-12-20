import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEquipmentStatus } from '@/shared/model/equipment-status.model';

import EquipmentStatusService from './equipment-status.service';

export default defineComponent({
  name: 'EquipmentStatusDetails',
  setup() {
    const dateFormat = useDateFormat();
    const equipmentStatusService = inject('equipmentStatusService', () => new EquipmentStatusService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const equipmentStatus: Ref<IEquipmentStatus> = ref({});

    const retrieveEquipmentStatus = async equipmentStatusId => {
      try {
        const res = await equipmentStatusService().find(equipmentStatusId);
        equipmentStatus.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentStatusId) {
      retrieveEquipmentStatus(route.params.equipmentStatusId);
    }

    return {
      ...dateFormat,
      equipmentStatus,

      previousState,
      t$: useI18n().t,
    };
  },
});

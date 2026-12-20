import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEquipment } from '@/shared/model/equipment.model';

import EquipmentService from './equipment.service';

export default defineComponent({
  name: 'EquipmentDetails',
  setup() {
    const dateFormat = useDateFormat();
    const equipmentService = inject('equipmentService', () => new EquipmentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const equipment: Ref<IEquipment> = ref({});

    const retrieveEquipment = async equipmentId => {
      try {
        const res = await equipmentService().find(equipmentId);
        equipment.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentId) {
      retrieveEquipment(route.params.equipmentId);
    }

    return {
      ...dateFormat,
      equipment,

      previousState,
      t$: useI18n().t,
    };
  },
});

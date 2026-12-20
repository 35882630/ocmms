import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISpecialEquipment } from '@/shared/model/special-equipment.model';

import SpecialEquipmentService from './special-equipment.service';

export default defineComponent({
  name: 'SpecialEquipmentDetails',
  setup() {
    const dateFormat = useDateFormat();
    const specialEquipmentService = inject('specialEquipmentService', () => new SpecialEquipmentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const specialEquipment: Ref<ISpecialEquipment> = ref({});

    const retrieveSpecialEquipment = async specialEquipmentId => {
      try {
        const res = await specialEquipmentService().find(specialEquipmentId);
        specialEquipment.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.specialEquipmentId) {
      retrieveSpecialEquipment(route.params.specialEquipmentId);
    }

    return {
      ...dateFormat,
      specialEquipment,

      previousState,
      t$: useI18n().t,
    };
  },
});

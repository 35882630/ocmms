import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEquipmentType } from '@/shared/model/equipment-type.model';

import EquipmentTypeService from './equipment-type.service';

export default defineComponent({
  name: 'EquipmentTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const equipmentTypeService = inject('equipmentTypeService', () => new EquipmentTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const equipmentType: Ref<IEquipmentType> = ref({});

    const retrieveEquipmentType = async equipmentTypeId => {
      try {
        const res = await equipmentTypeService().find(equipmentTypeId);
        equipmentType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentTypeId) {
      retrieveEquipmentType(route.params.equipmentTypeId);
    }

    return {
      ...dateFormat,
      equipmentType,

      previousState,
      t$: useI18n().t,
    };
  },
});

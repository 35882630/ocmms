import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEquipmentCategory } from '@/shared/model/equipment-category.model';

import EquipmentCategoryService from './equipment-category.service';

export default defineComponent({
  name: 'EquipmentCategoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const equipmentCategoryService = inject('equipmentCategoryService', () => new EquipmentCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const equipmentCategory: Ref<IEquipmentCategory> = ref({});

    const retrieveEquipmentCategory = async equipmentCategoryId => {
      try {
        const res = await equipmentCategoryService().find(equipmentCategoryId);
        equipmentCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentCategoryId) {
      retrieveEquipmentCategory(route.params.equipmentCategoryId);
    }

    return {
      ...dateFormat,
      equipmentCategory,

      previousState,
      t$: useI18n().t,
    };
  },
});

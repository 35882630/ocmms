import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialCategory } from '@/shared/model/material-category.model';

import MaterialCategoryService from './material-category.service';

export default defineComponent({
  name: 'MaterialCategoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialCategoryService = inject('materialCategoryService', () => new MaterialCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialCategory: Ref<IMaterialCategory> = ref({});

    const retrieveMaterialCategory = async materialCategoryId => {
      try {
        const res = await materialCategoryService().find(materialCategoryId);
        materialCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialCategoryId) {
      retrieveMaterialCategory(route.params.materialCategoryId);
    }

    return {
      ...dateFormat,
      materialCategory,

      previousState,
      t$: useI18n().t,
    };
  },
});

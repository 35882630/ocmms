import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialType } from '@/shared/model/material-type.model';

import MaterialTypeService from './material-type.service';

export default defineComponent({
  name: 'MaterialTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialTypeService = inject('materialTypeService', () => new MaterialTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialType: Ref<IMaterialType> = ref({});

    const retrieveMaterialType = async materialTypeId => {
      try {
        const res = await materialTypeService().find(materialTypeId);
        materialType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialTypeId) {
      retrieveMaterialType(route.params.materialTypeId);
    }

    return {
      ...dateFormat,
      materialType,

      previousState,
      t$: useI18n().t,
    };
  },
});

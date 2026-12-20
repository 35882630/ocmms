import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialInstock } from '@/shared/model/material-instock.model';

import MaterialInstockService from './material-instock.service';

export default defineComponent({
  name: 'MaterialInstockDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialInstockService = inject('materialInstockService', () => new MaterialInstockService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialInstock: Ref<IMaterialInstock> = ref({});

    const retrieveMaterialInstock = async materialInstockId => {
      try {
        const res = await materialInstockService().find(materialInstockId);
        materialInstock.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInstockId) {
      retrieveMaterialInstock(route.params.materialInstockId);
    }

    return {
      ...dateFormat,
      materialInstock,

      previousState,
      t$: useI18n().t,
    };
  },
});

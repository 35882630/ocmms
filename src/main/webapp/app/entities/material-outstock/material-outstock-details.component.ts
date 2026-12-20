import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialOutstock } from '@/shared/model/material-outstock.model';

import MaterialOutstockService from './material-outstock.service';

export default defineComponent({
  name: 'MaterialOutstockDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialOutstockService = inject('materialOutstockService', () => new MaterialOutstockService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialOutstock: Ref<IMaterialOutstock> = ref({});

    const retrieveMaterialOutstock = async materialOutstockId => {
      try {
        const res = await materialOutstockService().find(materialOutstockId);
        materialOutstock.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialOutstockId) {
      retrieveMaterialOutstock(route.params.materialOutstockId);
    }

    return {
      ...dateFormat,
      materialOutstock,

      previousState,
      t$: useI18n().t,
    };
  },
});

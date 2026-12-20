import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IPpeType } from '@/shared/model/ppe-type.model';

import PpeTypeService from './ppe-type.service';

export default defineComponent({
  name: 'PpeTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const ppeTypeService = inject('ppeTypeService', () => new PpeTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const ppeType: Ref<IPpeType> = ref({});

    const retrievePpeType = async ppeTypeId => {
      try {
        const res = await ppeTypeService().find(ppeTypeId);
        ppeType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.ppeTypeId) {
      retrievePpeType(route.params.ppeTypeId);
    }

    return {
      ...dateFormat,
      ppeType,

      previousState,
      t$: useI18n().t,
    };
  },
});

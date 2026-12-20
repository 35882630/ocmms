import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEhssCriticalType } from '@/shared/model/ehss-critical-type.model';

import EhssCriticalTypeService from './ehss-critical-type.service';

export default defineComponent({
  name: 'EhssCriticalTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const ehssCriticalTypeService = inject('ehssCriticalTypeService', () => new EhssCriticalTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const ehssCriticalType: Ref<IEhssCriticalType> = ref({});

    const retrieveEhssCriticalType = async ehssCriticalTypeId => {
      try {
        const res = await ehssCriticalTypeService().find(ehssCriticalTypeId);
        ehssCriticalType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.ehssCriticalTypeId) {
      retrieveEhssCriticalType(route.params.ehssCriticalTypeId);
    }

    return {
      ...dateFormat,
      ehssCriticalType,

      previousState,
      t$: useI18n().t,
    };
  },
});

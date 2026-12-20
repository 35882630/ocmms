import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IInstockType } from '@/shared/model/instock-type.model';

import InstockTypeService from './instock-type.service';

export default defineComponent({
  name: 'InstockTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const instockTypeService = inject('instockTypeService', () => new InstockTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const instockType: Ref<IInstockType> = ref({});

    const retrieveInstockType = async instockTypeId => {
      try {
        const res = await instockTypeService().find(instockTypeId);
        instockType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.instockTypeId) {
      retrieveInstockType(route.params.instockTypeId);
    }

    return {
      ...dateFormat,
      instockType,

      previousState,
      t$: useI18n().t,
    };
  },
});

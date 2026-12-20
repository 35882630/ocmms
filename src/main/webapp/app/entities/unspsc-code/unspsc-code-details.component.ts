import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IUnspscCode } from '@/shared/model/unspsc-code.model';

import UnspscCodeService from './unspsc-code.service';

export default defineComponent({
  name: 'UnspscCodeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const unspscCodeService = inject('unspscCodeService', () => new UnspscCodeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const unspscCode: Ref<IUnspscCode> = ref({});

    const retrieveUnspscCode = async unspscCodeId => {
      try {
        const res = await unspscCodeService().find(unspscCodeId);
        unspscCode.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.unspscCodeId) {
      retrieveUnspscCode(route.params.unspscCodeId);
    }

    return {
      ...dateFormat,
      unspscCode,

      previousState,
      t$: useI18n().t,
    };
  },
});

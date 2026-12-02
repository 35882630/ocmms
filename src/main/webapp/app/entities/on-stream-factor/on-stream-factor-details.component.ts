import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOnStreamFactor } from '@/shared/model/on-stream-factor.model';

import OnStreamFactorService from './on-stream-factor.service';

export default defineComponent({
  name: 'OnStreamFactorDetails',
  setup() {
    const dateFormat = useDateFormat();
    const onStreamFactorService = inject('onStreamFactorService', () => new OnStreamFactorService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const onStreamFactor: Ref<IOnStreamFactor> = ref({});

    const retrieveOnStreamFactor = async onStreamFactorId => {
      try {
        const res = await onStreamFactorService().find(onStreamFactorId);
        onStreamFactor.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.onStreamFactorId) {
      retrieveOnStreamFactor(route.params.onStreamFactorId);
    }

    return {
      ...dateFormat,
      onStreamFactor,

      previousState,
      t$: useI18n().t,
    };
  },
});

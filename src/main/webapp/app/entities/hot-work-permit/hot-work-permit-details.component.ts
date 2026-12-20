import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IHotWorkPermit } from '@/shared/model/hot-work-permit.model';

import HotWorkPermitService from './hot-work-permit.service';

export default defineComponent({
  name: 'HotWorkPermitDetails',
  setup() {
    const dateFormat = useDateFormat();
    const hotWorkPermitService = inject('hotWorkPermitService', () => new HotWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const hotWorkPermit: Ref<IHotWorkPermit> = ref({});

    const retrieveHotWorkPermit = async hotWorkPermitId => {
      try {
        const res = await hotWorkPermitService().find(hotWorkPermitId);
        hotWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.hotWorkPermitId) {
      retrieveHotWorkPermit(route.params.hotWorkPermitId);
    }

    return {
      ...dateFormat,
      hotWorkPermit,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';

import AbcIndicatorService from './abc-indicator.service';

export default defineComponent({
  name: 'AbcIndicatorDetails',
  setup() {
    const dateFormat = useDateFormat();
    const abcIndicatorService = inject('abcIndicatorService', () => new AbcIndicatorService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const abcIndicator: Ref<IAbcIndicator> = ref({});

    const retrieveAbcIndicator = async abcIndicatorId => {
      try {
        const res = await abcIndicatorService().find(abcIndicatorId);
        abcIndicator.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.abcIndicatorId) {
      retrieveAbcIndicator(route.params.abcIndicatorId);
    }

    return {
      ...dateFormat,
      abcIndicator,

      previousState,
      t$: useI18n().t,
    };
  },
});

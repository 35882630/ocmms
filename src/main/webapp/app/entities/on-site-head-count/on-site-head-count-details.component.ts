import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOnSiteHeadCount } from '@/shared/model/on-site-head-count.model';

import OnSiteHeadCountService from './on-site-head-count.service';

export default defineComponent({
  name: 'OnSiteHeadCountDetails',
  setup() {
    const dateFormat = useDateFormat();
    const onSiteHeadCountService = inject('onSiteHeadCountService', () => new OnSiteHeadCountService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const onSiteHeadCount: Ref<IOnSiteHeadCount> = ref({});

    const retrieveOnSiteHeadCount = async onSiteHeadCountId => {
      try {
        const res = await onSiteHeadCountService().find(onSiteHeadCountId);
        onSiteHeadCount.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.onSiteHeadCountId) {
      retrieveOnSiteHeadCount(route.params.onSiteHeadCountId);
    }

    return {
      ...dateFormat,
      onSiteHeadCount,

      previousState,
      t$: useI18n().t,
    };
  },
});

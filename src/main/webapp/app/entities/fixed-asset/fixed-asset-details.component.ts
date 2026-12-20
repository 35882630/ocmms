import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';

import FixedAssetService from './fixed-asset.service';

export default defineComponent({
  name: 'FixedAssetDetails',
  setup() {
    const dateFormat = useDateFormat();
    const fixedAssetService = inject('fixedAssetService', () => new FixedAssetService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const fixedAsset: Ref<IFixedAsset> = ref({});

    const retrieveFixedAsset = async fixedAssetId => {
      try {
        const res = await fixedAssetService().find(fixedAssetId);
        fixedAsset.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.fixedAssetId) {
      retrieveFixedAsset(route.params.fixedAssetId);
    }

    return {
      ...dateFormat,
      fixedAsset,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAssetStatus } from '@/shared/model/asset-status.model';

import AssetStatusService from './asset-status.service';

export default defineComponent({
  name: 'AssetStatusDetails',
  setup() {
    const dateFormat = useDateFormat();
    const assetStatusService = inject('assetStatusService', () => new AssetStatusService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const assetStatus: Ref<IAssetStatus> = ref({});

    const retrieveAssetStatus = async assetStatusId => {
      try {
        const res = await assetStatusService().find(assetStatusId);
        assetStatus.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.assetStatusId) {
      retrieveAssetStatus(route.params.assetStatusId);
    }

    return {
      ...dateFormat,
      assetStatus,

      previousState,
      t$: useI18n().t,
    };
  },
});

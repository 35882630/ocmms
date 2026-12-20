import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAssetType } from '@/shared/model/asset-type.model';

import AssetTypeService from './asset-type.service';

export default defineComponent({
  name: 'AssetTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const assetTypeService = inject('assetTypeService', () => new AssetTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const assetType: Ref<IAssetType> = ref({});

    const retrieveAssetType = async assetTypeId => {
      try {
        const res = await assetTypeService().find(assetTypeId);
        assetType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.assetTypeId) {
      retrieveAssetType(route.params.assetTypeId);
    }

    return {
      ...dateFormat,
      assetType,

      previousState,
      t$: useI18n().t,
    };
  },
});

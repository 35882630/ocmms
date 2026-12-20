import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IInspectionStandardItem } from '@/shared/model/inspection-standard-item.model';

import InspectionStandardItemService from './inspection-standard-item.service';

export default defineComponent({
  name: 'InspectionStandardItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const inspectionStandardItemService = inject('inspectionStandardItemService', () => new InspectionStandardItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const inspectionStandardItem: Ref<IInspectionStandardItem> = ref({});

    const retrieveInspectionStandardItem = async inspectionStandardItemId => {
      try {
        const res = await inspectionStandardItemService().find(inspectionStandardItemId);
        inspectionStandardItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.inspectionStandardItemId) {
      retrieveInspectionStandardItem(route.params.inspectionStandardItemId);
    }

    return {
      ...dateFormat,
      inspectionStandardItem,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

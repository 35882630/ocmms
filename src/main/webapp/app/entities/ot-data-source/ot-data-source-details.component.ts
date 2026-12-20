import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOtDataSource } from '@/shared/model/ot-data-source.model';

import OtDataSourceService from './ot-data-source.service';

export default defineComponent({
  name: 'OtDataSourceDetails',
  setup() {
    const dateFormat = useDateFormat();
    const otDataSourceService = inject('otDataSourceService', () => new OtDataSourceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const otDataSource: Ref<IOtDataSource> = ref({});

    const retrieveOtDataSource = async otDataSourceId => {
      try {
        const res = await otDataSourceService().find(otDataSourceId);
        otDataSource.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.otDataSourceId) {
      retrieveOtDataSource(route.params.otDataSourceId);
    }

    return {
      ...dateFormat,
      otDataSource,

      previousState,
      t$: useI18n().t,
    };
  },
});

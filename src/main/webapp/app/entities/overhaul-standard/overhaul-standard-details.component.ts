import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IOverhaulStandard } from '@/shared/model/overhaul-standard.model';

import OverhaulStandardService from './overhaul-standard.service';

export default defineComponent({
  name: 'OverhaulStandardDetails',
  setup() {
    const dateFormat = useDateFormat();
    const overhaulStandardService = inject('overhaulStandardService', () => new OverhaulStandardService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dataUtils = useDataUtils();

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const overhaulStandard: Ref<IOverhaulStandard> = ref({});

    const retrieveOverhaulStandard = async overhaulStandardId => {
      try {
        const res = await overhaulStandardService().find(overhaulStandardId);
        overhaulStandard.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.overhaulStandardId) {
      retrieveOverhaulStandard(route.params.overhaulStandardId);
    }

    return {
      ...dateFormat,
      overhaulStandard,

      ...dataUtils,

      previousState,
      t$: useI18n().t,
    };
  },
});

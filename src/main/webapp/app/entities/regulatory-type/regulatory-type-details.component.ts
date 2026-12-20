import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IRegulatoryType } from '@/shared/model/regulatory-type.model';

import RegulatoryTypeService from './regulatory-type.service';

export default defineComponent({
  name: 'RegulatoryTypeDetails',
  setup() {
    const dateFormat = useDateFormat();
    const regulatoryTypeService = inject('regulatoryTypeService', () => new RegulatoryTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const regulatoryType: Ref<IRegulatoryType> = ref({});

    const retrieveRegulatoryType = async regulatoryTypeId => {
      try {
        const res = await regulatoryTypeService().find(regulatoryTypeId);
        regulatoryType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.regulatoryTypeId) {
      retrieveRegulatoryType(route.params.regulatoryTypeId);
    }

    return {
      ...dateFormat,
      regulatoryType,

      previousState,
      t$: useI18n().t,
    };
  },
});

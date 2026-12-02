import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IRfidTag } from '@/shared/model/rfid-tag.model';

import RfidTagService from './rfid-tag.service';

export default defineComponent({
  name: 'RfidTagDetails',
  setup() {
    const dateFormat = useDateFormat();
    const rfidTagService = inject('rfidTagService', () => new RfidTagService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const rfidTag: Ref<IRfidTag> = ref({});

    const retrieveRfidTag = async rfidTagId => {
      try {
        const res = await rfidTagService().find(rfidTagId);
        rfidTag.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rfidTagId) {
      retrieveRfidTag(route.params.rfidTagId);
    }

    return {
      ...dateFormat,
      rfidTag,

      previousState,
      t$: useI18n().t,
    };
  },
});

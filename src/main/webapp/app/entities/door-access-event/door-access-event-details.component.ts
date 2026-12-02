import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IDoorAccessEvent } from '@/shared/model/door-access-event.model';

import DoorAccessEventService from './door-access-event.service';

export default defineComponent({
  name: 'DoorAccessEventDetails',
  setup() {
    const dateFormat = useDateFormat();
    const doorAccessEventService = inject('doorAccessEventService', () => new DoorAccessEventService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const doorAccessEvent: Ref<IDoorAccessEvent> = ref({});

    const retrieveDoorAccessEvent = async doorAccessEventId => {
      try {
        const res = await doorAccessEventService().find(doorAccessEventId);
        doorAccessEvent.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.doorAccessEventId) {
      retrieveDoorAccessEvent(route.params.doorAccessEventId);
    }

    return {
      ...dateFormat,
      doorAccessEvent,

      previousState,
      t$: useI18n().t,
    };
  },
});

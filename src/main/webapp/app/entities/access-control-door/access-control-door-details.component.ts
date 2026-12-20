import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAccessControlDoor } from '@/shared/model/access-control-door.model';

import AccessControlDoorService from './access-control-door.service';

export default defineComponent({
  name: 'AccessControlDoorDetails',
  setup() {
    const dateFormat = useDateFormat();
    const accessControlDoorService = inject('accessControlDoorService', () => new AccessControlDoorService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const accessControlDoor: Ref<IAccessControlDoor> = ref({});

    const retrieveAccessControlDoor = async accessControlDoorId => {
      try {
        const res = await accessControlDoorService().find(accessControlDoorId);
        accessControlDoor.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.accessControlDoorId) {
      retrieveAccessControlDoor(route.params.accessControlDoorId);
    }

    return {
      ...dateFormat,
      accessControlDoor,

      previousState,
      t$: useI18n().t,
    };
  },
});

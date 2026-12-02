import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOvertimeRegister } from '@/shared/model/overtime-register.model';

import OvertimeRegisterService from './overtime-register.service';

export default defineComponent({
  name: 'OvertimeRegisterDetails',
  setup() {
    const dateFormat = useDateFormat();
    const overtimeRegisterService = inject('overtimeRegisterService', () => new OvertimeRegisterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const overtimeRegister: Ref<IOvertimeRegister> = ref({});

    const retrieveOvertimeRegister = async overtimeRegisterId => {
      try {
        const res = await overtimeRegisterService().find(overtimeRegisterId);
        overtimeRegister.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.overtimeRegisterId) {
      retrieveOvertimeRegister(route.params.overtimeRegisterId);
    }

    return {
      ...dateFormat,
      overtimeRegister,

      previousState,
      t$: useI18n().t,
    };
  },
});

import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAlarmPriority } from '@/shared/model/alarm-priority.model';

import AlarmPriorityService from './alarm-priority.service';

export default defineComponent({
  name: 'AlarmPriorityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const alarmPriorityService = inject('alarmPriorityService', () => new AlarmPriorityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const alarmPriority: Ref<IAlarmPriority> = ref({});

    const retrieveAlarmPriority = async alarmPriorityId => {
      try {
        const res = await alarmPriorityService().find(alarmPriorityId);
        alarmPriority.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.alarmPriorityId) {
      retrieveAlarmPriority(route.params.alarmPriorityId);
    }

    return {
      ...dateFormat,
      alarmPriority,

      previousState,
      t$: useI18n().t,
    };
  },
});

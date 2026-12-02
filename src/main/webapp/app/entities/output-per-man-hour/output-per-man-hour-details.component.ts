import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOutputPerManHour } from '@/shared/model/output-per-man-hour.model';

import OutputPerManHourService from './output-per-man-hour.service';

export default defineComponent({
  name: 'OutputPerManHourDetails',
  setup() {
    const dateFormat = useDateFormat();
    const outputPerManHourService = inject('outputPerManHourService', () => new OutputPerManHourService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const outputPerManHour: Ref<IOutputPerManHour> = ref({});

    const retrieveOutputPerManHour = async outputPerManHourId => {
      try {
        const res = await outputPerManHourService().find(outputPerManHourId);
        outputPerManHour.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.outputPerManHourId) {
      retrieveOutputPerManHour(route.params.outputPerManHourId);
    }

    return {
      ...dateFormat,
      outputPerManHour,

      previousState,
      t$: useI18n().t,
    };
  },
});

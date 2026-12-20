import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IIncidentSeverity } from '@/shared/model/incident-severity.model';

import IncidentSeverityService from './incident-severity.service';

export default defineComponent({
  name: 'IncidentSeverityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const incidentSeverityService = inject('incidentSeverityService', () => new IncidentSeverityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const incidentSeverity: Ref<IIncidentSeverity> = ref({});

    const retrieveIncidentSeverity = async incidentSeverityId => {
      try {
        const res = await incidentSeverityService().find(incidentSeverityId);
        incidentSeverity.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.incidentSeverityId) {
      retrieveIncidentSeverity(route.params.incidentSeverityId);
    }

    return {
      ...dateFormat,
      incidentSeverity,

      previousState,
      t$: useI18n().t,
    };
  },
});

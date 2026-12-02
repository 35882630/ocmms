import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type IIncidentType } from '@/shared/model/incident-type.model';

import IncidentTypeService from './incident-type.service';

export default defineComponent({
  name: 'IncidentTypeDetails',
  setup() {
    const incidentTypeService = inject('incidentTypeService', () => new IncidentTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const incidentType: Ref<IIncidentType> = ref({});

    const retrieveIncidentType = async incidentTypeId => {
      try {
        const res = await incidentTypeService().find(incidentTypeId);
        incidentType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.incidentTypeId) {
      retrieveIncidentType(route.params.incidentTypeId);
    }

    return {
      incidentType,

      previousState,
      t$: useI18n().t,
    };
  },
});

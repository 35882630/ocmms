import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IIncidentCategory } from '@/shared/model/incident-category.model';

import IncidentCategoryService from './incident-category.service';

export default defineComponent({
  name: 'IncidentCategoryDetails',
  setup() {
    const dateFormat = useDateFormat();
    const incidentCategoryService = inject('incidentCategoryService', () => new IncidentCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const incidentCategory: Ref<IIncidentCategory> = ref({});

    const retrieveIncidentCategory = async incidentCategoryId => {
      try {
        const res = await incidentCategoryService().find(incidentCategoryId);
        incidentCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.incidentCategoryId) {
      retrieveIncidentCategory(route.params.incidentCategoryId);
    }

    return {
      ...dateFormat,
      incidentCategory,

      previousState,
      t$: useI18n().t,
    };
  },
});

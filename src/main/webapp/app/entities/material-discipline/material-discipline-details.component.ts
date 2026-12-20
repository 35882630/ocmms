import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMaterialDiscipline } from '@/shared/model/material-discipline.model';

import MaterialDisciplineService from './material-discipline.service';

export default defineComponent({
  name: 'MaterialDisciplineDetails',
  setup() {
    const dateFormat = useDateFormat();
    const materialDisciplineService = inject('materialDisciplineService', () => new MaterialDisciplineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const materialDiscipline: Ref<IMaterialDiscipline> = ref({});

    const retrieveMaterialDiscipline = async materialDisciplineId => {
      try {
        const res = await materialDisciplineService().find(materialDisciplineId);
        materialDiscipline.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialDisciplineId) {
      retrieveMaterialDiscipline(route.params.materialDisciplineId);
    }

    return {
      ...dateFormat,
      materialDiscipline,

      previousState,
      t$: useI18n().t,
    };
  },
});

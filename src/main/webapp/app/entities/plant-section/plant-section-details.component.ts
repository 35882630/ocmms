import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type IPlantSection } from '@/shared/model/plant-section.model';

import PlantSectionService from './plant-section.service';

export default defineComponent({
  name: 'PlantSectionDetails',
  setup() {
    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const plantSection: Ref<IPlantSection> = ref({});

    const retrievePlantSection = async plantSectionId => {
      try {
        const res = await plantSectionService().find(plantSectionId);
        plantSection.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.plantSectionId) {
      retrievePlantSection(route.params.plantSectionId);
    }

    return {
      plantSection,

      previousState,
      t$: useI18n().t,
    };
  },
});

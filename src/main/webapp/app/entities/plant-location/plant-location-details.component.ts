import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IPlantLocation } from '@/shared/model/plant-location.model';

import PlantLocationService from './plant-location.service';

export default defineComponent({
  name: 'PlantLocationDetails',
  setup() {
    const dateFormat = useDateFormat();
    const plantLocationService = inject('plantLocationService', () => new PlantLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const plantLocation: Ref<IPlantLocation> = ref({});

    const retrievePlantLocation = async plantLocationId => {
      try {
        const res = await plantLocationService().find(plantLocationId);
        plantLocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.plantLocationId) {
      retrievePlantLocation(route.params.plantLocationId);
    }

    return {
      ...dateFormat,
      plantLocation,

      previousState,
      t$: useI18n().t,
    };
  },
});

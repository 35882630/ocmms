import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ISolarPanelModel } from '@/shared/model/solar-panel-model.model';

import SolarPanelModelService from './solar-panel-model.service';

export default defineComponent({
  name: 'SolarPanelModelDetails',
  setup() {
    const dateFormat = useDateFormat();
    const solarPanelModelService = inject('solarPanelModelService', () => new SolarPanelModelService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const solarPanelModel: Ref<ISolarPanelModel> = ref({});

    const retrieveSolarPanelModel = async solarPanelModelId => {
      try {
        const res = await solarPanelModelService().find(solarPanelModelId);
        solarPanelModel.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.solarPanelModelId) {
      retrieveSolarPanelModel(route.params.solarPanelModelId);
    }

    return {
      ...dateFormat,
      solarPanelModel,

      previousState,
      t$: useI18n().t,
    };
  },
});

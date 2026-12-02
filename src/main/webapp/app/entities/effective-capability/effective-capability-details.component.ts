import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IEffectiveCapability } from '@/shared/model/effective-capability.model';

import EffectiveCapabilityService from './effective-capability.service';

export default defineComponent({
  name: 'EffectiveCapabilityDetails',
  setup() {
    const dateFormat = useDateFormat();
    const effectiveCapabilityService = inject('effectiveCapabilityService', () => new EffectiveCapabilityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const effectiveCapability: Ref<IEffectiveCapability> = ref({});

    const retrieveEffectiveCapability = async effectiveCapabilityId => {
      try {
        const res = await effectiveCapabilityService().find(effectiveCapabilityId);
        effectiveCapability.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.effectiveCapabilityId) {
      retrieveEffectiveCapability(route.params.effectiveCapabilityId);
    }

    return {
      ...dateFormat,
      effectiveCapability,

      previousState,
      t$: useI18n().t,
    };
  },
});

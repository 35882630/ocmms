import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IRewardRecognition } from '@/shared/model/reward-recognition.model';

import RewardRecognitionService from './reward-recognition.service';

export default defineComponent({
  name: 'RewardRecognitionDetails',
  setup() {
    const dateFormat = useDateFormat();
    const rewardRecognitionService = inject('rewardRecognitionService', () => new RewardRecognitionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const rewardRecognition: Ref<IRewardRecognition> = ref({});

    const retrieveRewardRecognition = async rewardRecognitionId => {
      try {
        const res = await rewardRecognitionService().find(rewardRecognitionId);
        rewardRecognition.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rewardRecognitionId) {
      retrieveRewardRecognition(route.params.rewardRecognitionId);
    }

    return {
      ...dateFormat,
      rewardRecognition,

      previousState,
      t$: useI18n().t,
    };
  },
});

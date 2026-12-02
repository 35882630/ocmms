import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ITotalFinishedGoods } from '@/shared/model/total-finished-goods.model';

import TotalFinishedGoodsService from './total-finished-goods.service';

export default defineComponent({
  name: 'TotalFinishedGoodsDetails',
  setup() {
    const dateFormat = useDateFormat();
    const totalFinishedGoodsService = inject('totalFinishedGoodsService', () => new TotalFinishedGoodsService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const totalFinishedGoods: Ref<ITotalFinishedGoods> = ref({});

    const retrieveTotalFinishedGoods = async totalFinishedGoodsId => {
      try {
        const res = await totalFinishedGoodsService().find(totalFinishedGoodsId);
        totalFinishedGoods.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.totalFinishedGoodsId) {
      retrieveTotalFinishedGoods(route.params.totalFinishedGoodsId);
    }

    return {
      ...dateFormat,
      totalFinishedGoods,

      previousState,
      t$: useI18n().t,
    };
  },
});

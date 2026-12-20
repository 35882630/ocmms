import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardSubTopicService from '@/entities/dashboard-sub-topic/dashboard-sub-topic.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type ITotalFinishedGoods, TotalFinishedGoods } from '@/shared/model/total-finished-goods.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import TotalFinishedGoodsService from './total-finished-goods.service';

export default defineComponent({
  name: 'TotalFinishedGoodsUpdate',
  setup() {
    const totalFinishedGoodsService = inject('totalFinishedGoodsService', () => new TotalFinishedGoodsService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const totalFinishedGoods: Ref<ITotalFinishedGoods> = ref(new TotalFinishedGoods());

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());

    const dashboardSubTopics: Ref<IDashboardSubTopic[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveTotalFinishedGoods = async totalFinishedGoodsId => {
      try {
        const res = await totalFinishedGoodsService().find(totalFinishedGoodsId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        totalFinishedGoods.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.totalFinishedGoodsId) {
      retrieveTotalFinishedGoods(route.params.totalFinishedGoodsId);
    }

    const initRelationships = () => {
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      dashboardSubTopicService()
        .retrieve()
        .then(res => {
          dashboardSubTopics.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      dataRecordTime: {},
      resultValue: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      uom: {},
      dashboardSubTopic: {},
    };
    const v$ = useVuelidate(validationRules, totalFinishedGoods as any);
    v$.value.$validate();

    return {
      totalFinishedGoodsService,
      alertService,
      totalFinishedGoods,
      previousState,
      isSaving,
      currentLanguage,
      unitOfMeasures,
      dashboardSubTopics,
      v$,
      ...useDateFormat({ entityRef: totalFinishedGoods }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.totalFinishedGoods.id) {
        this.totalFinishedGoodsService()
          .update(this.totalFinishedGoods)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.totalFinishedGoods.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.totalFinishedGoodsService()
          .create(this.totalFinishedGoods)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.totalFinishedGoods.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

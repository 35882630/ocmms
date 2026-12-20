import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardSubTopicService from '@/entities/dashboard-sub-topic/dashboard-sub-topic.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IProductItem, ProductItem } from '@/shared/model/product-item.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import ProductItemService from './product-item.service';

export default defineComponent({
  name: 'ProductItemUpdate',
  setup() {
    const productItemService = inject('productItemService', () => new ProductItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const productItem: Ref<IProductItem> = ref(new ProductItem());

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());

    const dashboardSubTopics: Ref<IDashboardSubTopic[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProductItem = async productItemId => {
      try {
        const res = await productItemService().find(productItemId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        productItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productItemId) {
      retrieveProductItem(route.params.productItemId);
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
    const v$ = useVuelidate(validationRules, productItem as any);
    v$.value.$validate();

    return {
      productItemService,
      alertService,
      productItem,
      previousState,
      isSaving,
      currentLanguage,
      unitOfMeasures,
      dashboardSubTopics,
      v$,
      ...useDateFormat({ entityRef: productItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.productItem.id) {
        this.productItemService()
          .update(this.productItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.productItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.productItemService()
          .create(this.productItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.productItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

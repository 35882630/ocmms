import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationService from '@/entities/organization/organization.service';
import ProductLabelTemplateService from '@/entities/product-label-template/product-label-template.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IProcessOrder, ProcessOrder } from '@/shared/model/process-order.model';
import { type IProductLabelTemplate } from '@/shared/model/product-label-template.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import ProcessOrderService from './process-order.service';

export default defineComponent({
  name: 'ProcessOrderUpdate',
  setup() {
    const processOrderService = inject('processOrderService', () => new ProcessOrderService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const processOrder: Ref<IProcessOrder> = ref(new ProcessOrder());

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);

    const productLabelTemplateService = inject('productLabelTemplateService', () => new ProductLabelTemplateService());

    const productLabelTemplates: Ref<IProductLabelTemplate[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProcessOrder = async processOrderId => {
      try {
        const res = await processOrderService().find(processOrderId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        processOrder.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.processOrderId) {
      retrieveProcessOrder(route.params.processOrderId);
    }

    const initRelationships = () => {
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
      productLabelTemplateService()
        .retrieve()
        .then(res => {
          productLabelTemplates.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      processOrder: {},
      recipeGroup: {},
      recipeGroupDesc: {},
      productMaterial: {},
      productMaterialDesc: {},
      productBatch: {},
      grade: {},
      color: {},
      mrpController: {},
      quantity: {},
      trademark: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      unitOfMeasure: {},
      customer: {},
      productLabelTemplate: {},
    };
    const v$ = useVuelidate(validationRules, processOrder as any);
    v$.value.$validate();

    return {
      processOrderService,
      alertService,
      processOrder,
      previousState,
      isSaving,
      currentLanguage,
      unitOfMeasures,
      organizations,
      productLabelTemplates,
      v$,
      ...useDateFormat({ entityRef: processOrder }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.processOrder.id) {
        this.processOrderService()
          .update(this.processOrder)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.processOrder.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.processOrderService()
          .create(this.processOrder)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.processOrder.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import InspectionStandardService from '@/entities/inspection-standard/inspection-standard.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { InspectionMethod } from '@/shared/model/enumerations/inspection-method.model';
import { type IInspectionStandardItem, InspectionStandardItem } from '@/shared/model/inspection-standard-item.model';
import { type IInspectionStandard } from '@/shared/model/inspection-standard.model';

import InspectionStandardItemService from './inspection-standard-item.service';

export default defineComponent({
  name: 'InspectionStandardItemUpdate',
  setup() {
    const inspectionStandardItemService = inject('inspectionStandardItemService', () => new InspectionStandardItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const inspectionStandardItem: Ref<IInspectionStandardItem> = ref(new InspectionStandardItem());

    const inspectionStandardService = inject('inspectionStandardService', () => new InspectionStandardService());

    const inspectionStandards: Ref<IInspectionStandard[]> = ref([]);
    const inspectionMethodValues: Ref<string[]> = ref(Object.keys(InspectionMethod));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveInspectionStandardItem = async inspectionStandardItemId => {
      try {
        const res = await inspectionStandardItemService().find(inspectionStandardItemId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        inspectionStandardItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.inspectionStandardItemId) {
      retrieveInspectionStandardItem(route.params.inspectionStandardItemId);
    }

    const initRelationships = () => {
      inspectionStandardService()
        .retrieve()
        .then(res => {
          inspectionStandards.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      itemCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      itemName: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      inspectionPoint: {},
      inspectionMethod: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      acceptanceCriteria: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      unit: {},
      lowerLimit: {},
      upperLimit: {},
      sequenceNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      mandatory: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      standard: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, inspectionStandardItem as any);
    v$.value.$validate();

    return {
      inspectionStandardItemService,
      alertService,
      inspectionStandardItem,
      previousState,
      inspectionMethodValues,
      isSaving,
      currentLanguage,
      inspectionStandards,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: inspectionStandardItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.inspectionStandardItem.id) {
        this.inspectionStandardItemService()
          .update(this.inspectionStandardItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.inspectionStandardItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.inspectionStandardItemService()
          .create(this.inspectionStandardItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.inspectionStandardItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

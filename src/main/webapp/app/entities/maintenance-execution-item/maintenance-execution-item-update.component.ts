import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import InspectionStandardItemService from '@/entities/inspection-standard-item/inspection-standard-item.service';
import MaintenanceExecutionService from '@/entities/maintenance-execution/maintenance-execution.service';
import MaintenanceStandardItemService from '@/entities/maintenance-standard-item/maintenance-standard-item.service';
import OverhaulStandardStepService from '@/entities/overhaul-standard-step/overhaul-standard-step.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { MaintenanceResultStatus } from '@/shared/model/enumerations/maintenance-result-status.model';
import { type IInspectionStandardItem } from '@/shared/model/inspection-standard-item.model';
import { type IMaintenanceExecutionItem, MaintenanceExecutionItem } from '@/shared/model/maintenance-execution-item.model';
import { type IMaintenanceExecution } from '@/shared/model/maintenance-execution.model';
import { type IMaintenanceStandardItem } from '@/shared/model/maintenance-standard-item.model';
import { type IOverhaulStandardStep } from '@/shared/model/overhaul-standard-step.model';

import MaintenanceExecutionItemService from './maintenance-execution-item.service';

export default defineComponent({
  name: 'MaintenanceExecutionItemUpdate',
  setup() {
    const maintenanceExecutionItemService = inject('maintenanceExecutionItemService', () => new MaintenanceExecutionItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceExecutionItem: Ref<IMaintenanceExecutionItem> = ref(new MaintenanceExecutionItem());

    const maintenanceExecutionService = inject('maintenanceExecutionService', () => new MaintenanceExecutionService());

    const maintenanceExecutions: Ref<IMaintenanceExecution[]> = ref([]);

    const inspectionStandardItemService = inject('inspectionStandardItemService', () => new InspectionStandardItemService());

    const inspectionStandardItems: Ref<IInspectionStandardItem[]> = ref([]);

    const maintenanceStandardItemService = inject('maintenanceStandardItemService', () => new MaintenanceStandardItemService());

    const maintenanceStandardItems: Ref<IMaintenanceStandardItem[]> = ref([]);

    const overhaulStandardStepService = inject('overhaulStandardStepService', () => new OverhaulStandardStepService());

    const overhaulStandardSteps: Ref<IOverhaulStandardStep[]> = ref([]);
    const maintenanceResultStatusValues: Ref<string[]> = ref(Object.keys(MaintenanceResultStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaintenanceExecutionItem = async maintenanceExecutionItemId => {
      try {
        const res = await maintenanceExecutionItemService().find(maintenanceExecutionItemId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        maintenanceExecutionItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceExecutionItemId) {
      retrieveMaintenanceExecutionItem(route.params.maintenanceExecutionItemId);
    }

    const initRelationships = () => {
      maintenanceExecutionService()
        .retrieve()
        .then(res => {
          maintenanceExecutions.value = res.data;
        });
      inspectionStandardItemService()
        .retrieve()
        .then(res => {
          inspectionStandardItems.value = res.data;
        });
      maintenanceStandardItemService()
        .retrieve()
        .then(res => {
          maintenanceStandardItems.value = res.data;
        });
      overhaulStandardStepService()
        .retrieve()
        .then(res => {
          overhaulStandardSteps.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      sequenceNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      itemName: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      expectedCriteria: {},
      measuredValue: {},
      measuredText: {},
      actualResult: {},
      resultStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      notes: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      execution: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      inspectionStandardItem: {},
      maintenanceStandardItem: {},
      overhaulStandardStep: {},
    };
    const v$ = useVuelidate(validationRules, maintenanceExecutionItem as any);
    v$.value.$validate();

    return {
      maintenanceExecutionItemService,
      alertService,
      maintenanceExecutionItem,
      previousState,
      maintenanceResultStatusValues,
      isSaving,
      currentLanguage,
      maintenanceExecutions,
      inspectionStandardItems,
      maintenanceStandardItems,
      overhaulStandardSteps,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: maintenanceExecutionItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.maintenanceExecutionItem.id) {
        this.maintenanceExecutionItemService()
          .update(this.maintenanceExecutionItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.maintenanceExecutionItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.maintenanceExecutionItemService()
          .create(this.maintenanceExecutionItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.maintenanceExecutionItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

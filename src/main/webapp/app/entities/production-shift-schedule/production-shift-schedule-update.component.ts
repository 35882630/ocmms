import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import PlantSectionService from '@/entities/plant-section/plant-section.service';
import ProcessOrderService from '@/entities/process-order/process-order.service';
import WorkShiftService from '@/entities/work-shift/work-shift.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ShiftScheduleStatus } from '@/shared/model/enumerations/shift-schedule-status.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IProcessOrder } from '@/shared/model/process-order.model';
import { type IProductionShiftSchedule, ProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';
import { type IWorkShift } from '@/shared/model/work-shift.model';

import ProductionShiftScheduleService from './production-shift-schedule.service';

export default defineComponent({
  name: 'ProductionShiftScheduleUpdate',
  setup() {
    const productionShiftScheduleService = inject('productionShiftScheduleService', () => new ProductionShiftScheduleService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const productionShiftSchedule: Ref<IProductionShiftSchedule> = ref(new ProductionShiftSchedule());

    const workShiftService = inject('workShiftService', () => new WorkShiftService());

    const workShifts: Ref<IWorkShift[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const processOrderService = inject('processOrderService', () => new ProcessOrderService());

    const processOrders: Ref<IProcessOrder[]> = ref([]);
    const shiftScheduleStatusValues: Ref<string[]> = ref(Object.keys(ShiftScheduleStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProductionShiftSchedule = async productionShiftScheduleId => {
      try {
        const res = await productionShiftScheduleService().find(productionShiftScheduleId);
        res.plannedStart = new Date(res.plannedStart);
        res.plannedEnd = new Date(res.plannedEnd);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        productionShiftSchedule.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productionShiftScheduleId) {
      retrieveProductionShiftSchedule(route.params.productionShiftScheduleId);
    }

    const initRelationships = () => {
      workShiftService()
        .retrieve()
        .then(res => {
          workShifts.value = res.data;
        });
      plantSectionService()
        .retrieve()
        .then(res => {
          plantSections.value = res.data;
        });
      processOrderService()
        .retrieve()
        .then(res => {
          processOrders.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      scheduleCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      workDate: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedQuantity: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workShift: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plantSection: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      processOrder: {},
    };
    const v$ = useVuelidate(validationRules, productionShiftSchedule as any);
    v$.value.$validate();

    return {
      productionShiftScheduleService,
      alertService,
      productionShiftSchedule,
      previousState,
      shiftScheduleStatusValues,
      isSaving,
      currentLanguage,
      workShifts,
      plantSections,
      processOrders,
      v$,
      ...useDateFormat({ entityRef: productionShiftSchedule }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.productionShiftSchedule.id) {
        this.productionShiftScheduleService()
          .update(this.productionShiftSchedule)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.productionShiftSchedule.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.productionShiftScheduleService()
          .create(this.productionShiftSchedule)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.productionShiftSchedule.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

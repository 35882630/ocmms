import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { WorkShiftType } from '@/shared/model/enumerations/work-shift-type.model';
import { type IWorkShift, WorkShift } from '@/shared/model/work-shift.model';

import WorkShiftService from './work-shift.service';

export default defineComponent({
  name: 'WorkShiftUpdate',
  setup() {
    const workShiftService = inject('workShiftService', () => new WorkShiftService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workShift: Ref<IWorkShift> = ref(new WorkShift());
    const workShiftTypeValues: Ref<string[]> = ref(Object.keys(WorkShiftType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkShift = async workShiftId => {
      try {
        const res = await workShiftService().find(workShiftId);
        res.startTime = new Date(res.startTime);
        res.endTime = new Date(res.endTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workShift.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workShiftId) {
      retrieveWorkShift(route.params.workShiftId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      shiftCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      shiftType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      startTime: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      endTime: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      breakMinutes: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      crossesMidnight: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      active: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, workShift as any);
    v$.value.$validate();

    return {
      workShiftService,
      alertService,
      workShift,
      previousState,
      workShiftTypeValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: workShift }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workShift.id) {
        this.workShiftService()
          .update(this.workShift)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workShift.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workShiftService()
          .create(this.workShift)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workShift.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

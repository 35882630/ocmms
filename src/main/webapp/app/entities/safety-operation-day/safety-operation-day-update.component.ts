import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { SafetyDayType } from '@/shared/model/enumerations/safety-day-type.model';
import { type ISafetyOperationDay, SafetyOperationDay } from '@/shared/model/safety-operation-day.model';

import SafetyOperationDayService from './safety-operation-day.service';

export default defineComponent({
  name: 'SafetyOperationDayUpdate',
  setup() {
    const safetyOperationDayService = inject('safetyOperationDayService', () => new SafetyOperationDayService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const safetyOperationDay: Ref<ISafetyOperationDay> = ref(new SafetyOperationDay());
    const safetyDayTypeValues: Ref<string[]> = ref(Object.keys(SafetyDayType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSafetyOperationDay = async safetyOperationDayId => {
      try {
        const res = await safetyOperationDayService().find(safetyOperationDayId);
        res.startDay = new Date(res.startDay);
        res.endDay = new Date(res.endDay);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        safetyOperationDay.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.safetyOperationDayId) {
      retrieveSafetyOperationDay(route.params.safetyOperationDayId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      safetyDayType: {},
      startDay: {},
      days: {},
      endDay: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, safetyOperationDay as any);
    v$.value.$validate();

    return {
      safetyOperationDayService,
      alertService,
      safetyOperationDay,
      previousState,
      safetyDayTypeValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: safetyOperationDay }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.safetyOperationDay.id) {
        this.safetyOperationDayService()
          .update(this.safetyOperationDay)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.safetyOperationDay.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.safetyOperationDayService()
          .create(this.safetyOperationDay)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.safetyOperationDay.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

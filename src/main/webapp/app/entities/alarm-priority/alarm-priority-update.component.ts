import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { AlarmPriority, type IAlarmPriority } from '@/shared/model/alarm-priority.model';

import AlarmPriorityService from './alarm-priority.service';

export default defineComponent({
  name: 'AlarmPriorityUpdate',
  setup() {
    const alarmPriorityService = inject('alarmPriorityService', () => new AlarmPriorityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const alarmPriority: Ref<IAlarmPriority> = ref(new AlarmPriority());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveAlarmPriority = async alarmPriorityId => {
      try {
        const res = await alarmPriorityService().find(alarmPriorityId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        alarmPriority.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.alarmPriorityId) {
      retrieveAlarmPriority(route.params.alarmPriorityId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, alarmPriority as any);
    v$.value.$validate();

    return {
      alarmPriorityService,
      alertService,
      alarmPriority,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: alarmPriority }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.alarmPriority.id) {
        this.alarmPriorityService()
          .update(this.alarmPriority)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.alarmPriority.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.alarmPriorityService()
          .create(this.alarmPriority)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.alarmPriority.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

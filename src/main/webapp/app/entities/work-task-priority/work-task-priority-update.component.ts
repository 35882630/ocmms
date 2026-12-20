import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IWorkTaskPriority, WorkTaskPriority } from '@/shared/model/work-task-priority.model';

import WorkTaskPriorityService from './work-task-priority.service';

export default defineComponent({
  name: 'WorkTaskPriorityUpdate',
  setup() {
    const workTaskPriorityService = inject('workTaskPriorityService', () => new WorkTaskPriorityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workTaskPriority: Ref<IWorkTaskPriority> = ref(new WorkTaskPriority());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkTaskPriority = async workTaskPriorityId => {
      try {
        const res = await workTaskPriorityService().find(workTaskPriorityId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workTaskPriority.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workTaskPriorityId) {
      retrieveWorkTaskPriority(route.params.workTaskPriorityId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      priority: {},
      schedule: {},
      complete: {},
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, workTaskPriority as any);
    v$.value.$validate();

    return {
      workTaskPriorityService,
      alertService,
      workTaskPriority,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: workTaskPriority }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workTaskPriority.id) {
        this.workTaskPriorityService()
          .update(this.workTaskPriority)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workTaskPriority.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workTaskPriorityService()
          .create(this.workTaskPriority)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workTaskPriority.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

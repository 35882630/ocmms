import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkTaskService from '@/entities/work-task/work-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IWorkTaskCategory, WorkTaskCategory } from '@/shared/model/work-task-category.model';
import { type IWorkTask } from '@/shared/model/work-task.model';

import WorkTaskCategoryService from './work-task-category.service';

export default defineComponent({
  name: 'WorkTaskCategoryUpdate',
  setup() {
    const workTaskCategoryService = inject('workTaskCategoryService', () => new WorkTaskCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workTaskCategory: Ref<IWorkTaskCategory> = ref(new WorkTaskCategory());

    const workTaskService = inject('workTaskService', () => new WorkTaskService());

    const workTasks: Ref<IWorkTask[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkTaskCategory = async workTaskCategoryId => {
      try {
        const res = await workTaskCategoryService().find(workTaskCategoryId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workTaskCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workTaskCategoryId) {
      retrieveWorkTaskCategory(route.params.workTaskCategoryId);
    }

    const initRelationships = () => {
      workTaskService()
        .retrieve()
        .then(res => {
          workTasks.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
      showInDropdown: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workTasks: {},
    };
    const v$ = useVuelidate(validationRules, workTaskCategory as any);
    v$.value.$validate();

    return {
      workTaskCategoryService,
      alertService,
      workTaskCategory,
      previousState,
      isSaving,
      currentLanguage,
      workTasks,
      v$,
      ...useDateFormat({ entityRef: workTaskCategory }),
      t$,
    };
  },
  created(): void {
    this.workTaskCategory.workTasks = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workTaskCategory.id) {
        this.workTaskCategoryService()
          .update(this.workTaskCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workTaskCategory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workTaskCategoryService()
          .create(this.workTaskCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workTaskCategory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },

    getSelected(selectedVals, option, pkField = 'id'): any {
      if (selectedVals) {
        return selectedVals.find(value => option[pkField] === value[pkField]) ?? option;
      }
      return option;
    },
  },
});

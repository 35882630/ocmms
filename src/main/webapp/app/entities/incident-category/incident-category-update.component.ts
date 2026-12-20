import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IIncidentCategory, IncidentCategory } from '@/shared/model/incident-category.model';

import IncidentCategoryService from './incident-category.service';

export default defineComponent({
  name: 'IncidentCategoryUpdate',
  setup() {
    const incidentCategoryService = inject('incidentCategoryService', () => new IncidentCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const incidentCategory: Ref<IIncidentCategory> = ref(new IncidentCategory());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveIncidentCategory = async incidentCategoryId => {
      try {
        const res = await incidentCategoryService().find(incidentCategoryId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        incidentCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.incidentCategoryId) {
      retrieveIncidentCategory(route.params.incidentCategoryId);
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
    const v$ = useVuelidate(validationRules, incidentCategory as any);
    v$.value.$validate();

    return {
      incidentCategoryService,
      alertService,
      incidentCategory,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: incidentCategory }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.incidentCategory.id) {
        this.incidentCategoryService()
          .update(this.incidentCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.incidentCategory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.incidentCategoryService()
          .create(this.incidentCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.incidentCategory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

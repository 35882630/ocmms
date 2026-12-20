import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialDiscipline, MaterialDiscipline } from '@/shared/model/material-discipline.model';

import MaterialDisciplineService from './material-discipline.service';

export default defineComponent({
  name: 'MaterialDisciplineUpdate',
  setup() {
    const materialDisciplineService = inject('materialDisciplineService', () => new MaterialDisciplineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialDiscipline: Ref<IMaterialDiscipline> = ref(new MaterialDiscipline());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialDiscipline = async materialDisciplineId => {
      try {
        const res = await materialDisciplineService().find(materialDisciplineId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialDiscipline.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialDisciplineId) {
      retrieveMaterialDiscipline(route.params.materialDisciplineId);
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
    const v$ = useVuelidate(validationRules, materialDiscipline as any);
    v$.value.$validate();

    return {
      materialDisciplineService,
      alertService,
      materialDiscipline,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: materialDiscipline }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialDiscipline.id) {
        this.materialDisciplineService()
          .update(this.materialDiscipline)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialDiscipline.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialDisciplineService()
          .create(this.materialDiscipline)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialDiscipline.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

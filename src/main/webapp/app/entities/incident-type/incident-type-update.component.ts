import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useValidation } from '@/shared/composables';
import { type IIncidentType, IncidentType } from '@/shared/model/incident-type.model';

import IncidentTypeService from './incident-type.service';

export default defineComponent({
  name: 'IncidentTypeUpdate',
  setup() {
    const incidentTypeService = inject('incidentTypeService', () => new IncidentTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const incidentType: Ref<IIncidentType> = ref(new IncidentType());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveIncidentType = async incidentTypeId => {
      try {
        const res = await incidentTypeService().find(incidentTypeId);
        incidentType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.incidentTypeId) {
      retrieveIncidentType(route.params.incidentTypeId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
    };
    const v$ = useVuelidate(validationRules, incidentType as any);
    v$.value.$validate();

    return {
      incidentTypeService,
      alertService,
      incidentType,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.incidentType.id) {
        this.incidentTypeService()
          .update(this.incidentType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.incidentType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.incidentTypeService()
          .create(this.incidentType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.incidentType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

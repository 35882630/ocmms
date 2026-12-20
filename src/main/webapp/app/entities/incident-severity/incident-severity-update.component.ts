import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IIncidentSeverity, IncidentSeverity } from '@/shared/model/incident-severity.model';

import IncidentSeverityService from './incident-severity.service';

export default defineComponent({
  name: 'IncidentSeverityUpdate',
  setup() {
    const incidentSeverityService = inject('incidentSeverityService', () => new IncidentSeverityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const incidentSeverity: Ref<IIncidentSeverity> = ref(new IncidentSeverity());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveIncidentSeverity = async incidentSeverityId => {
      try {
        const res = await incidentSeverityService().find(incidentSeverityId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        incidentSeverity.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.incidentSeverityId) {
      retrieveIncidentSeverity(route.params.incidentSeverityId);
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
    const v$ = useVuelidate(validationRules, incidentSeverity as any);
    v$.value.$validate();

    return {
      incidentSeverityService,
      alertService,
      incidentSeverity,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: incidentSeverity }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.incidentSeverity.id) {
        this.incidentSeverityService()
          .update(this.incidentSeverity)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.incidentSeverity.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.incidentSeverityService()
          .create(this.incidentSeverity)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.incidentSeverity.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

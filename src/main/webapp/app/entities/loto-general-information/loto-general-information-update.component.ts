import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ILotoGeneralInformation, LotoGeneralInformation } from '@/shared/model/loto-general-information.model';

import LotoGeneralInformationService from './loto-general-information.service';

export default defineComponent({
  name: 'LotoGeneralInformationUpdate',
  setup() {
    const lotoGeneralInformationService = inject('lotoGeneralInformationService', () => new LotoGeneralInformationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const lotoGeneralInformation: Ref<ILotoGeneralInformation> = ref(new LotoGeneralInformation());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLotoGeneralInformation = async lotoGeneralInformationId => {
      try {
        const res = await lotoGeneralInformationService().find(lotoGeneralInformationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        lotoGeneralInformation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoGeneralInformationId) {
      retrieveLotoGeneralInformation(route.params.lotoGeneralInformationId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      logoUrl: {},
      preparation: {},
      restorationEnergySource: {},
      safetyReminder: {},
      shutdown: {},
      title: {},
      execution: {},
      pointReminder: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, lotoGeneralInformation as any);
    v$.value.$validate();

    return {
      lotoGeneralInformationService,
      alertService,
      lotoGeneralInformation,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: lotoGeneralInformation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.lotoGeneralInformation.id) {
        this.lotoGeneralInformationService()
          .update(this.lotoGeneralInformation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.lotoGeneralInformation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.lotoGeneralInformationService()
          .create(this.lotoGeneralInformation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.lotoGeneralInformation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ILotoPotentialHazardous, LotoPotentialHazardous } from '@/shared/model/loto-potential-hazardous.model';

import LotoPotentialHazardousService from './loto-potential-hazardous.service';

export default defineComponent({
  name: 'LotoPotentialHazardousUpdate',
  setup() {
    const lotoPotentialHazardousService = inject('lotoPotentialHazardousService', () => new LotoPotentialHazardousService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const lotoPotentialHazardous: Ref<ILotoPotentialHazardous> = ref(new LotoPotentialHazardous());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLotoPotentialHazardous = async lotoPotentialHazardousId => {
      try {
        const res = await lotoPotentialHazardousService().find(lotoPotentialHazardousId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        lotoPotentialHazardous.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoPotentialHazardousId) {
      retrieveLotoPotentialHazardous(route.params.lotoPotentialHazardousId);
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
    const v$ = useVuelidate(validationRules, lotoPotentialHazardous as any);
    v$.value.$validate();

    return {
      lotoPotentialHazardousService,
      alertService,
      lotoPotentialHazardous,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: lotoPotentialHazardous }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.lotoPotentialHazardous.id) {
        this.lotoPotentialHazardousService()
          .update(this.lotoPotentialHazardous)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.lotoPotentialHazardous.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.lotoPotentialHazardousService()
          .create(this.lotoPotentialHazardous)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.lotoPotentialHazardous.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

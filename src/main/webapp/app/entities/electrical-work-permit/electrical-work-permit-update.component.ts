import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ElectricalWorkPermit, type IElectricalWorkPermit } from '@/shared/model/electrical-work-permit.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import ElectricalWorkPermitService from './electrical-work-permit.service';

export default defineComponent({
  name: 'ElectricalWorkPermitUpdate',
  setup() {
    const electricalWorkPermitService = inject('electricalWorkPermitService', () => new ElectricalWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const electricalWorkPermit: Ref<IElectricalWorkPermit> = ref(new ElectricalWorkPermit());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveElectricalWorkPermit = async electricalWorkPermitId => {
      try {
        const res = await electricalWorkPermitService().find(electricalWorkPermitId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        electricalWorkPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.electricalWorkPermitId) {
      retrieveElectricalWorkPermit(route.params.electricalWorkPermitId);
    }

    const initRelationships = () => {
      workPermitService()
        .retrieve()
        .then(res => {
          workPermits.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      equipmentOrCircuit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      voltage: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      isolationVerified: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      lotoApplied: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      absenceOfVoltageVerified: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      groundingApplied: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      arcFlashPpeAvailable: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workPermit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, electricalWorkPermit as any);
    v$.value.$validate();

    return {
      electricalWorkPermitService,
      alertService,
      electricalWorkPermit,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: electricalWorkPermit }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.electricalWorkPermit.id) {
        this.electricalWorkPermitService()
          .update(this.electricalWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.electricalWorkPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.electricalWorkPermitService()
          .create(this.electricalWorkPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.electricalWorkPermit.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

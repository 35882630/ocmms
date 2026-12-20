import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { PpeCategory } from '@/shared/model/enumerations/ppe-category.model';
import { type IPpeType, PpeType } from '@/shared/model/ppe-type.model';

import PpeTypeService from './ppe-type.service';

export default defineComponent({
  name: 'PpeTypeUpdate',
  setup() {
    const ppeTypeService = inject('ppeTypeService', () => new PpeTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const ppeType: Ref<IPpeType> = ref(new PpeType());
    const ppeCategoryValues: Ref<string[]> = ref(Object.keys(PpeCategory));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrievePpeType = async ppeTypeId => {
      try {
        const res = await ppeTypeService().find(ppeTypeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        ppeType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.ppeTypeId) {
      retrievePpeType(route.params.ppeTypeId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      ppeCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      category: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      standard: {},
      active: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, ppeType as any);
    v$.value.$validate();

    return {
      ppeTypeService,
      alertService,
      ppeType,
      previousState,
      ppeCategoryValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: ppeType }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.ppeType.id) {
        this.ppeTypeService()
          .update(this.ppeType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.ppeType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.ppeTypeService()
          .create(this.ppeType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.ppeType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

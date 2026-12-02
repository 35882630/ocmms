import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useValidation } from '@/shared/composables';
import { type IInstockType, InstockType } from '@/shared/model/instock-type.model';

import InstockTypeService from './instock-type.service';

export default defineComponent({
  name: 'InstockTypeUpdate',
  setup() {
    const instockTypeService = inject('instockTypeService', () => new InstockTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const instockType: Ref<IInstockType> = ref(new InstockType());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveInstockType = async instockTypeId => {
      try {
        const res = await instockTypeService().find(instockTypeId);
        instockType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.instockTypeId) {
      retrieveInstockType(route.params.instockTypeId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
    };
    const v$ = useVuelidate(validationRules, instockType as any);
    v$.value.$validate();

    return {
      instockTypeService,
      alertService,
      instockType,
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
      if (this.instockType.id) {
        this.instockTypeService()
          .update(this.instockType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.instockType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.instockTypeService()
          .create(this.instockType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.instockType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

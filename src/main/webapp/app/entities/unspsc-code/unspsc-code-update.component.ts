import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IUnspscCode, UnspscCode } from '@/shared/model/unspsc-code.model';

import UnspscCodeService from './unspsc-code.service';

export default defineComponent({
  name: 'UnspscCodeUpdate',
  setup() {
    const unspscCodeService = inject('unspscCodeService', () => new UnspscCodeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const unspscCode: Ref<IUnspscCode> = ref(new UnspscCode());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveUnspscCode = async unspscCodeId => {
      try {
        const res = await unspscCodeService().find(unspscCodeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        unspscCode.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.unspscCodeId) {
      retrieveUnspscCode(route.params.unspscCodeId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      chineseDescription: {},
      englishDescription: {},
      memo: {},
      root: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, unspscCode as any);
    v$.value.$validate();

    return {
      unspscCodeService,
      alertService,
      unspscCode,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: unspscCode }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.unspscCode.id) {
        this.unspscCodeService()
          .update(this.unspscCode)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.unspscCode.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.unspscCodeService()
          .create(this.unspscCode)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.unspscCode.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

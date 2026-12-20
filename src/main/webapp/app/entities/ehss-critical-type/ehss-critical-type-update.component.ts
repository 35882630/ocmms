import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { EhssCriticalType, type IEhssCriticalType } from '@/shared/model/ehss-critical-type.model';

import EhssCriticalTypeService from './ehss-critical-type.service';

export default defineComponent({
  name: 'EhssCriticalTypeUpdate',
  setup() {
    const ehssCriticalTypeService = inject('ehssCriticalTypeService', () => new EhssCriticalTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const ehssCriticalType: Ref<IEhssCriticalType> = ref(new EhssCriticalType());

    const ehssCriticalTypes: Ref<IEhssCriticalType[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEhssCriticalType = async ehssCriticalTypeId => {
      try {
        const res = await ehssCriticalTypeService().find(ehssCriticalTypeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        ehssCriticalType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.ehssCriticalTypeId) {
      retrieveEhssCriticalType(route.params.ehssCriticalTypeId);
    }

    const initRelationships = () => {
      ehssCriticalTypeService()
        .retrieve()
        .then(res => {
          ehssCriticalTypes.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      root: {},
      description: {},
      riskMatrix: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      parentCriticalType: {},
    };
    const v$ = useVuelidate(validationRules, ehssCriticalType as any);
    v$.value.$validate();

    return {
      ehssCriticalTypeService,
      alertService,
      ehssCriticalType,
      previousState,
      isSaving,
      currentLanguage,
      ehssCriticalTypes,
      v$,
      ...useDateFormat({ entityRef: ehssCriticalType }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.ehssCriticalType.id) {
        this.ehssCriticalTypeService()
          .update(this.ehssCriticalType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.ehssCriticalType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.ehssCriticalTypeService()
          .create(this.ehssCriticalType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.ehssCriticalType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

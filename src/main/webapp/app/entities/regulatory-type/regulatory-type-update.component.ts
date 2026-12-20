import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IRegulatoryType, RegulatoryType } from '@/shared/model/regulatory-type.model';

import RegulatoryTypeService from './regulatory-type.service';

export default defineComponent({
  name: 'RegulatoryTypeUpdate',
  setup() {
    const regulatoryTypeService = inject('regulatoryTypeService', () => new RegulatoryTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const regulatoryType: Ref<IRegulatoryType> = ref(new RegulatoryType());

    const regulatoryTypes: Ref<IRegulatoryType[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveRegulatoryType = async regulatoryTypeId => {
      try {
        const res = await regulatoryTypeService().find(regulatoryTypeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        regulatoryType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.regulatoryTypeId) {
      retrieveRegulatoryType(route.params.regulatoryTypeId);
    }

    const initRelationships = () => {
      regulatoryTypeService()
        .retrieve()
        .then(res => {
          regulatoryTypes.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
      root: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      parentType: {},
    };
    const v$ = useVuelidate(validationRules, regulatoryType as any);
    v$.value.$validate();

    return {
      regulatoryTypeService,
      alertService,
      regulatoryType,
      previousState,
      isSaving,
      currentLanguage,
      regulatoryTypes,
      v$,
      ...useDateFormat({ entityRef: regulatoryType }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.regulatoryType.id) {
        this.regulatoryTypeService()
          .update(this.regulatoryType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.regulatoryType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.regulatoryTypeService()
          .create(this.regulatoryType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.regulatoryType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

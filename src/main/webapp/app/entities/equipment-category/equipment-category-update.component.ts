import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { EquipmentCategory, type IEquipmentCategory } from '@/shared/model/equipment-category.model';

import EquipmentCategoryService from './equipment-category.service';

export default defineComponent({
  name: 'EquipmentCategoryUpdate',
  setup() {
    const equipmentCategoryService = inject('equipmentCategoryService', () => new EquipmentCategoryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const equipmentCategory: Ref<IEquipmentCategory> = ref(new EquipmentCategory());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEquipmentCategory = async equipmentCategoryId => {
      try {
        const res = await equipmentCategoryService().find(equipmentCategoryId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        equipmentCategory.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentCategoryId) {
      retrieveEquipmentCategory(route.params.equipmentCategoryId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      description: {},
      code: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, equipmentCategory as any);
    v$.value.$validate();

    return {
      equipmentCategoryService,
      alertService,
      equipmentCategory,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: equipmentCategory }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.equipmentCategory.id) {
        this.equipmentCategoryService()
          .update(this.equipmentCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.equipmentCategory.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.equipmentCategoryService()
          .create(this.equipmentCategory)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.equipmentCategory.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

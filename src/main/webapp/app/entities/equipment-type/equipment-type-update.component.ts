import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { EquipmentType, type IEquipmentType } from '@/shared/model/equipment-type.model';

import EquipmentTypeService from './equipment-type.service';

export default defineComponent({
  name: 'EquipmentTypeUpdate',
  setup() {
    const equipmentTypeService = inject('equipmentTypeService', () => new EquipmentTypeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const equipmentType: Ref<IEquipmentType> = ref(new EquipmentType());

    const equipmentTypes: Ref<IEquipmentType[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEquipmentType = async equipmentTypeId => {
      try {
        const res = await equipmentTypeService().find(equipmentTypeId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        equipmentType.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentTypeId) {
      retrieveEquipmentType(route.params.equipmentTypeId);
    }

    const initRelationships = () => {
      equipmentTypeService()
        .retrieve()
        .then(res => {
          equipmentTypes.value = res.data;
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
      parentEquipmentType: {},
    };
    const v$ = useVuelidate(validationRules, equipmentType as any);
    v$.value.$validate();

    return {
      equipmentTypeService,
      alertService,
      equipmentType,
      previousState,
      isSaving,
      currentLanguage,
      equipmentTypes,
      v$,
      ...useDateFormat({ entityRef: equipmentType }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.equipmentType.id) {
        this.equipmentTypeService()
          .update(this.equipmentType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.equipmentType.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.equipmentTypeService()
          .create(this.equipmentType)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.equipmentType.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

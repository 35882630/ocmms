import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ISpecialEquipment, SpecialEquipment } from '@/shared/model/special-equipment.model';

import SpecialEquipmentService from './special-equipment.service';

export default defineComponent({
  name: 'SpecialEquipmentUpdate',
  setup() {
    const specialEquipmentService = inject('specialEquipmentService', () => new SpecialEquipmentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const specialEquipment: Ref<ISpecialEquipment> = ref(new SpecialEquipment());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveSpecialEquipment = async specialEquipmentId => {
      try {
        const res = await specialEquipmentService().find(specialEquipmentId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        specialEquipment.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.specialEquipmentId) {
      retrieveSpecialEquipment(route.params.specialEquipmentId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      buildDate: {},
      buildUnitName: {},
      buildUnitUnitCode: {},
      unitName: {},
      desUseDate: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, specialEquipment as any);
    v$.value.$validate();

    return {
      specialEquipmentService,
      alertService,
      specialEquipment,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: specialEquipment }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.specialEquipment.id) {
        this.specialEquipmentService()
          .update(this.specialEquipment)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.specialEquipment.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.specialEquipmentService()
          .create(this.specialEquipment)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.specialEquipment.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { EquipmentStatus, type IEquipmentStatus } from '@/shared/model/equipment-status.model';

import EquipmentStatusService from './equipment-status.service';

export default defineComponent({
  name: 'EquipmentStatusUpdate',
  setup() {
    const equipmentStatusService = inject('equipmentStatusService', () => new EquipmentStatusService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const equipmentStatus: Ref<IEquipmentStatus> = ref(new EquipmentStatus());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEquipmentStatus = async equipmentStatusId => {
      try {
        const res = await equipmentStatusService().find(equipmentStatusId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        equipmentStatus.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.equipmentStatusId) {
      retrieveEquipmentStatus(route.params.equipmentStatusId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, equipmentStatus as any);
    v$.value.$validate();

    return {
      equipmentStatusService,
      alertService,
      equipmentStatus,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: equipmentStatus }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.equipmentStatus.id) {
        this.equipmentStatusService()
          .update(this.equipmentStatus)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.equipmentStatus.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.equipmentStatusService()
          .create(this.equipmentStatus)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.equipmentStatus.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOtDevice, OtDevice } from '@/shared/model/ot-device.model';

import OtDeviceService from './ot-device.service';

export default defineComponent({
  name: 'OtDeviceUpdate',
  setup() {
    const otDeviceService = inject('otDeviceService', () => new OtDeviceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const otDevice: Ref<IOtDevice> = ref(new OtDevice());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOtDevice = async otDeviceId => {
      try {
        const res = await otDeviceService().find(otDeviceId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        otDevice.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.otDeviceId) {
      retrieveOtDevice(route.params.otDeviceId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      description: {},
      name: {},
      ipAddress: {},
      memo: {},
      model: {},
      location: {},
      subnetMask: {},
      userName: {},
      password: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, otDevice as any);
    v$.value.$validate();

    return {
      otDeviceService,
      alertService,
      otDevice,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: otDevice }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.otDevice.id) {
        this.otDeviceService()
          .update(this.otDevice)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.otDevice.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.otDeviceService()
          .create(this.otDevice)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.otDevice.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { AccessControlDoor, type IAccessControlDoor } from '@/shared/model/access-control-door.model';
import { DoorFunctionType } from '@/shared/model/enumerations/door-function-type.model';

import AccessControlDoorService from './access-control-door.service';

export default defineComponent({
  name: 'AccessControlDoorUpdate',
  setup() {
    const accessControlDoorService = inject('accessControlDoorService', () => new AccessControlDoorService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const accessControlDoor: Ref<IAccessControlDoor> = ref(new AccessControlDoor());
    const doorFunctionTypeValues: Ref<string[]> = ref(Object.keys(DoorFunctionType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveAccessControlDoor = async accessControlDoorId => {
      try {
        const res = await accessControlDoorService().find(accessControlDoorId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        accessControlDoor.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.accessControlDoorId) {
      retrieveAccessControlDoor(route.params.accessControlDoorId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      doorIndexCode: {},
      doorName: {},
      memo: {},
      description: {},
      functionType: {},
      inAndOutType: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, accessControlDoor as any);
    v$.value.$validate();

    return {
      accessControlDoorService,
      alertService,
      accessControlDoor,
      previousState,
      doorFunctionTypeValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: accessControlDoor }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.accessControlDoor.id) {
        this.accessControlDoorService()
          .update(this.accessControlDoor)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.accessControlDoor.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.accessControlDoorService()
          .create(this.accessControlDoor)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.accessControlDoor.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

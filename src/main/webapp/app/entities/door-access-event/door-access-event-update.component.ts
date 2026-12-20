import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DoorAccessEvent, type IDoorAccessEvent } from '@/shared/model/door-access-event.model';

import DoorAccessEventService from './door-access-event.service';

export default defineComponent({
  name: 'DoorAccessEventUpdate',
  setup() {
    const doorAccessEventService = inject('doorAccessEventService', () => new DoorAccessEventService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const doorAccessEvent: Ref<IDoorAccessEvent> = ref(new DoorAccessEvent());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDoorAccessEvent = async doorAccessEventId => {
      try {
        const res = await doorAccessEventService().find(doorAccessEventId);
        res.eventTime = new Date(res.eventTime);
        res.receiveTime = new Date(res.receiveTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        doorAccessEvent.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.doorAccessEventId) {
      retrieveDoorAccessEvent(route.params.doorAccessEventId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      eventId: {},
      eventName: {},
      eventTime: {},
      personId: {},
      cardNo: {},
      personName: {},
      orgIndexCode: {},
      orgName: {},
      doorName: {},
      doorIndexCode: {},
      doorRegionIndexCode: {},
      eventType: {},
      readerDevIndexCode: {},
      readerDevName: {},
      devIndexCode: {},
      jobNo: {},
      alarm: {},
      receiveTime: {},
      eventAlarm: {},
      inAndOutType: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, doorAccessEvent as any);
    v$.value.$validate();

    return {
      doorAccessEventService,
      alertService,
      doorAccessEvent,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: doorAccessEvent }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.doorAccessEvent.id) {
        this.doorAccessEventService()
          .update(this.doorAccessEvent)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.doorAccessEvent.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.doorAccessEventService()
          .create(this.doorAccessEvent)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.doorAccessEvent.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

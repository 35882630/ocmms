import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import EquipmentService from '@/entities/equipment/equipment.service';
import OtDeviceService from '@/entities/ot-device/ot-device.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IOtDevice } from '@/shared/model/ot-device.model';
import { type IProcessAlarmDefinition, ProcessAlarmDefinition } from '@/shared/model/process-alarm-definition.model';

import ProcessAlarmDefinitionService from './process-alarm-definition.service';

export default defineComponent({
  name: 'ProcessAlarmDefinitionUpdate',
  setup() {
    const processAlarmDefinitionService = inject('processAlarmDefinitionService', () => new ProcessAlarmDefinitionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const processAlarmDefinition: Ref<IProcessAlarmDefinition> = ref(new ProcessAlarmDefinition());

    const otDeviceService = inject('otDeviceService', () => new OtDeviceService());

    const otDevices: Ref<IOtDevice[]> = ref([]);

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProcessAlarmDefinition = async processAlarmDefinitionId => {
      try {
        const res = await processAlarmDefinitionService().find(processAlarmDefinitionId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        processAlarmDefinition.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.processAlarmDefinitionId) {
      retrieveProcessAlarmDefinition(route.params.processAlarmDefinitionId);
    }

    const initRelationships = () => {
      otDeviceService()
        .retrieve()
        .then(res => {
          otDevices.value = res.data;
        });
      equipmentService()
        .retrieve()
        .then(res => {
          equipments.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      setValue: {},
      lowLow: {},
      low: {},
      high: {},
      highHigh: {},
      description: {},
      alarmDeadband: {},
      onDelay: {},
      offDelay: {},
      alarmGroup: {},
      alarmMessage: {},
      interlockAction: {},
      recommendAction: {},
      memo: {},
      alarmAction: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      otDevice: {},
      equipment: {},
    };
    const v$ = useVuelidate(validationRules, processAlarmDefinition as any);
    v$.value.$validate();

    return {
      processAlarmDefinitionService,
      alertService,
      processAlarmDefinition,
      previousState,
      isSaving,
      currentLanguage,
      otDevices,
      equipments,
      v$,
      ...useDateFormat({ entityRef: processAlarmDefinition }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.processAlarmDefinition.id) {
        this.processAlarmDefinitionService()
          .update(this.processAlarmDefinition)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.processAlarmDefinition.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.processAlarmDefinitionService()
          .create(this.processAlarmDefinition)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.processAlarmDefinition.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

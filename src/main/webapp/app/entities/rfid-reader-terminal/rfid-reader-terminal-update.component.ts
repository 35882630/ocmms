import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import WarehouseService from '@/entities/warehouse/warehouse.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { RfidProtocol } from '@/shared/model/enumerations/rfid-protocol.model';
import { RfidTerminalType } from '@/shared/model/enumerations/rfid-terminal-type.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IRfidReaderTerminal, RfidReaderTerminal } from '@/shared/model/rfid-reader-terminal.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

import RfidReaderTerminalService from './rfid-reader-terminal.service';

export default defineComponent({
  name: 'RfidReaderTerminalUpdate',
  setup() {
    const rfidReaderTerminalService = inject('rfidReaderTerminalService', () => new RfidReaderTerminalService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const rfidReaderTerminal: Ref<IRfidReaderTerminal> = ref(new RfidReaderTerminal());

    const warehouseService = inject('warehouseService', () => new WarehouseService());

    const warehouses: Ref<IWarehouse[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);
    const rfidTerminalTypeValues: Ref<string[]> = ref(Object.keys(RfidTerminalType));
    const rfidProtocolValues: Ref<string[]> = ref(Object.keys(RfidProtocol));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveRfidReaderTerminal = async rfidReaderTerminalId => {
      try {
        const res = await rfidReaderTerminalService().find(rfidReaderTerminalId);
        res.lastHeartbeatAt = new Date(res.lastHeartbeatAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        rfidReaderTerminal.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rfidReaderTerminalId) {
      retrieveRfidReaderTerminal(route.params.rfidReaderTerminalId);
    }

    const initRelationships = () => {
      warehouseService()
        .retrieve()
        .then(res => {
          warehouses.value = res.data;
        });
      functionalLocationService()
        .retrieve()
        .then(res => {
          functionalLocations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      terminalCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      manufacturer: {},
      model: {},
      serialNumber: {},
      terminalType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      protocol: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      endpointUrl: {},
      credentialReference: {},
      decoderKey: {},
      configuration: {},
      antennaCount: {},
      firmwareVersion: {},
      enabled: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      lastHeartbeatAt: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      warehouse: {},
      functionalLocation: {},
    };
    const v$ = useVuelidate(validationRules, rfidReaderTerminal as any);
    v$.value.$validate();

    return {
      rfidReaderTerminalService,
      alertService,
      rfidReaderTerminal,
      previousState,
      rfidTerminalTypeValues,
      rfidProtocolValues,
      isSaving,
      currentLanguage,
      warehouses,
      functionalLocations,
      v$,
      ...useDateFormat({ entityRef: rfidReaderTerminal }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.rfidReaderTerminal.id) {
        this.rfidReaderTerminalService()
          .update(this.rfidReaderTerminal)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.rfidReaderTerminal.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.rfidReaderTerminalService()
          .create(this.rfidReaderTerminal)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.rfidReaderTerminal.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { type IRfidReaderTerminal } from '@/shared/model/rfid-reader-terminal.model';
import EquipmentService from '@/entities/equipment/equipment.service';
import { type IEquipment } from '@/shared/model/equipment.model';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import AccessControlDoorService from '@/entities/access-control-door/access-control-door.service';
import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import RfidReaderTerminalService from '@/entities/rfid-reader-terminal/rfid-reader-terminal.service';
import RfidTagService from '@/entities/rfid-tag/rfid-tag.service';
import WarehouseService from '@/entities/warehouse/warehouse.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IAccessControlDoor } from '@/shared/model/access-control-door.model';
import { RfidEventType } from '@/shared/model/enumerations/rfid-event-type.model';
import { RfidProcessingStatus } from '@/shared/model/enumerations/rfid-processing-status.model';
import { RfidTrackingStatus } from '@/shared/model/enumerations/rfid-tracking-status.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IRfidReadRecord, RfidReadRecord } from '@/shared/model/rfid-read-record.model';
import { type IRfidTag } from '@/shared/model/rfid-tag.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

import RfidReadRecordService from './rfid-read-record.service';

export default defineComponent({
  name: 'RfidReadRecordUpdate',
  setup() {
    const rfidReadRecordService = inject('rfidReadRecordService', () => new RfidReadRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const rfidReadRecord: Ref<IRfidReadRecord> = ref(new RfidReadRecord());

    const rfidTagService = inject('rfidTagService', () => new RfidTagService());

    const rfidTags: Ref<IRfidTag[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);

    const warehouseService = inject('warehouseService', () => new WarehouseService());

    const warehouses: Ref<IWarehouse[]> = ref([]);

    const rfidReaderTerminalService = inject('rfidReaderTerminalService', () => new RfidReaderTerminalService());

    const rfidReaderTerminals: Ref<IRfidReaderTerminal[]> = ref([]);

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const accessControlDoorService = inject('accessControlDoorService', () => new AccessControlDoorService());

    const accessControlDoors: Ref<IAccessControlDoor[]> = ref([]);
    const rfidEventTypeValues: Ref<string[]> = ref(Object.keys(RfidEventType));
    const rfidProcessingStatusValues: Ref<string[]> = ref(Object.keys(RfidProcessingStatus));
    const rfidTrackingStatusValues: Ref<string[]> = ref(Object.keys(RfidTrackingStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveRfidReadRecord = async rfidReadRecordId => {
      try {
        const res = await rfidReadRecordService().find(rfidReadRecordId);
        res.readAt = new Date(res.readAt);
        res.receivedAt = new Date(res.receivedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        rfidReadRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rfidReadRecordId) {
      retrieveRfidReadRecord(route.params.rfidReadRecordId);
    }

    const initRelationships = () => {
      rfidTagService()
        .retrieve()
        .then(res => {
          rfidTags.value = res.data;
        });
      functionalLocationService()
        .retrieve()
        .then(res => {
          functionalLocations.value = res.data;
        });
      warehouseService()
        .retrieve()
        .then(res => {
          warehouses.value = res.data;
        });
      rfidReaderTerminalService()
        .retrieve()
        .then(res => {
          rfidReaderTerminals.value = res.data;
        });
      equipmentService()
        .retrieve()
        .then(res => {
          equipments.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      accessControlDoorService()
        .retrieve()
        .then(res => {
          accessControlDoors.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      sourceEventId: {},
      tagUid: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      eventType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      readAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      receivedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      antennaNumber: {},
      signalStrength: {},
      frequencyMhz: {},
      rawPayload: {},
      processingStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      processingMessage: {},
      trackingStatusSnapshot: {},
      locationNameAtRead: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      rfidTag: {},
      functionalLocationAtRead: {},
      warehouseAtRead: {},
      terminal: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      equipment: {},
      member: {},
      accessControlDoor: {},
    };
    const v$ = useVuelidate(validationRules, rfidReadRecord as any);
    v$.value.$validate();

    return {
      rfidReadRecordService,
      alertService,
      rfidReadRecord,
      previousState,
      rfidEventTypeValues,
      rfidProcessingStatusValues,
      rfidTrackingStatusValues,
      isSaving,
      currentLanguage,
      rfidTags,
      functionalLocations,
      warehouses,
      rfidReaderTerminals,
      equipments,
      organizationMembers,
      accessControlDoors,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: rfidReadRecord }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.rfidReadRecord.id) {
        this.rfidReadRecordService()
          .update(this.rfidReadRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.rfidReadRecord.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.rfidReadRecordService()
          .create(this.rfidReadRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.rfidReadRecord.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});

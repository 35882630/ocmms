import { type IAccessControlDoor } from '@/shared/model/access-control-door.model';
import { type RfidEventType } from '@/shared/model/enumerations/rfid-event-type.model';
import { type RfidProcessingStatus } from '@/shared/model/enumerations/rfid-processing-status.model';
import { type RfidTrackingStatus } from '@/shared/model/enumerations/rfid-tracking-status.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IRfidReaderTerminal } from '@/shared/model/rfid-reader-terminal.model';
import { type IRfidTag } from '@/shared/model/rfid-tag.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';
export interface IRfidReadRecord {
  id?: number;
  sourceEventId?: string | null;
  tagUid?: string;
  eventType?: keyof typeof RfidEventType;
  readAt?: Date;
  receivedAt?: Date;
  antennaNumber?: number | null;
  signalStrength?: number | null;
  frequencyMhz?: number | null;
  rawPayload?: string | null;
  processingStatus?: keyof typeof RfidProcessingStatus;
  processingMessage?: string | null;
  trackingStatusSnapshot?: keyof typeof RfidTrackingStatus | null;
  locationNameAtRead?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  rfidTag?: IRfidTag | null;
  functionalLocationAtRead?: IFunctionalLocation | null;
  warehouseAtRead?: IWarehouse | null;
  terminal?: IRfidReaderTerminal;
  equipment?: IEquipment | null;
  member?: IOrganizationMember | null;
  accessControlDoor?: IAccessControlDoor | null;
}

export class RfidReadRecord implements IRfidReadRecord {
  constructor(
    public id?: number,
    public sourceEventId?: string | null,
    public tagUid?: string,
    public eventType?: keyof typeof RfidEventType,
    public readAt?: Date,
    public receivedAt?: Date,
    public antennaNumber?: number | null,
    public signalStrength?: number | null,
    public frequencyMhz?: number | null,
    public rawPayload?: string | null,
    public processingStatus?: keyof typeof RfidProcessingStatus,
    public processingMessage?: string | null,
    public trackingStatusSnapshot?: keyof typeof RfidTrackingStatus | null,
    public locationNameAtRead?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public rfidTag?: IRfidTag | null,
    public functionalLocationAtRead?: IFunctionalLocation | null,
    public warehouseAtRead?: IWarehouse | null,
    public terminal?: IRfidReaderTerminal,
    public equipment?: IEquipment | null,
    public member?: IOrganizationMember | null,
    public accessControlDoor?: IAccessControlDoor | null,
  ) {}
}

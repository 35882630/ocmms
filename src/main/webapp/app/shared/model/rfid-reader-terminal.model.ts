import { type RfidProtocol } from '@/shared/model/enumerations/rfid-protocol.model';
import { type RfidTerminalType } from '@/shared/model/enumerations/rfid-terminal-type.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

export interface IRfidReaderTerminal {
  id?: number;
  terminalCode?: string;
  name?: string;
  manufacturer?: string | null;
  model?: string | null;
  serialNumber?: string | null;
  terminalType?: keyof typeof RfidTerminalType;
  protocol?: keyof typeof RfidProtocol;
  endpointUrl?: string | null;
  credentialReference?: string | null;
  decoderKey?: string | null;
  configuration?: string | null;
  antennaCount?: number | null;
  firmwareVersion?: string | null;
  enabled?: boolean;
  lastHeartbeatAt?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  warehouse?: IWarehouse | null;
  functionalLocation?: IFunctionalLocation | null;
}

export class RfidReaderTerminal implements IRfidReaderTerminal {
  constructor(
    public id?: number,
    public terminalCode?: string,
    public name?: string,
    public manufacturer?: string | null,
    public model?: string | null,
    public serialNumber?: string | null,
    public terminalType?: keyof typeof RfidTerminalType,
    public protocol?: keyof typeof RfidProtocol,
    public endpointUrl?: string | null,
    public credentialReference?: string | null,
    public decoderKey?: string | null,
    public configuration?: string | null,
    public antennaCount?: number | null,
    public firmwareVersion?: string | null,
    public enabled?: boolean,
    public lastHeartbeatAt?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public warehouse?: IWarehouse | null,
    public functionalLocation?: IFunctionalLocation | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}

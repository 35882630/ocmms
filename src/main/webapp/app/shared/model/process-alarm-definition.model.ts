import { type IEquipment } from '@/shared/model/equipment.model';
import { type IOtDevice } from '@/shared/model/ot-device.model';

export interface IProcessAlarmDefinition {
  id?: number;
  setValue?: number | null;
  lowLow?: number | null;
  low?: number | null;
  high?: number | null;
  highHigh?: number | null;
  description?: string | null;
  alarmDeadband?: number | null;
  onDelay?: number | null;
  offDelay?: number | null;
  alarmGroup?: string | null;
  alarmMessage?: string | null;
  interlockAction?: string | null;
  recommendAction?: string | null;
  memo?: string | null;
  alarmAction?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  otDevice?: IOtDevice | null;
  equipment?: IEquipment | null;
}

export class ProcessAlarmDefinition implements IProcessAlarmDefinition {
  constructor(
    public id?: number,
    public setValue?: number | null,
    public lowLow?: number | null,
    public low?: number | null,
    public high?: number | null,
    public highHigh?: number | null,
    public description?: string | null,
    public alarmDeadband?: number | null,
    public onDelay?: number | null,
    public offDelay?: number | null,
    public alarmGroup?: string | null,
    public alarmMessage?: string | null,
    public interlockAction?: string | null,
    public recommendAction?: string | null,
    public memo?: string | null,
    public alarmAction?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public otDevice?: IOtDevice | null,
    public equipment?: IEquipment | null,
  ) {}
}

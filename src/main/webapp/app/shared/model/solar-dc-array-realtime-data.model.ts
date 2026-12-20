import { type ISolarDcArray } from '@/shared/model/solar-dc-array.model';

export interface ISolarDcArrayRealtimeData {
  id?: number;
  sampledAt?: Date;
  voltageV?: number | null;
  currentA?: number | null;
  powerKw?: number | null;
  normalizedOutputPct?: number | null;
  alarmCode?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  dcArray?: ISolarDcArray;
}

export class SolarDcArrayRealtimeData implements ISolarDcArrayRealtimeData {
  constructor(
    public id?: number,
    public sampledAt?: Date,
    public voltageV?: number | null,
    public currentA?: number | null,
    public powerKw?: number | null,
    public normalizedOutputPct?: number | null,
    public alarmCode?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public dcArray?: ISolarDcArray,
  ) {}
}

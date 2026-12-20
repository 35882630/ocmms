import { type SolarInverterStatus } from '@/shared/model/enumerations/solar-inverter-status.model';
import { type ISolarPowerStation } from '@/shared/model/solar-power-station.model';

export interface ISolarInverter {
  id?: number;
  inverterCode?: string;
  serialNumber?: string | null;
  manufacturer?: string | null;
  model?: string | null;
  ratedAcPowerKw?: number;
  maxDcInputPowerKw?: number | null;
  ratedEfficiencyPct?: number | null;
  mpptCount?: number | null;
  commissionedAt?: Date | null;
  status?: keyof typeof SolarInverterStatus;
  lastCommunicationAt?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  station?: ISolarPowerStation;
}

export class SolarInverter implements ISolarInverter {
  constructor(
    public id?: number,
    public inverterCode?: string,
    public serialNumber?: string | null,
    public manufacturer?: string | null,
    public model?: string | null,
    public ratedAcPowerKw?: number,
    public maxDcInputPowerKw?: number | null,
    public ratedEfficiencyPct?: number | null,
    public mpptCount?: number | null,
    public commissionedAt?: Date | null,
    public status?: keyof typeof SolarInverterStatus,
    public lastCommunicationAt?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public station?: ISolarPowerStation,
  ) {}
}

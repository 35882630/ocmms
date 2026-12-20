import { type SolarGenerationPeriod } from '@/shared/model/enumerations/solar-generation-period.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';

export interface ISolarGenerationHistory {
  id?: number;
  periodType?: keyof typeof SolarGenerationPeriod;
  periodStart?: Date;
  periodEnd?: Date;
  energyKwh?: number;
  maxPowerKw?: number | null;
  averagePowerKw?: number | null;
  installedDcCapacityKwSnapshot?: number | null;
  specificYieldKwhPerKw?: number | null;
  performanceRatioPct?: number | null;
  availabilityPct?: number | null;
  faultCount?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  inverter?: ISolarInverter;
}

export class SolarGenerationHistory implements ISolarGenerationHistory {
  constructor(
    public id?: number,
    public periodType?: keyof typeof SolarGenerationPeriod,
    public periodStart?: Date,
    public periodEnd?: Date,
    public energyKwh?: number,
    public maxPowerKw?: number | null,
    public averagePowerKw?: number | null,
    public installedDcCapacityKwSnapshot?: number | null,
    public specificYieldKwhPerKw?: number | null,
    public performanceRatioPct?: number | null,
    public availabilityPct?: number | null,
    public faultCount?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public inverter?: ISolarInverter,
  ) {}
}

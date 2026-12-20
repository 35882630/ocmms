import { type SolarCommunicationStatus } from '@/shared/model/enumerations/solar-communication-status.model';
import { type SolarOperationState } from '@/shared/model/enumerations/solar-operation-state.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';

export interface ISolarInverterRealtimeData {
  id?: number;
  sampledAt?: Date;
  receivedAt?: Date;
  dcPowerKw?: number | null;
  acPowerKw?: number | null;
  dailyEnergyKwh?: number | null;
  totalEnergyKwh?: number | null;
  irradianceWm2?: number | null;
  moduleTemperatureC?: number | null;
  ambientTemperatureC?: number | null;
  gridVoltageV?: number | null;
  gridFrequencyHz?: number | null;
  powerFactor?: number | null;
  conversionEfficiencyPct?: number | null;
  performanceRatioPct?: number | null;
  installedDcCapacityKwSnapshot?: number | null;
  operationState?: keyof typeof SolarOperationState;
  communicationStatus?: keyof typeof SolarCommunicationStatus;
  faultCode?: string | null;
  dataQuality?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  inverter?: ISolarInverter;
}

export class SolarInverterRealtimeData implements ISolarInverterRealtimeData {
  constructor(
    public id?: number,
    public sampledAt?: Date,
    public receivedAt?: Date,
    public dcPowerKw?: number | null,
    public acPowerKw?: number | null,
    public dailyEnergyKwh?: number | null,
    public totalEnergyKwh?: number | null,
    public irradianceWm2?: number | null,
    public moduleTemperatureC?: number | null,
    public ambientTemperatureC?: number | null,
    public gridVoltageV?: number | null,
    public gridFrequencyHz?: number | null,
    public powerFactor?: number | null,
    public conversionEfficiencyPct?: number | null,
    public performanceRatioPct?: number | null,
    public installedDcCapacityKwSnapshot?: number | null,
    public operationState?: keyof typeof SolarOperationState,
    public communicationStatus?: keyof typeof SolarCommunicationStatus,
    public faultCode?: string | null,
    public dataQuality?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public inverter?: ISolarInverter,
  ) {}
}

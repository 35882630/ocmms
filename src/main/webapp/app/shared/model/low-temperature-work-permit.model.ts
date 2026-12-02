import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface ILowTemperatureWorkPermit {
  id?: number;
  workTemperatureCelsius?: number;
  exposureDurationMinutes?: number;
  thermalProtectionAvailable?: boolean;
  warmUpBreakPlan?: string;
  emergencyWarmingPlan?: string;
  buddySystemRequired?: boolean;
  buddyAssigned?: boolean;
  workPermit?: IWorkPermit;
}

export class LowTemperatureWorkPermit implements ILowTemperatureWorkPermit {
  constructor(
    public id?: number,
    public workTemperatureCelsius?: number,
    public exposureDurationMinutes?: number,
    public thermalProtectionAvailable?: boolean,
    public warmUpBreakPlan?: string,
    public emergencyWarmingPlan?: string,
    public buddySystemRequired?: boolean,
    public buddyAssigned?: boolean,
    public workPermit?: IWorkPermit,
  ) {
    this.thermalProtectionAvailable = this.thermalProtectionAvailable ?? false;
    this.buddySystemRequired = this.buddySystemRequired ?? false;
    this.buddyAssigned = this.buddyAssigned ?? false;
  }
}

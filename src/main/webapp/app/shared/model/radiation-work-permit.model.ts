import { type RadiationType } from '@/shared/model/enumerations/radiation-type.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IRadiationWorkPermit {
  id?: number;
  radiationSource?: string;
  radiationType?: keyof typeof RadiationType;
  doseRateMicrosievertPerHour?: number;
  dosimeterRequired?: boolean;
  dosimeterAvailable?: boolean;
  radiationSurveyCompleted?: boolean;
  controlledAreaEstablished?: boolean;
  radiationSafetyOfficer?: string;
  emergencyPlan?: string;
  workPermit?: IWorkPermit;
}

export class RadiationWorkPermit implements IRadiationWorkPermit {
  constructor(
    public id?: number,
    public radiationSource?: string,
    public radiationType?: keyof typeof RadiationType,
    public doseRateMicrosievertPerHour?: number,
    public dosimeterRequired?: boolean,
    public dosimeterAvailable?: boolean,
    public radiationSurveyCompleted?: boolean,
    public controlledAreaEstablished?: boolean,
    public radiationSafetyOfficer?: string,
    public emergencyPlan?: string,
    public workPermit?: IWorkPermit,
  ) {
    this.dosimeterRequired = this.dosimeterRequired ?? false;
    this.dosimeterAvailable = this.dosimeterAvailable ?? false;
    this.radiationSurveyCompleted = this.radiationSurveyCompleted ?? false;
    this.controlledAreaEstablished = this.controlledAreaEstablished ?? false;
  }
}

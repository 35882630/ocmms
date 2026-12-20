import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';
import { type IncidentCategory } from '@/shared/model/enumerations/incident-category.model';
import { type IncidentSeverity } from '@/shared/model/enumerations/incident-severity.model';
import { type IncidentType } from '@/shared/model/enumerations/incident-type.model';
import { type ObservationStatus } from '@/shared/model/enumerations/observation-status.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
export interface IObservationHazardous {
  id?: number;
  description?: string | null;
  submitDate?: Date | null;
  observationDateTime?: Date | null;
  highPotential?: boolean | null;
  memo?: string | null;
  rewardPoint?: number | null;
  plannedCompletionTime?: Date | null;
  overDue?: boolean | null;
  actualCompletionTime?: Date | null;
  code?: string | null;
  severity?: keyof typeof IncidentSeverity | null;
  category?: keyof typeof IncidentCategory | null;
  type?: keyof typeof IncidentType | null;
  status?: keyof typeof ObservationStatus | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  submitter?: IOrganizationMember | null;
  owner?: IOrganizationMember | null;
  functionalLocation?: IFunctionalLocation | null;
  equipment?: IEquipment | null;
  abcIndicator?: IAbcIndicator | null;
}

export class ObservationHazardous implements IObservationHazardous {
  constructor(
    public id?: number,
    public description?: string | null,
    public submitDate?: Date | null,
    public observationDateTime?: Date | null,
    public highPotential?: boolean | null,
    public memo?: string | null,
    public rewardPoint?: number | null,
    public plannedCompletionTime?: Date | null,
    public overDue?: boolean | null,
    public actualCompletionTime?: Date | null,
    public code?: string | null,
    public severity?: keyof typeof IncidentSeverity | null,
    public category?: keyof typeof IncidentCategory | null,
    public type?: keyof typeof IncidentType | null,
    public status?: keyof typeof ObservationStatus | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public submitter?: IOrganizationMember | null,
    public owner?: IOrganizationMember | null,
    public functionalLocation?: IFunctionalLocation | null,
    public equipment?: IEquipment | null,
    public abcIndicator?: IAbcIndicator | null,
  ) {
    this.highPotential = this.highPotential ?? false;
    this.overDue = this.overDue ?? false;
  }
}

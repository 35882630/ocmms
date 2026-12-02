import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IObservationHazardous } from '@/shared/model/observation-hazardous.model';
import { type IObservationStatus } from '@/shared/model/observation-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkTaskCategory } from '@/shared/model/work-task-category.model';
import { type IWorkTaskPriority } from '@/shared/model/work-task-priority.model';

export interface IWorkTask {
  id?: number;
  taskNumber?: string | null;
  description?: string | null;
  memo?: string | null;
  plannedCompletionDate?: Date | null;
  actualCompletionDate?: Date | null;
  observationHazardous?: IObservationHazardous | null;
  functionalLocation?: IFunctionalLocation | null;
  equipment?: IEquipment | null;
  workTaskPriority?: IWorkTaskPriority | null;
  owner?: IOrganizationMember | null;
  observationStatus?: IObservationStatus | null;
  approver?: IOrganizationMember | null;
  workTaskCategorieses?: IWorkTaskCategory[] | null;
}

export class WorkTask implements IWorkTask {
  constructor(
    public id?: number,
    public taskNumber?: string | null,
    public description?: string | null,
    public memo?: string | null,
    public plannedCompletionDate?: Date | null,
    public actualCompletionDate?: Date | null,
    public observationHazardous?: IObservationHazardous | null,
    public functionalLocation?: IFunctionalLocation | null,
    public equipment?: IEquipment | null,
    public workTaskPriority?: IWorkTaskPriority | null,
    public owner?: IOrganizationMember | null,
    public observationStatus?: IObservationStatus | null,
    public approver?: IOrganizationMember | null,
    public workTaskCategorieses?: IWorkTaskCategory[] | null,
  ) {}
}

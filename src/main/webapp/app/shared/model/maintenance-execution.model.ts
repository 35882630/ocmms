import { type MaintenanceExecutionStatus } from '@/shared/model/enumerations/maintenance-execution-status.model';
import { type MaintenanceResultStatus } from '@/shared/model/enumerations/maintenance-result-status.model';
import { type IEquipmentMaintenancePlan } from '@/shared/model/equipment-maintenance-plan.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface IMaintenanceExecution {
  id?: number;
  executionCode?: string;
  status?: keyof typeof MaintenanceExecutionStatus;
  result?: keyof typeof MaintenanceResultStatus | null;
  actualStart?: Date | null;
  actualFinish?: Date | null;
  findings?: string | null;
  workPerformed?: string | null;
  downtimeMinutes?: number | null;
  laborHours?: number | null;
  totalCost?: number | null;
  followUpRequired?: boolean;
  followUpDescription?: string | null;
  signoffNotes?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  plan?: IEquipmentMaintenancePlan;
  executedBy?: IOrganizationMember | null;
}

export class MaintenanceExecution implements IMaintenanceExecution {
  constructor(
    public id?: number,
    public executionCode?: string,
    public status?: keyof typeof MaintenanceExecutionStatus,
    public result?: keyof typeof MaintenanceResultStatus | null,
    public actualStart?: Date | null,
    public actualFinish?: Date | null,
    public findings?: string | null,
    public workPerformed?: string | null,
    public downtimeMinutes?: number | null,
    public laborHours?: number | null,
    public totalCost?: number | null,
    public followUpRequired?: boolean,
    public followUpDescription?: string | null,
    public signoffNotes?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public plan?: IEquipmentMaintenancePlan,
    public executedBy?: IOrganizationMember | null,
  ) {
    this.followUpRequired = this.followUpRequired ?? false;
  }
}

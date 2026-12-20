import { type EquipmentMaintenanceType } from '@/shared/model/enumerations/equipment-maintenance-type.model';
import { type MaintenanceIntervalUnit } from '@/shared/model/enumerations/maintenance-interval-unit.model';
import { type MaintenancePlanStatus } from '@/shared/model/enumerations/maintenance-plan-status.model';
import { type MaintenanceTriggerSource } from '@/shared/model/enumerations/maintenance-trigger-source.model';
import { type ProjectPriority } from '@/shared/model/enumerations/project-priority.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IInspectionStandard } from '@/shared/model/inspection-standard.model';
import { type IMaintenanceConditionRule } from '@/shared/model/maintenance-condition-rule.model';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOverhaulStandard } from '@/shared/model/overhaul-standard.model';

export interface IEquipmentMaintenancePlan {
  id?: number;
  planCode?: string;
  title?: string;
  planType?: keyof typeof EquipmentMaintenanceType;
  status?: keyof typeof MaintenancePlanStatus;
  triggerSource?: keyof typeof MaintenanceTriggerSource;
  priority?: keyof typeof ProjectPriority;
  plannedStart?: Date;
  plannedFinish?: Date | null;
  triggeredAt?: Date | null;
  triggerDescription?: string | null;
  triggerValue?: number | null;
  estimatedDurationHours?: number | null;
  recurrenceValue?: number | null;
  recurrenceUnit?: keyof typeof MaintenanceIntervalUnit | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  equipment?: IEquipment;
  inspectionStandard?: IInspectionStandard | null;
  maintenanceStandard?: IMaintenanceStandard | null;
  conditionRule?: IMaintenanceConditionRule | null;
  overhaulStandard?: IOverhaulStandard | null;
  assignedTo?: IOrganizationMember | null;
}

export class EquipmentMaintenancePlan implements IEquipmentMaintenancePlan {
  constructor(
    public id?: number,
    public planCode?: string,
    public title?: string,
    public planType?: keyof typeof EquipmentMaintenanceType,
    public status?: keyof typeof MaintenancePlanStatus,
    public triggerSource?: keyof typeof MaintenanceTriggerSource,
    public priority?: keyof typeof ProjectPriority,
    public plannedStart?: Date,
    public plannedFinish?: Date | null,
    public triggeredAt?: Date | null,
    public triggerDescription?: string | null,
    public triggerValue?: number | null,
    public estimatedDurationHours?: number | null,
    public recurrenceValue?: number | null,
    public recurrenceUnit?: keyof typeof MaintenanceIntervalUnit | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public equipment?: IEquipment,
    public inspectionStandard?: IInspectionStandard | null,
    public maintenanceStandard?: IMaintenanceStandard | null,
    public conditionRule?: IMaintenanceConditionRule | null,
    public overhaulStandard?: IOverhaulStandard | null,
    public assignedTo?: IOrganizationMember | null,
  ) {}
}

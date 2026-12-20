import { type ProjectResourceStatus } from '@/shared/model/enumerations/project-resource-status.model';
import { type ProjectResourceType } from '@/shared/model/enumerations/project-resource-type.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectTask } from '@/shared/model/project-task.model';
import { type IProject } from '@/shared/model/project.model';
export interface IProjectResourceAllocation {
  id?: number;
  allocationCode?: string;
  resourceType?: keyof typeof ProjectResourceType;
  resourceName?: string;
  plannedQuantity?: number | null;
  actualQuantity?: number | null;
  unit?: string | null;
  plannedHours?: number | null;
  actualHours?: number | null;
  plannedCost?: number | null;
  actualCost?: number | null;
  assignedFrom?: Date | null;
  assignedTo?: Date | null;
  status?: keyof typeof ProjectResourceStatus;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  project?: IProject;
  projectTask?: IProjectTask | null;
  member?: IOrganizationMember | null;
  equipment?: IEquipment | null;
  materialInventory?: IMaterialInventory | null;
}

export class ProjectResourceAllocation implements IProjectResourceAllocation {
  constructor(
    public id?: number,
    public allocationCode?: string,
    public resourceType?: keyof typeof ProjectResourceType,
    public resourceName?: string,
    public plannedQuantity?: number | null,
    public actualQuantity?: number | null,
    public unit?: string | null,
    public plannedHours?: number | null,
    public actualHours?: number | null,
    public plannedCost?: number | null,
    public actualCost?: number | null,
    public assignedFrom?: Date | null,
    public assignedTo?: Date | null,
    public status?: keyof typeof ProjectResourceStatus,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public project?: IProject,
    public projectTask?: IProjectTask | null,
    public member?: IOrganizationMember | null,
    public equipment?: IEquipment | null,
    public materialInventory?: IMaterialInventory | null,
  ) {}
}

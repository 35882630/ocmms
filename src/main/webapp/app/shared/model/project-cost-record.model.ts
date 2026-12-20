import { type ICurrency } from '@/shared/model/currency.model';
import { type ProjectCostStatus } from '@/shared/model/enumerations/project-cost-status.model';
import { type ProjectCostType } from '@/shared/model/enumerations/project-cost-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectResourceAllocation } from '@/shared/model/project-resource-allocation.model';
import { type IProjectTask } from '@/shared/model/project-task.model';
import { type IProject } from '@/shared/model/project.model';
export interface IProjectCostRecord {
  id?: number;
  costCode?: string;
  costType?: keyof typeof ProjectCostType;
  incurredAt?: Date;
  amount?: number;
  taxAmount?: number | null;
  invoiceNumber?: string | null;
  vendorName?: string | null;
  description?: string | null;
  status?: keyof typeof ProjectCostStatus;
  recordedAt?: Date;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  project?: IProject;
  projectTask?: IProjectTask | null;
  resourceAllocation?: IProjectResourceAllocation | null;
  currency?: ICurrency;
  approvedBy?: IOrganizationMember | null;
}

export class ProjectCostRecord implements IProjectCostRecord {
  constructor(
    public id?: number,
    public costCode?: string,
    public costType?: keyof typeof ProjectCostType,
    public incurredAt?: Date,
    public amount?: number,
    public taxAmount?: number | null,
    public invoiceNumber?: string | null,
    public vendorName?: string | null,
    public description?: string | null,
    public status?: keyof typeof ProjectCostStatus,
    public recordedAt?: Date,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public project?: IProject,
    public projectTask?: IProjectTask | null,
    public resourceAllocation?: IProjectResourceAllocation | null,
    public currency?: ICurrency,
    public approvedBy?: IOrganizationMember | null,
  ) {}
}

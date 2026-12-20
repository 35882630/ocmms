import { type ProjectPriority } from '@/shared/model/enumerations/project-priority.model';
import { type ProjectStatus } from '@/shared/model/enumerations/project-status.model';
import { type ProjectType } from '@/shared/model/enumerations/project-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';

export interface IProject {
  id?: number;
  projectCode?: string;
  name?: string;
  projectType?: keyof typeof ProjectType;
  status?: keyof typeof ProjectStatus;
  priority?: keyof typeof ProjectPriority;
  description?: string | null;
  plannedStart?: Date | null;
  plannedFinish?: Date | null;
  actualStart?: Date | null;
  actualFinish?: Date | null;
  approvedBudget?: number | null;
  forecastCost?: number | null;
  actualCost?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  manager?: IOrganizationMember;
  sponsor?: IOrganizationMember | null;
  customer?: IOrganization | null;
}

export class Project implements IProject {
  constructor(
    public id?: number,
    public projectCode?: string,
    public name?: string,
    public projectType?: keyof typeof ProjectType,
    public status?: keyof typeof ProjectStatus,
    public priority?: keyof typeof ProjectPriority,
    public description?: string | null,
    public plannedStart?: Date | null,
    public plannedFinish?: Date | null,
    public actualStart?: Date | null,
    public actualFinish?: Date | null,
    public approvedBudget?: number | null,
    public forecastCost?: number | null,
    public actualCost?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public manager?: IOrganizationMember,
    public sponsor?: IOrganizationMember | null,
    public customer?: IOrganization | null,
  ) {}
}

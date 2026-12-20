import { type ProjectPlanStatus } from '@/shared/model/enumerations/project-plan-status.model';
import { type ProjectPlanType } from '@/shared/model/enumerations/project-plan-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProject } from '@/shared/model/project.model';

export interface IProjectPlan {
  id?: number;
  planCode?: string;
  versionNumber?: number;
  planType?: keyof typeof ProjectPlanType;
  status?: keyof typeof ProjectPlanStatus;
  plannedStart?: Date | null;
  plannedFinish?: Date | null;
  baselineStart?: Date | null;
  baselineFinish?: Date | null;
  budgetBaseline?: number | null;
  approvedAt?: Date | null;
  changeSummary?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  project?: IProject;
  approvedBy?: IOrganizationMember | null;
}

export class ProjectPlan implements IProjectPlan {
  constructor(
    public id?: number,
    public planCode?: string,
    public versionNumber?: number,
    public planType?: keyof typeof ProjectPlanType,
    public status?: keyof typeof ProjectPlanStatus,
    public plannedStart?: Date | null,
    public plannedFinish?: Date | null,
    public baselineStart?: Date | null,
    public baselineFinish?: Date | null,
    public budgetBaseline?: number | null,
    public approvedAt?: Date | null,
    public changeSummary?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public project?: IProject,
    public approvedBy?: IOrganizationMember | null,
  ) {}
}

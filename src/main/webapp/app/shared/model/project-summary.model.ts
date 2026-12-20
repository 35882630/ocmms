import { type ProjectStatus } from '@/shared/model/enumerations/project-status.model';
import { type ProjectSummaryType } from '@/shared/model/enumerations/project-summary-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProject } from '@/shared/model/project.model';

export interface IProjectSummary {
  id?: number;
  summaryCode?: string;
  summaryType?: keyof typeof ProjectSummaryType;
  periodStart?: Date | null;
  periodEnd?: Date | null;
  overallStatus?: keyof typeof ProjectStatus;
  executiveSummary?: string;
  completedMilestones?: string | null;
  risksAndIssues?: string | null;
  lessonsLearned?: string | null;
  nextSteps?: string | null;
  finalCost?: number | null;
  reportedAt?: Date;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  project?: IProject;
  reportedBy?: IOrganizationMember;
}

export class ProjectSummary implements IProjectSummary {
  constructor(
    public id?: number,
    public summaryCode?: string,
    public summaryType?: keyof typeof ProjectSummaryType,
    public periodStart?: Date | null,
    public periodEnd?: Date | null,
    public overallStatus?: keyof typeof ProjectStatus,
    public executiveSummary?: string,
    public completedMilestones?: string | null,
    public risksAndIssues?: string | null,
    public lessonsLearned?: string | null,
    public nextSteps?: string | null,
    public finalCost?: number | null,
    public reportedAt?: Date,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public project?: IProject,
    public reportedBy?: IOrganizationMember,
  ) {}
}

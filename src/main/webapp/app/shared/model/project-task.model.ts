import { type ProjectPriority } from '@/shared/model/enumerations/project-priority.model';
import { type ProjectTaskStatus } from '@/shared/model/enumerations/project-task-status.model';
import { type ProjectTaskType } from '@/shared/model/enumerations/project-task-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectPlan } from '@/shared/model/project-plan.model';
import { type IProject } from '@/shared/model/project.model';
export interface IProjectTask {
  id?: number;
  taskCode?: string;
  wbsCode?: string;
  name?: string;
  description?: string | null;
  taskType?: keyof typeof ProjectTaskType;
  status?: keyof typeof ProjectTaskStatus;
  priority?: keyof typeof ProjectPriority;
  sortOrder?: number | null;
  plannedStart?: Date | null;
  plannedFinish?: Date | null;
  baselineStart?: Date | null;
  baselineFinish?: Date | null;
  actualStart?: Date | null;
  actualFinish?: Date | null;
  progressPct?: number | null;
  estimatedHours?: number | null;
  actualHours?: number | null;
  plannedCost?: number | null;
  actualCost?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  project?: IProject;
  plan?: IProjectPlan;
  parent?: IProjectTask | null;
  assignee?: IOrganizationMember | null;
}

export class ProjectTask implements IProjectTask {
  constructor(
    public id?: number,
    public taskCode?: string,
    public wbsCode?: string,
    public name?: string,
    public description?: string | null,
    public taskType?: keyof typeof ProjectTaskType,
    public status?: keyof typeof ProjectTaskStatus,
    public priority?: keyof typeof ProjectPriority,
    public sortOrder?: number | null,
    public plannedStart?: Date | null,
    public plannedFinish?: Date | null,
    public baselineStart?: Date | null,
    public baselineFinish?: Date | null,
    public actualStart?: Date | null,
    public actualFinish?: Date | null,
    public progressPct?: number | null,
    public estimatedHours?: number | null,
    public actualHours?: number | null,
    public plannedCost?: number | null,
    public actualCost?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public project?: IProject,
    public plan?: IProjectPlan,
    public parent?: IProjectTask | null,
    public assignee?: IOrganizationMember | null,
  ) {}
}

import { type ProjectExecutionStatus } from '@/shared/model/enumerations/project-execution-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectTask } from '@/shared/model/project-task.model';

export interface IProjectExecutionRecord {
  id?: number;
  executionDate?: Date;
  progressPct?: number | null;
  workedHours?: number | null;
  completedWork?: string | null;
  issues?: string | null;
  nextSteps?: string | null;
  status?: keyof typeof ProjectExecutionStatus;
  recordedAt?: Date;
  projectTask?: IProjectTask;
  recordedBy?: IOrganizationMember;
}

export class ProjectExecutionRecord implements IProjectExecutionRecord {
  constructor(
    public id?: number,
    public executionDate?: Date,
    public progressPct?: number | null,
    public workedHours?: number | null,
    public completedWork?: string | null,
    public issues?: string | null,
    public nextSteps?: string | null,
    public status?: keyof typeof ProjectExecutionStatus,
    public recordedAt?: Date,
    public projectTask?: IProjectTask,
    public recordedBy?: IOrganizationMember,
  ) {}
}

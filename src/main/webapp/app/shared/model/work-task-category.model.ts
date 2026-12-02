import { type IWorkTask } from '@/shared/model/work-task.model';

export interface IWorkTaskCategory {
  id?: number;
  code?: string | null;
  description?: string | null;
  workTasks?: IWorkTask[] | null;
}

export class WorkTaskCategory implements IWorkTaskCategory {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public workTasks?: IWorkTask[] | null,
  ) {}
}

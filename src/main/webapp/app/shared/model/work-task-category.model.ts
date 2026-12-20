import { type IWorkTask } from '@/shared/model/work-task.model';

export interface IWorkTaskCategory {
  id?: number;
  code?: string | null;
  description?: string | null;
  showInDropdown?: boolean | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workTasks?: IWorkTask[] | null;
}

export class WorkTaskCategory implements IWorkTaskCategory {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public showInDropdown?: boolean | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workTasks?: IWorkTask[] | null,
  ) {
    this.showInDropdown = this.showInDropdown ?? false;
  }
}

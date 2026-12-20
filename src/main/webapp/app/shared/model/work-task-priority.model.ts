export interface IWorkTaskPriority {
  id?: number;
  priority?: string | null;
  schedule?: string | null;
  complete?: string | null;
  description?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class WorkTaskPriority implements IWorkTaskPriority {
  constructor(
    public id?: number,
    public priority?: string | null,
    public schedule?: string | null,
    public complete?: string | null,
    public description?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}

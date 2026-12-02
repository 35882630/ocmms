export interface IWorkTaskPriority {
  id?: number;
  priority?: string | null;
  schedule?: string | null;
  complete?: string | null;
  description?: string | null;
}

export class WorkTaskPriority implements IWorkTaskPriority {
  constructor(
    public id?: number,
    public priority?: string | null,
    public schedule?: string | null,
    public complete?: string | null,
    public description?: string | null,
  ) {}
}

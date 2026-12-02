export interface IIncidentCategory {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class IncidentCategory implements IIncidentCategory {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

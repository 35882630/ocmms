export interface IIncidentSeverity {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class IncidentSeverity implements IIncidentSeverity {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

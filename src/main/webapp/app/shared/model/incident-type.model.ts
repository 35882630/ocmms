export interface IIncidentType {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class IncidentType implements IIncidentType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

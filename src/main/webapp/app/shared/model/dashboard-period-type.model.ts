export interface IDashboardPeriodType {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class DashboardPeriodType implements IDashboardPeriodType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

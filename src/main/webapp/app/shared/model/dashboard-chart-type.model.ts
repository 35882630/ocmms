export interface IDashboardChartType {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class DashboardChartType implements IDashboardChartType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

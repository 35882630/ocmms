export interface IUnitOfMeasure {
  id?: number;
  symbol?: string | null;
  unit?: string | null;
  system?: string | null;
  type?: string | null;
  description?: string | null;
  measurement?: string | null;
}

export class UnitOfMeasure implements IUnitOfMeasure {
  constructor(
    public id?: number,
    public symbol?: string | null,
    public unit?: string | null,
    public system?: string | null,
    public type?: string | null,
    public description?: string | null,
    public measurement?: string | null,
  ) {}
}

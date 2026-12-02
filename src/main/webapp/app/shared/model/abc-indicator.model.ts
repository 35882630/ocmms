export interface IAbcIndicator {
  id?: number;
  riskLevel?: string | null;
  description?: string | null;
  status?: string | null;
  indicator?: string | null;
}

export class AbcIndicator implements IAbcIndicator {
  constructor(
    public id?: number,
    public riskLevel?: string | null,
    public description?: string | null,
    public status?: string | null,
    public indicator?: string | null,
  ) {}
}

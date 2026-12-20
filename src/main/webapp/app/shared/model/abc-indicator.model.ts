export interface IAbcIndicator {
  id?: number;
  riskLevel?: string | null;
  description?: string | null;
  status?: string | null;
  indicator?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class AbcIndicator implements IAbcIndicator {
  constructor(
    public id?: number,
    public riskLevel?: string | null,
    public description?: string | null,
    public status?: string | null,
    public indicator?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}

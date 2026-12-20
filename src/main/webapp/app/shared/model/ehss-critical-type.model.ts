export interface IEhssCriticalType {
  id?: number;
  code?: string | null;
  root?: boolean | null;
  description?: string | null;
  riskMatrix?: string | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  parentCriticalType?: IEhssCriticalType | null;
}

export class EhssCriticalType implements IEhssCriticalType {
  constructor(
    public id?: number,
    public code?: string | null,
    public root?: boolean | null,
    public description?: string | null,
    public riskMatrix?: string | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public parentCriticalType?: IEhssCriticalType | null,
  ) {
    this.root = this.root ?? false;
  }
}

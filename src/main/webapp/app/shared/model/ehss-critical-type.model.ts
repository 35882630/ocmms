export interface IEhssCriticalType {
  id?: number;
  code?: string | null;
  root?: boolean | null;
  description?: string | null;
  riskMatrix?: string | null;
  memo?: string | null;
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
    public parentCriticalType?: IEhssCriticalType | null,
  ) {
    this.root = this.root ?? false;
  }
}

export interface IUnspscCode {
  id?: number;
  code?: string | null;
  chineseDescription?: string | null;
  englishDescription?: string | null;
  memo?: string | null;
  root?: boolean | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class UnspscCode implements IUnspscCode {
  constructor(
    public id?: number,
    public code?: string | null,
    public chineseDescription?: string | null,
    public englishDescription?: string | null,
    public memo?: string | null,
    public root?: boolean | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {
    this.root = this.root ?? false;
  }
}

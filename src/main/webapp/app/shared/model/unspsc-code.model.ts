export interface IUnspscCode {
  id?: number;
  code?: string | null;
  chineseDescription?: string | null;
  englishDescription?: string | null;
  memo?: string | null;
  root?: boolean | null;
}

export class UnspscCode implements IUnspscCode {
  constructor(
    public id?: number,
    public code?: string | null,
    public chineseDescription?: string | null,
    public englishDescription?: string | null,
    public memo?: string | null,
    public root?: boolean | null,
  ) {
    this.root = this.root ?? false;
  }
}

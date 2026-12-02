export interface IRegulatoryType {
  id?: number;
  code?: string | null;
  description?: string | null;
  root?: boolean | null;
  memo?: string | null;
  parentType?: IRegulatoryType | null;
}

export class RegulatoryType implements IRegulatoryType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public root?: boolean | null,
    public memo?: string | null,
    public parentType?: IRegulatoryType | null,
  ) {
    this.root = this.root ?? false;
  }
}

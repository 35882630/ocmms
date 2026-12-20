export interface IRegulatoryType {
  id?: number;
  code?: string | null;
  description?: string | null;
  root?: boolean | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  parentType?: IRegulatoryType | null;
}

export class RegulatoryType implements IRegulatoryType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public root?: boolean | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public parentType?: IRegulatoryType | null,
  ) {
    this.root = this.root ?? false;
  }
}

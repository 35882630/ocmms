export interface IMaterialCategory {
  id?: number;
  code?: string | null;
  description?: string | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class MaterialCategory implements IMaterialCategory {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}

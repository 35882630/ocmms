export interface IMaterialType {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class MaterialType implements IMaterialType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

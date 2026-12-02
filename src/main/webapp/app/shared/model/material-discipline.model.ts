export interface IMaterialDiscipline {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class MaterialDiscipline implements IMaterialDiscipline {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

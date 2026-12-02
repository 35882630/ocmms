export interface ILotoPotentialHazardous {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class LotoPotentialHazardous implements ILotoPotentialHazardous {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

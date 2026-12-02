export interface ISpecialEquipment {
  id?: number;
  buildDate?: Date | null;
  buildUnitName?: string | null;
  buildUnitUnitCode?: string | null;
  unitName?: string | null;
  desUseDate?: number | null;
}

export class SpecialEquipment implements ISpecialEquipment {
  constructor(
    public id?: number,
    public buildDate?: Date | null,
    public buildUnitName?: string | null,
    public buildUnitUnitCode?: string | null,
    public unitName?: string | null,
    public desUseDate?: number | null,
  ) {}
}

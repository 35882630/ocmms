export interface ISpecialEquipment {
  id?: number;
  buildDate?: Date | null;
  buildUnitName?: string | null;
  buildUnitUnitCode?: string | null;
  unitName?: string | null;
  desUseDate?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class SpecialEquipment implements ISpecialEquipment {
  constructor(
    public id?: number,
    public buildDate?: Date | null,
    public buildUnitName?: string | null,
    public buildUnitUnitCode?: string | null,
    public unitName?: string | null,
    public desUseDate?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}

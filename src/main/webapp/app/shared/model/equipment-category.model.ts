export interface IEquipmentCategory {
  id?: number;
  description?: string | null;
  code?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class EquipmentCategory implements IEquipmentCategory {
  constructor(
    public id?: number,
    public description?: string | null,
    public code?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}

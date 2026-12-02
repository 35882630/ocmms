export interface IEquipmentCategory {
  id?: number;
  description?: string | null;
  code?: string | null;
}

export class EquipmentCategory implements IEquipmentCategory {
  constructor(
    public id?: number,
    public description?: string | null,
    public code?: string | null,
  ) {}
}

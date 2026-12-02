export interface IEquipmentType {
  id?: number;
  code?: string | null;
  description?: string | null;
  root?: boolean | null;
  memo?: string | null;
  parentEquipmentType?: IEquipmentType | null;
}

export class EquipmentType implements IEquipmentType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public root?: boolean | null,
    public memo?: string | null,
    public parentEquipmentType?: IEquipmentType | null,
  ) {
    this.root = this.root ?? false;
  }
}

export interface IEquipmentType {
  id?: number;
  code?: string | null;
  description?: string | null;
  root?: boolean | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  parentEquipmentType?: IEquipmentType | null;
}

export class EquipmentType implements IEquipmentType {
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
    public parentEquipmentType?: IEquipmentType | null,
  ) {
    this.root = this.root ?? false;
  }
}

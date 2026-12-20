export interface IMaterialStockDocument {
  id?: number;
  kind?: string;
  status?: string;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  originalDocument?: IMaterialStockDocument | null;
}

export class MaterialStockDocument implements IMaterialStockDocument {
  constructor(
    public id?: number,
    public kind?: string,
    public status?: string,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public originalDocument?: IMaterialStockDocument | null,
  ) {}
}

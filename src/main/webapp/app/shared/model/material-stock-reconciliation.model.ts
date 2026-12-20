export interface IMaterialStockReconciliation {
  id?: number;
  entityType?: string;
  entityId?: number;
  previousValueKnown?: boolean;
  previousQuantity?: number | null;
  quantity?: number;
  reconciledBy?: string;
  reconciledAt?: Date;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
}

export class MaterialStockReconciliation implements IMaterialStockReconciliation {
  constructor(
    public id?: number,
    public entityType?: string,
    public entityId?: number,
    public previousValueKnown?: boolean,
    public previousQuantity?: number | null,
    public quantity?: number,
    public reconciledBy?: string,
    public reconciledAt?: Date,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
  ) {
    this.previousValueKnown = this.previousValueKnown ?? false;
  }
}

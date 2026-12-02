export interface IPurchaseRequestPriority {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class PurchaseRequestPriority implements IPurchaseRequestPriority {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

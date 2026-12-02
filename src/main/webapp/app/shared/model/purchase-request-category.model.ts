export interface IPurchaseRequestCategory {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class PurchaseRequestCategory implements IPurchaseRequestCategory {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}

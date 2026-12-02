export interface IWarehouse {
  id?: number;
  code?: string | null;
  description?: string | null;
  memo?: string | null;
}

export class Warehouse implements IWarehouse {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public memo?: string | null,
  ) {}
}

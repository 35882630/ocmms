import { type IWarehouse } from '@/shared/model/warehouse.model';

export interface IStockLocation {
  id?: number;
  code?: string;
  description?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  warehouse?: IWarehouse;
}

export class StockLocation implements IStockLocation {
  constructor(
    public id?: number,
    public code?: string,
    public description?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public warehouse?: IWarehouse,
  ) {}
}

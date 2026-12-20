import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IStockLocation } from '@/shared/model/stock-location.model';

export interface IMaterialStockBalance {
  id?: number;
  quantity?: number;
  revision?: number;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  material?: IMaterialInventory;
  location?: IStockLocation;
}

export class MaterialStockBalance implements IMaterialStockBalance {
  constructor(
    public id?: number,
    public quantity?: number,
    public revision?: number,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public material?: IMaterialInventory,
    public location?: IStockLocation,
  ) {}
}

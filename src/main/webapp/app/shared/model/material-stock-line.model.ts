import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IMaterialStockDocument } from '@/shared/model/material-stock-document.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IStockLocation } from '@/shared/model/stock-location.model';

export interface IMaterialStockLine {
  id?: number;
  quantity?: number;
  snapshotQuantity?: number | null;
  snapshotRevision?: number | null;
  postedDelta?: number | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  document?: IMaterialStockDocument;
  material?: IMaterialInventory;
  location?: IStockLocation;
  procurement?: IProcurementInformation | null;
}

export class MaterialStockLine implements IMaterialStockLine {
  constructor(
    public id?: number,
    public quantity?: number,
    public snapshotQuantity?: number | null,
    public snapshotRevision?: number | null,
    public postedDelta?: number | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public document?: IMaterialStockDocument,
    public material?: IMaterialInventory,
    public location?: IStockLocation,
    public procurement?: IProcurementInformation | null,
  ) {}
}

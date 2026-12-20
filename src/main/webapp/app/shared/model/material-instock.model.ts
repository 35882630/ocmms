import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IStockLocation } from '@/shared/model/stock-location.model';

export interface IMaterialInstock {
  id?: number;
  expirationDate?: Date | null;
  instockDate?: Date | null;
  quantity?: number | null;
  unitPrice?: number | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  receiver?: IOrganizationMember | null;
  procurementInformation?: IProcurementInformation | null;
  materialInventory?: IMaterialInventory | null;
  stockLocation?: IStockLocation | null;
}

export class MaterialInstock implements IMaterialInstock {
  constructor(
    public id?: number,
    public expirationDate?: Date | null,
    public instockDate?: Date | null,
    public quantity?: number | null,
    public unitPrice?: number | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public receiver?: IOrganizationMember | null,
    public procurementInformation?: IProcurementInformation | null,
    public materialInventory?: IMaterialInventory | null,
    public stockLocation?: IStockLocation | null,
  ) {}
}

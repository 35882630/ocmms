import { type FixedAssetInventoryStatus } from '@/shared/model/enumerations/fixed-asset-inventory-status.model';
import { type FixedAssetInventoryType } from '@/shared/model/enumerations/fixed-asset-inventory-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface IFixedAssetInventory {
  id?: number;
  inventoryCode?: string;
  name?: string;
  inventoryType?: keyof typeof FixedAssetInventoryType;
  status?: keyof typeof FixedAssetInventoryStatus;
  scopeDescription?: string | null;
  inventoryDate?: Date;
  plannedStart?: Date | null;
  plannedFinish?: Date | null;
  startedAt?: Date | null;
  submittedAt?: Date | null;
  approvedAt?: Date | null;
  closedAt?: Date | null;
  includeDisposedAssets?: boolean;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  coordinator?: IOrganizationMember | null;
  approvedBy?: IOrganizationMember | null;
}

export class FixedAssetInventory implements IFixedAssetInventory {
  constructor(
    public id?: number,
    public inventoryCode?: string,
    public name?: string,
    public inventoryType?: keyof typeof FixedAssetInventoryType,
    public status?: keyof typeof FixedAssetInventoryStatus,
    public scopeDescription?: string | null,
    public inventoryDate?: Date,
    public plannedStart?: Date | null,
    public plannedFinish?: Date | null,
    public startedAt?: Date | null,
    public submittedAt?: Date | null,
    public approvedAt?: Date | null,
    public closedAt?: Date | null,
    public includeDisposedAssets?: boolean,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public coordinator?: IOrganizationMember | null,
    public approvedBy?: IOrganizationMember | null,
  ) {
    this.includeDisposedAssets = this.includeDisposedAssets ?? false;
  }
}

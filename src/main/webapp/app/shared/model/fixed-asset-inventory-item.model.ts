import { type FixedAssetInventoryMethod } from '@/shared/model/enumerations/fixed-asset-inventory-method.model';
import { type FixedAssetInventoryResult } from '@/shared/model/enumerations/fixed-asset-inventory-result.model';
import { type FixedAssetObservedCondition } from '@/shared/model/enumerations/fixed-asset-observed-condition.model';
import { type IFixedAssetInventory } from '@/shared/model/fixed-asset-inventory.model';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IRfidTag } from '@/shared/model/rfid-tag.model';

export interface IFixedAssetInventoryItem {
  id?: number;
  lineNumber?: number;
  resultStatus?: keyof typeof FixedAssetInventoryResult;
  inventoryMethod?: keyof typeof FixedAssetInventoryMethod;
  expectedDepartment?: string | null;
  actualDepartment?: string | null;
  expectedLocation?: string | null;
  actualLocation?: string | null;
  expectedRoom?: string | null;
  actualRoom?: string | null;
  expectedCustodian?: string | null;
  actualCustodian?: string | null;
  expectedAssetStatus?: string | null;
  observedAssetCode?: string | null;
  observedDescription?: string | null;
  observedSerialNumber?: string | null;
  observedCondition?: keyof typeof FixedAssetObservedCondition | null;
  locationMatches?: boolean | null;
  custodianMatches?: boolean | null;
  conditionMatches?: boolean | null;
  tagVerified?: boolean | null;
  countedAt?: Date | null;
  notes?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  inventory?: IFixedAssetInventory;
  fixedAsset?: IFixedAsset | null;
  countedBy?: IOrganizationMember | null;
  rfidTag?: IRfidTag | null;
}

export class FixedAssetInventoryItem implements IFixedAssetInventoryItem {
  constructor(
    public id?: number,
    public lineNumber?: number,
    public resultStatus?: keyof typeof FixedAssetInventoryResult,
    public inventoryMethod?: keyof typeof FixedAssetInventoryMethod,
    public expectedDepartment?: string | null,
    public actualDepartment?: string | null,
    public expectedLocation?: string | null,
    public actualLocation?: string | null,
    public expectedRoom?: string | null,
    public actualRoom?: string | null,
    public expectedCustodian?: string | null,
    public actualCustodian?: string | null,
    public expectedAssetStatus?: string | null,
    public observedAssetCode?: string | null,
    public observedDescription?: string | null,
    public observedSerialNumber?: string | null,
    public observedCondition?: keyof typeof FixedAssetObservedCondition | null,
    public locationMatches?: boolean | null,
    public custodianMatches?: boolean | null,
    public conditionMatches?: boolean | null,
    public tagVerified?: boolean | null,
    public countedAt?: Date | null,
    public notes?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public inventory?: IFixedAssetInventory,
    public fixedAsset?: IFixedAsset | null,
    public countedBy?: IOrganizationMember | null,
    public rfidTag?: IRfidTag | null,
  ) {
    this.locationMatches = this.locationMatches ?? false;
    this.custodianMatches = this.custodianMatches ?? false;
    this.conditionMatches = this.conditionMatches ?? false;
    this.tagVerified = this.tagVerified ?? false;
  }
}

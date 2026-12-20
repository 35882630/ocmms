import { type FixedAssetInventoryMethod } from '@/shared/model/enumerations/fixed-asset-inventory-method.model';
import { type FixedAssetInventoryResult } from '@/shared/model/enumerations/fixed-asset-inventory-result.model';
import { type FixedAssetObservedCondition } from '@/shared/model/enumerations/fixed-asset-observed-condition.model';
import { type IMaterialInventoryCount } from '@/shared/model/material-inventory-count.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface IMaterialInventoryCountItem {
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
  expectedMaterialStatus?: string | null;
  observedMaterialCode?: string | null;
  observedDescription?: string | null;
  observedSerialNumber?: string | null;
  observedCondition?: keyof typeof FixedAssetObservedCondition | null;
  locationMatches?: boolean | null;
  custodianMatches?: boolean | null;
  conditionMatches?: boolean | null;
  tagVerified?: boolean | null;
  countedAt?: Date | null;
  notes?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  materialInventoryCount?: IMaterialInventoryCount | null;
  materialInventory?: IMaterialInventory | null;
  countedBy?: IOrganizationMember | null;
  confirmedBy?: IOrganizationMember | null;
}

export class MaterialInventoryCountItem implements IMaterialInventoryCountItem {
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
    public expectedMaterialStatus?: string | null,
    public observedMaterialCode?: string | null,
    public observedDescription?: string | null,
    public observedSerialNumber?: string | null,
    public observedCondition?: keyof typeof FixedAssetObservedCondition | null,
    public locationMatches?: boolean | null,
    public custodianMatches?: boolean | null,
    public conditionMatches?: boolean | null,
    public tagVerified?: boolean | null,
    public countedAt?: Date | null,
    public notes?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public materialInventoryCount?: IMaterialInventoryCount | null,
    public materialInventory?: IMaterialInventory | null,
    public countedBy?: IOrganizationMember | null,
    public confirmedBy?: IOrganizationMember | null,
  ) {
    this.locationMatches = this.locationMatches ?? false;
    this.custodianMatches = this.custodianMatches ?? false;
    this.conditionMatches = this.conditionMatches ?? false;
    this.tagVerified = this.tagVerified ?? false;
  }
}

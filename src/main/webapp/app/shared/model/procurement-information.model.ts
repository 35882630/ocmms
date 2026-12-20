import { type ICurrency } from '@/shared/model/currency.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPurchaseRequestCategory } from '@/shared/model/purchase-request-category.model';
import { type IPurchaseRequestPriority } from '@/shared/model/purchase-request-priority.model';

export interface IProcurementInformation {
  id?: number;
  requisitionDate?: Date | null;
  requisition?: string | null;
  purchaseOrderDate?: Date | null;
  purchaseOrder?: string | null;
  quantity?: number | null;
  instocked?: number | null;
  unitPrice?: number | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  requester?: IOrganizationMember | null;
  materialInventory?: IMaterialInventory | null;
  currency?: ICurrency | null;
  purchaseRequestPriority?: IPurchaseRequestPriority | null;
  purchaseRequestCategory?: IPurchaseRequestCategory | null;
  supplier?: IOrganization | null;
}

export class ProcurementInformation implements IProcurementInformation {
  constructor(
    public id?: number,
    public requisitionDate?: Date | null,
    public requisition?: string | null,
    public purchaseOrderDate?: Date | null,
    public purchaseOrder?: string | null,
    public quantity?: number | null,
    public instocked?: number | null,
    public unitPrice?: number | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public requester?: IOrganizationMember | null,
    public materialInventory?: IMaterialInventory | null,
    public currency?: ICurrency | null,
    public purchaseRequestPriority?: IPurchaseRequestPriority | null,
    public purchaseRequestCategory?: IPurchaseRequestCategory | null,
    public supplier?: IOrganization | null,
  ) {}
}

import { type IMaterialInstock } from '@/shared/model/material-instock.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IWorkTask } from '@/shared/model/work-task.model';

export interface IMaterialOutstock {
  id?: number;
  outstockDate?: Date | null;
  quantity?: number | null;
  memo?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  receiver?: IOrganizationMember | null;
  keeper?: IOrganizationMember | null;
  workTask?: IWorkTask | null;
  materialInstock?: IMaterialInstock | null;
  materialInventory?: IMaterialInventory | null;
  procurementInformation?: IProcurementInformation | null;
}

export class MaterialOutstock implements IMaterialOutstock {
  constructor(
    public id?: number,
    public outstockDate?: Date | null,
    public quantity?: number | null,
    public memo?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public receiver?: IOrganizationMember | null,
    public keeper?: IOrganizationMember | null,
    public workTask?: IWorkTask | null,
    public materialInstock?: IMaterialInstock | null,
    public materialInventory?: IMaterialInventory | null,
    public procurementInformation?: IProcurementInformation | null,
  ) {}
}

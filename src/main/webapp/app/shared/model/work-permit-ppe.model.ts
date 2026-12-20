import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IPpeType } from '@/shared/model/ppe-type.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IWorkPermitPpe {
  id?: number;
  quantityRequired?: number;
  verified?: boolean;
  verificationNote?: string | null;
  verifiedAt?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
  ppeType?: IPpeType;
  verifiedBy?: IOrganizationMember | null;
}

export class WorkPermitPpe implements IWorkPermitPpe {
  constructor(
    public id?: number,
    public quantityRequired?: number,
    public verified?: boolean,
    public verificationNote?: string | null,
    public verifiedAt?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
    public ppeType?: IPpeType,
    public verifiedBy?: IOrganizationMember | null,
  ) {
    this.verified = this.verified ?? false;
  }
}

import { type OrganizationLevel } from '@/shared/model/enumerations/organization-level.model';
import { type OrganizationType } from '@/shared/model/enumerations/organization-type.model';
export interface IOrganization {
  id?: number;
  code?: string;
  orgName?: string | null;
  address?: string | null;
  phone?: string | null;
  mail?: string | null;
  isSubOrg?: boolean | null;
  disabled?: boolean | null;
  organizationLevel?: keyof typeof OrganizationLevel | null;
  organizationType?: keyof typeof OrganizationType | null;
  root?: boolean | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  parentOrganization?: IOrganization | null;
}

export class Organization implements IOrganization {
  constructor(
    public id?: number,
    public code?: string,
    public orgName?: string | null,
    public address?: string | null,
    public phone?: string | null,
    public mail?: string | null,
    public isSubOrg?: boolean | null,
    public disabled?: boolean | null,
    public organizationLevel?: keyof typeof OrganizationLevel | null,
    public organizationType?: keyof typeof OrganizationType | null,
    public root?: boolean | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public parentOrganization?: IOrganization | null,
  ) {
    this.isSubOrg = this.isSubOrg ?? false;
    this.disabled = this.disabled ?? false;
    this.root = this.root ?? false;
  }
}

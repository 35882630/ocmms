import { type MemberType } from '@/shared/model/enumerations/member-type.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IUser } from '@/shared/model/user.model';

export interface IOrganizationMember {
  id?: number;
  personId?: string | null;
  department?: string | null;
  fullName?: string | null;
  phone?: string | null;
  enrollmentDate?: Date | null;
  resignationDate?: Date | null;
  memo?: string | null;
  memberType?: keyof typeof MemberType | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  user?: IUser | null;
  organization?: IOrganization | null;
}

export class OrganizationMember implements IOrganizationMember {
  constructor(
    public id?: number,
    public personId?: string | null,
    public department?: string | null,
    public fullName?: string | null,
    public phone?: string | null,
    public enrollmentDate?: Date | null,
    public resignationDate?: Date | null,
    public memo?: string | null,
    public memberType?: keyof typeof MemberType | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public user?: IUser | null,
    public organization?: IOrganization | null,
  ) {}
}

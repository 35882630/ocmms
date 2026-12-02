import { type MemberType } from '@/shared/model/enumerations/member-type.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IUser } from '@/shared/model/user.model';

export interface IOrganizationMember {
  id?: number;
  department?: string | null;
  personnelId?: string | null;
  fullName?: string | null;
  phone?: string | null;
  enrollmentDate?: Date | null;
  resignationDate?: Date | null;
  memo?: string | null;
  memberType?: keyof typeof MemberType | null;
  user?: IUser | null;
  organization?: IOrganization | null;
}

export class OrganizationMember implements IOrganizationMember {
  constructor(
    public id?: number,
    public department?: string | null,
    public personnelId?: string | null,
    public fullName?: string | null,
    public phone?: string | null,
    public enrollmentDate?: Date | null,
    public resignationDate?: Date | null,
    public memo?: string | null,
    public memberType?: keyof typeof MemberType | null,
    public user?: IUser | null,
    public organization?: IOrganization | null,
  ) {}
}

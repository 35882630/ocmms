import { type IAccessMember } from '@/shared/model/access-member.model';

export interface IVisitorRegistration {
  id?: number;
  visitorPhone?: string | null;
  visitorName?: string | null;
  purpose?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  baggeNumber?: IAccessMember | null;
  host?: IAccessMember | null;
}

export class VisitorRegistration implements IVisitorRegistration {
  constructor(
    public id?: number,
    public visitorPhone?: string | null,
    public visitorName?: string | null,
    public purpose?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public baggeNumber?: IAccessMember | null,
    public host?: IAccessMember | null,
  ) {}
}

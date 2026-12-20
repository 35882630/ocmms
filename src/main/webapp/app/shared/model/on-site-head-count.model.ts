import { type PersonType } from '@/shared/model/enumerations/person-type.model';
export interface IOnSiteHeadCount {
  id?: number;
  orgIndexCode?: string | null;
  orgGroupName?: string | null;
  orgName?: string | null;
  personType?: keyof typeof PersonType;
  orgCount?: number | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class OnSiteHeadCount implements IOnSiteHeadCount {
  constructor(
    public id?: number,
    public orgIndexCode?: string | null,
    public orgGroupName?: string | null,
    public orgName?: string | null,
    public personType?: keyof typeof PersonType,
    public orgCount?: number | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}

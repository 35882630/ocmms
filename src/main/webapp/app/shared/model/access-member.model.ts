export interface IAccessMember {
  id?: number;
  orgIndexCode?: string | null;
  orgName?: string | null;
  personId?: string | null;
  personName?: string | null;
  inAndOutType?: string | null;
  lastEventTime?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  isHost?: boolean | null;
}

export class AccessMember implements IAccessMember {
  constructor(
    public id?: number,
    public orgIndexCode?: string | null,
    public orgName?: string | null,
    public personId?: string | null,
    public personName?: string | null,
    public inAndOutType?: string | null,
    public lastEventTime?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public isHost?: boolean | null,
  ) {
    this.isHost = this.isHost ?? false;
  }
}
